package com.nowni.to_do.data.reminder

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.nowni.to_do.core.notification.NotificationHelper
import com.nowni.to_do.domain.repository.TaskRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDateTime

class ReminderWorker internal constructor(
    context: Context,
    params: WorkerParameters,
    private val taskRepository: TaskRepository
) : CoroutineWorker(context, params) {

    constructor(context: Context, params: WorkerParameters) : this(
        context,
        params,
        EntryPointAccessors.fromApplication(context, ReminderWorkerDependencies::class.java)
            .taskRepository()
    )

    companion object {
        private const val TAG = "ReminderWorker"
        private const val MAX_RETRY_COUNT = 3
        private const val MAX_DELIVERY_DELAY_MINUTES = 15L
    }

    override suspend fun doWork(): Result {
        val taskId = inputData.getLong("taskId", -1L)
        if (taskId == -1L) {
            Log.w(TAG, "Invalid taskId in work input")
            return Result.failure()
        }

        // Fetch current task from repository to validate reminder still exists
        val task = withContext(Dispatchers.IO) {
            taskRepository.getTaskById(taskId)
        }

        // Check if task exists and has a valid reminder
        if (task == null) {
            Log.i(TAG, "Task $taskId not found, skipping reminder")
            return Result.success()
        }

        val reminderTime = task.reminderDateTime
        if (reminderTime == null) {
            Log.i(TAG, "Task $taskId has no reminder set, skipping")
            return Result.success()
        }

        // Android may defer background work beyond the requested reminder time.
        if (reminderTime.isBefore(LocalDateTime.now().minusMinutes(MAX_DELIVERY_DELAY_MINUTES))) {
            Log.i(TAG, "Reminder for task $taskId is too old, skipping")
            return Result.success()
        }

        // Check notification permission
        val hasPermissions = checkNotificationPermission()
        if (!hasPermissions) {
            Log.w(TAG, "Notification permission denied for task $taskId")
            // Retry if we haven't exceeded max retries
            val runAttemptCount = runAttemptCount
            if (runAttemptCount < MAX_RETRY_COUNT) {
                Log.i(TAG, "Scheduling retry for task $taskId (attempt $runAttemptCount)")
                return Result.retry()
            }
            return Result.failure()
        }

        // Send notification with current task title
        val notification = NotificationHelper.buildNotification(
            context = applicationContext,
            title = task.title,
            taskId = taskId
        )

        try {
            NotificationManagerCompat.from(applicationContext)
                .notify(System.currentTimeMillis().toInt(), notification)
            Log.i(TAG, "Notification sent for task $taskId")
            return Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to send notification for task $taskId", e)
            return Result.failure()
        }
    }

    private fun checkNotificationPermission(): Boolean {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
    }
}

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ReminderWorkerDependencies {
    fun taskRepository(): TaskRepository
}
