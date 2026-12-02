package io.github.elmergj.cinny.presentation.notes.list

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun NotesScreen(
    onNoteClick: (Long) -> Unit,
    onFolderClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Notessssssssssssssssss",
        modifier = modifier
    )
}