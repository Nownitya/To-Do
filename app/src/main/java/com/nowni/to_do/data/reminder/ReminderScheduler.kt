package com.nowni.to_do.data.reminder

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Duration
import java.time.LocalDateTime
import javax.inject.Inject

interface ReminderScheduler {
    fun schedule(taskId: Long, reminderTime: LocalDateTime)
    fun cancel(taskId: Long)
}

class ReminderSchedulerImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ReminderScheduler {

    private fun workName(taskId: Long) = "task_reminder_$taskId"

    override fun schedule(taskId: Long, reminderTime: LocalDateTime) {
        val delay = Duration.between(
            LocalDateTime.now(),
            reminderTime
        ).toMillis()

        if (delay <= 0) return

        val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delay, java.util.concurrent.TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    "taskId" to taskId
                )
            )
            .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                workName(taskId),
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
    }

    override fun cancel(taskId: Long) {
        WorkManager.getInstance(context)
            .cancelUniqueWork(workName(taskId))
    }
}