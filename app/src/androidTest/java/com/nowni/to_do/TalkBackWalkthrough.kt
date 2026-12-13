package com.nowni.to_do

import android.app.UiAutomation
import android.graphics.Bitmap
import android.os.SystemClock
import android.view.accessibility.AccessibilityNodeInfo
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

class TalkBackWalkthrough {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val automation = instrumentation.getUiAutomation(
        UiAutomation.FLAG_DONT_SUPPRESS_ACCESSIBILITY_SERVICES
    )

    @Test
    fun captureAnnouncements() {
        val context = instrumentation.targetContext
        context.startActivity(checkNotNull(context.packageManager.getLaunchIntentForPackage(context.packageName)))
        SystemClock.sleep(3000)
        announce("search", "Search tasks", click = true)
        announce("close-search", "Close search", click = true)
        announce("add-task", "Add Task")
        announce("completion", "Completion for Baseline task")
        announce("delete", "Delete Baseline task")
        announce("settings", "Settings", click = true)
        announce("appearance", "Appearance", heading = true)
        announce("theme", "System")
        announce("about", "About", heading = true)
        announce("privacy", "Privacy policy")
        announce("settings-back", "Back", click = true)
        announce("edit", "Baseline task", click = true)
        SystemClock.sleep(2000)
        announce("save", "Save Task")
        announce("date", "Due date")
        announce("reminder-switch", "Set reminder")
        announce("reminder-date", "Reminder date and time")
        announce("cancel", "Cancel")
    }

    private fun announce(fileName: String, label: String, click: Boolean = false, heading: Boolean = false) {
        val node = checkNotNull((1..10).firstNotNullOfOrNull {
            automation.rootInActiveWindow?.let { find(it, label) }
                ?: run { SystemClock.sleep(250); null }
        }) { "Could not find $label" }
        val target = if (node.isClickable || node.isHeading) node else
            generateSequence(node.parent) { it.parent }.firstOrNull { it.isClickable } ?: node
        if (heading) assertTrue("$label must be a heading", target.isHeading)
        target.performAction(AccessibilityNodeInfo.ACTION_CLEAR_ACCESSIBILITY_FOCUS)
        assertTrue("Focus $label", target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS))
        SystemClock.sleep(1900)
        val screenshot = checkNotNull(automation.takeScreenshot())
        val file = File(instrumentation.targetContext.filesDir, "a11y-$fileName.png")
        file.outputStream().use { screenshot.compress(Bitmap.CompressFormat.PNG, 100, it) }
        screenshot.recycle()
        if (click) {
            assertTrue("Activate $label", target.performAction(AccessibilityNodeInfo.ACTION_CLICK))
            SystemClock.sleep(2600)
        }
    }

    private fun find(node: AccessibilityNodeInfo, label: String): AccessibilityNodeInfo? {
        if (node.text?.toString() == label || node.contentDescription?.toString() == label) return node
        return (0 until node.childCount).firstNotNullOfOrNull { index ->
            node.getChild(index)?.let { find(it, label) }
        }
    }
}
