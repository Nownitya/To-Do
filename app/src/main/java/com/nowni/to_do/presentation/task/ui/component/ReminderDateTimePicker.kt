package com.nowni.to_do.presentation.task.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.nowni.to_do.R
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ReminderDateTimePicker(
    dateTime: LocalDateTime?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")
    val text = dateTime?.format(formatter) ?: stringResource(R.string.select_reminder_time)

    DatePickerButton(
        label = stringResource(R.string.reminder_date_time),
        value = text,
        icon = Icons.Default.Alarm,
        onClick = onClick,
        modifier = modifier,
    )
}
