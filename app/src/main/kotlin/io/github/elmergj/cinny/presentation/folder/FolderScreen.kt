package io.github.elmergj.cinny.presentation.folder

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FolderScreen(
    folderId: Long,
    onNoteClick: (Long) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Folder",
        modifier = modifier
    )
}