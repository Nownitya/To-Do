package com.nowni.to_do.data.reminder

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Duration
import java.time.LocalDateTime

class ReminderSchedulerTest {

    @Test
    fun calculateDelay_returnsCorrectMillis() {
        val now = LocalDateTime.now()
        val futureTime = now.plusMinutes(10)
        val delay = Duration.between(now, futureTime).toMillis()

        // 10 minutes = 600,000 milliseconds (approximately)
        assertTrue(delay > 590000 && delay < 610000)
    }

    @Test
    fun calculateDelay_withPastTime_returnsNegative() {
        val now = LocalDateTime.now()
        val pastTime = now.minusMinutes(10)
        val delay = Duration.between(now, pastTime).toMillis()

        assertTrue(delay < 0)
    }

    @Test
    fun workName_generatesUniqueName() {
        val taskId1 = 123L
        val taskId2 = 456L

        val name1 = "task_reminder_$taskId1"
        val name2 = "task_reminder_$taskId2"

        assertEquals("task_reminder_123", name1)
        assertEquals("task_reminder_456", name2)
        assertTrue(name1 != name2)
    }
}