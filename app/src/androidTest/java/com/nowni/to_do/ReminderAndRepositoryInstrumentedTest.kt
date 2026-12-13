package com.nowni.to_do

import android.Manifest
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.os.Build
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.ListenableWorker
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import androidx.work.testing.TestListenableWorkerBuilder
import androidx.work.testing.WorkManagerTestInitHelper
import androidx.work.workDataOf
import com.nowni.to_do.data.local.database.AppDatabase
import com.nowni.to_do.data.reminder.ReminderScheduler
import com.nowni.to_do.data.reminder.ReminderSchedulerImpl
import com.nowni.to_do.data.reminder.ReminderWorker
import com.nowni.to_do.data.repository.TaskRepositoryImpl
import com.nowni.to_do.domain.model.Task
import com.nowni.to_do.domain.model.TaskPriority
import com.nowni.to_do.domain.repository.TaskRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.After
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeout

@RunWith(AndroidJUnit4::class)
class ReminderAndRepositoryInstrumentedTest {

    private lateinit var context: android.content.Context
    private lateinit var database: AppDatabase
    private lateinit var repository: TaskRepository
    private lateinit var scheduler: ReminderScheduler

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext<android.content.Context>()

        // Initialize WorkManager for testing
        WorkManagerTestInitHelper.initializeTestWorkManager(context)

        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = TaskRepositoryImpl(database.taskDao())
        scheduler = ReminderSchedulerImpl(context)
    }

    @Test
    fun repository_insertAndGetTask_persistsAllFields() = runBlocking {
        val task = Task(
            id = 0L,
            title = "Test Task",
            priority = TaskPriority.HIGH,
            description = "Test Description",
            isCompleted = false,
            isImportant = false,
            dueDate = LocalDate.now().plusDays(1),
            reminderDateTime = LocalDateTime.now().plusHours(2)
        )

        val insertedId = repository.insertTask(task)
        assertTrue(insertedId > 0)

        val retrieved = repository.getTaskById(insertedId)
        assertNotNull(retrieved)
        assertEquals(task.title, retrieved?.title)
        assertEquals(task.description, retrieved?.description)
        assertEquals(task.priority, retrieved?.priority)
        assertEquals(task.isCompleted, retrieved?.isCompleted)
        assertEquals(task.dueDate, retrieved?.dueDate)
        assertEquals(task.reminderDateTime, retrieved?.reminderDateTime)
    }

    @Test
    fun repository_updateTask_modifiesExistingTask() = runBlocking {
        val original = Task(
            id = 0L,
            title = "Original",
            priority = TaskPriority.LOW,
            description = "Original desc",
            isCompleted = false,
            isImportant = false,
            dueDate = null,
            reminderDateTime = null
        )
        val insertedId = repository.insertTask(original)

        val updated = Task(
            id = insertedId,
            title = "Updated",
            priority = TaskPriority.HIGH,
            description = "Updated desc",
            isCompleted = true,
            isImportant = false,
            dueDate = LocalDate.now().plusDays(2),
            reminderDateTime = LocalDateTime.now().plusHours(3)
        )
        repository.updateTask(updated)

        val retrieved = repository.getTaskById(insertedId)
        assertNotNull(retrieved)
        assertEquals("Updated", retrieved?.title)
        assertEquals("Updated desc", retrieved?.description)
        assertEquals(TaskPriority.HIGH, retrieved?.priority)
        assertEquals(true, retrieved?.isCompleted)
        assertEquals(LocalDate.now().plusDays(2), retrieved?.dueDate)
    }

    @Test
    fun repository_deleteTask_removesTask() = runBlocking {
        val task = Task(
            id = 0L,
            title = "To Delete",
            priority = TaskPriority.MEDIUM,
            description = "",
            isCompleted = false,
            isImportant = false,
            dueDate = null,
            reminderDateTime = null
        )
        val insertedId = repository.insertTask(task)

        val beforeDelete = repository.getTaskById(insertedId)
        assertNotNull(beforeDelete)

        repository.deleteTask(beforeDelete!!)

        val afterDelete = repository.getTaskById(insertedId)
        assertNull(afterDelete)
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun scheduler_scheduleAndCancel_works() = runBlocking {
        val taskId = 123L
        val workName = "task_reminder_$taskId"
        scheduler.schedule(taskId, LocalDateTime.now().plusMinutes(10))

        val workManager = WorkManager.getInstance(context)
        val scheduledWork = workManager.getWorkInfosForUniqueWork(workName)
            .get(10, TimeUnit.SECONDS).single()
        assertEquals(WorkInfo.State.ENQUEUED, scheduledWork.state)

        scheduler.cancel(taskId)
        val canceledWork = workManager.getWorkInfoById(scheduledWork.id).get(10, TimeUnit.SECONDS)
        assertEquals(WorkInfo.State.CANCELLED, canceledWork?.state)
    }

    @Test
    fun scheduler_scheduleWithPastTime_doesNotEnqueue() = runBlocking {
        val taskId = 456L
        scheduler.schedule(taskId, LocalDateTime.now().minusMinutes(10))
        val workInfos = WorkManager.getInstance(context)
            .getWorkInfosForUniqueWork("task_reminder_$taskId").get(10, TimeUnit.SECONDS)
        assertTrue(workInfos.isEmpty())
    }

    @Test
    fun workerIgnoresStaleRemindersAndRejectsMissingInput() = runBlocking {
        val staleTaskId = insertReminder(LocalDateTime.now().minusHours(1))
        assertEquals(ListenableWorker.Result.success(), reminderWorker(staleTaskId).doWork())
        assertEquals(ListenableWorker.Result.failure(), reminderWorker(null).doWork())
    }

    @Test
    fun workerProcessesReminderDelayedByBackgroundScheduling() = runBlocking {
        assumeTrue(Build.VERSION.SDK_INT >= 33)
        val taskId = insertReminder(LocalDateTime.now().minusMinutes(2))
        assertEquals(ListenableWorker.Result.retry(), reminderWorker(taskId).doWork())
    }

    @Test
    fun workManagerCreatesReminderWorkerForDeletedTask() = runBlocking {
        val work = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInputData(workDataOf("taskId" to Long.MAX_VALUE))
            .build()
        val workManager = WorkManager.getInstance(context)
        workManager.enqueue(work).result.get(10, TimeUnit.SECONDS)
        val finished = withTimeout(10_000) {
            workManager.getWorkInfoByIdFlow(work.id).filterNotNull().first { it.state.isFinished }
        }
        assertEquals(WorkInfo.State.SUCCEEDED, finished.state)
    }

    @Test
    fun workerRetriesDeniedNotificationsThenFailsAtRetryLimit() = runBlocking {
        assumeTrue(Build.VERSION.SDK_INT >= 33)
        val taskId = insertReminder(LocalDateTime.now().plusHours(1))
        assertEquals(ListenableWorker.Result.retry(), reminderWorker(taskId, attempt = 2).doWork())
        assertEquals(ListenableWorker.Result.failure(), reminderWorker(taskId, attempt = 3).doWork())
    }

    private suspend fun insertReminder(time: LocalDateTime): Long = repository.insertTask(
        Task(
            id = 0L,
            title = "Reminder probe",
            description = "",
            priority = TaskPriority.MEDIUM,
            isCompleted = false,
            isImportant = false,
            dueDate = null,
            reminderDateTime = time
        )
    )

    private fun reminderWorker(taskId: Long?, attempt: Int = 0): ReminderWorker {
        val deniedContext = object : ContextWrapper(context) {
            override fun checkPermission(permission: String, pid: Int, uid: Int): Int =
                if (permission == Manifest.permission.POST_NOTIFICATIONS) {
                    PackageManager.PERMISSION_DENIED
                } else {
                    super.checkPermission(permission, pid, uid)
                }
        }
        return TestListenableWorkerBuilder<ReminderWorker>(context)
            .setInputData(taskId?.let { workDataOf("taskId" to it) } ?: workDataOf())
            .setRunAttemptCount(attempt)
            .setWorkerFactory(object : WorkerFactory() {
                override fun createWorker(
                    appContext: Context,
                    workerClassName: String,
                    workerParameters: WorkerParameters
                ): ListenableWorker? = if (workerClassName == ReminderWorker::class.java.name) {
                    ReminderWorker(deniedContext, workerParameters, repository)
                } else {
                    null
                }
            })
            .build()
    }
}
