package com.nowni.to_do.presentation.task.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nowni.to_do.R
import com.nowni.to_do.core.ui.theme.ToDoTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun DueDatePicker(
    date: LocalDate?, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
    val text = date?.format(formatter) ?: stringResource(R.string.no_due_date)

    DatePickerButton(stringResource(R.string.due_date), text, Icons.Default.Event, onClick, modifier)
}

@Composable
internal fun DatePickerButton(
    label: String,
    value: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraSmall,
    ) {
        Column(Modifier.weight(1f).padding(end = 8.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.bodyLarge)
        }
        Icon(icon, contentDescription = null)
    }
}

@Preview(showBackground = true)
@Composable
private fun DueDatePickerPreview() {
    ToDoTheme {
        DueDatePicker(
            date = LocalDate.now(), onClick = {})

    }

}
