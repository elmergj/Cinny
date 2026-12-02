package io.github.elmergj.cinny.presentation.reminders.list

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun RemindersScreen(
    onReminderClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Reminders",
        modifier = modifier
    )
}