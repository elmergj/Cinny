package io.github.elmergj.cinny.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import io.github.elmergj.cinny.presentation.folders.FoldersScreen
import io.github.elmergj.cinny.presentation.notes.editor.NoteEditorScreen
import io.github.elmergj.cinny.presentation.notes.list.NotesScreen
import io.github.elmergj.cinny.presentation.reminders.editor.ReminderEditorScreen
import io.github.elmergj.cinny.presentation.reminders.list.RemindersScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Notes)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeAt(backStack.lastIndex)
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Notes> {
                NotesScreen()
            }

            entry<NoteEditor> {
                NoteEditorScreen()
            }

            entry<Folders> {
                FoldersScreen()
            }

            entry<Reminders> {
                RemindersScreen()
            }

            entry<ReminderEditor> {
                ReminderEditorScreen()
            }
        }
    )
}