package io.github.elmergj.cinny.presentation.reminders.editor

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ReminderEditorScreen(
    reminderId: Long?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Reminder Editor",
        modifier = modifier
    )
}