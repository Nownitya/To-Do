package com.nowni.to_do

import android.Manifest
import android.app.Notification
import android.os.Build
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.isDialog
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.RootMatchers.isDialog as isEspressoDialog
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.nowni.to_do.core.notification.NotificationHelper
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.UUID
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule

class TaskPrivacyAndDraftTest {
    @get:Rule(order = 0)
    val notifications = TestRule { base, _ ->
        if (Build.VERSION.SDK_INT >= 33) {
            val instrumentation = InstrumentationRegistry.getInstrumentation()
            instrumentation.uiAutomation.grantRuntimePermission(
                instrumentation.targetContext.packageName,
                Manifest.permission.POST_NOTIFICATIONS
            )
        }
        base
    }

    @get:Rule(order = 1)
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun undoRestoresDeletedTask() {
        val taskTitle = "Undo QA ${UUID.randomUUID().toString().take(8)}"
        compose.onNodeWithContentDescription("Add Task").performClick()
        compose.onNodeWithText("Title").performTextInput(taskTitle)
        compose.onNodeWithText("Description").performTextInput("Restore this description")
        compose.onNodeWithText("Save Task").performClick()
        compose.onNodeWithContentDescription("Delete $taskTitle").performClick()
        compose.onNodeWithText(taskTitle).assertDoesNotExist()
        compose.onNodeWithText("Undo").performClick()
        compose.onNodeWithText(taskTitle).performClick()
        compose.onNodeWithText("Restore this description").assertExists()
        compose.onNodeWithContentDescription("Cancel").performClick()
        compose.onNodeWithContentDescription("Delete $taskTitle").performClick()
    }

    @Test
    fun draftsSurviveActivityRecreation() {
        val taskTitle = "Draft QA ${UUID.randomUUID().toString().take(8)}"
        compose.onNodeWithContentDescription("Add Task").performClick()
        compose.onNodeWithText("Title").performTextInput(taskTitle)
        compose.onNodeWithText("Description").performTextInput("Draft description")
        compose.onNodeWithText("High").performScrollTo().performClick()
        val tomorrow = LocalDate.now().plusDays(1)
        compose.onNode(hasText("No due date") and hasClickAction())
            .performSemanticsAction(SemanticsActions.OnClick)
        compose.onNode(isDialog()).assertExists()
        selectTomorrow(tomorrow)
        compose.onNodeWithText("Ok").performClick()
        compose.onNode(isToggleable()).performScrollTo().performClick()
        selectTomorrow(tomorrow)
        compose.onNodeWithText("OK").performClick()
        onView(withId(android.R.id.button1)).inRoot(isEspressoDialog()).perform(click())
        val dateText = tomorrow.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
        val reminder = compose.onNode(hasText("$dateText,", substring = true) and hasClickAction())
        val reminderText = reminder.fetchSemanticsNode().config[
            SemanticsProperties.Text
        ].single { it.text.startsWith("$dateText,") }.text
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText(taskTitle).assertExists()
        compose.onNodeWithText("Draft description").assertExists()
        compose.onNodeWithText("High").assertIsSelected()
        compose.onNodeWithText(dateText).assertExists()
        compose.onNode(isToggleable()).assertIsOn()
        compose.onNodeWithText(reminderText).assertExists()
        compose.onNodeWithText("Save Task").performClick()
        compose.onNodeWithText(taskTitle).performClick()
        compose.onNodeWithText(taskTitle).performTextReplacement("Unsaved edit")
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Unsaved edit").assertExists()
        compose.onNodeWithContentDescription("Cancel").performClick()
        compose.onNodeWithText(taskTitle).assertExists()
        compose.onNodeWithText("Unsaved edit").assertDoesNotExist()
        compose.onNodeWithContentDescription("Delete $taskTitle").performClick()
    }

    private fun selectTomorrow(tomorrow: LocalDate) {
        if (tomorrow.month != LocalDate.now().month) {
            compose.onNodeWithContentDescription("Change to next month").performClick()
        }
        val dateLabel = tomorrow.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL))
        compose.onNode(hasText(dateLabel) and hasClickAction()).performClick()
    }
}

class ReminderPrivacyTest {
    @Test
    fun reminderPublicVersionOmitsTaskTitle() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val notification = NotificationHelper.buildNotification(context, "Private task title", 42)

        assertEquals(Notification.VISIBILITY_PRIVATE, notification.visibility)
        assertEquals("Private task title", notification.extras.getCharSequence(Notification.EXTRA_TEXT))
        assertNotNull(notification.contentIntent)
        assertEquals(
            context.getString(R.string.task_reminder_notification),
            notification.publicVersion.extras.getCharSequence(Notification.EXTRA_TITLE)
        )
        assertNull(notification.publicVersion.extras.getCharSequence(Notification.EXTRA_TEXT))
    }
}
