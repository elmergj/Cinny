package io.github.elmergj.cinny.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import io.github.elmergj.cinny.presentation.components.AppBottomBar
import io.github.elmergj.cinny.presentation.components.AppFloatingActionButton
import io.github.elmergj.cinny.presentation.folder.FolderScreen
import io.github.elmergj.cinny.presentation.notes.editor.NoteEditorScreen
import io.github.elmergj.cinny.presentation.notes.list.NotesScreen
import io.github.elmergj.cinny.presentation.reminders.editor.ReminderEditorScreen
import io.github.elmergj.cinny.presentation.reminders.list.RemindersScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

    val snackbarHostState = remember { SnackbarHostState() }
    val notesBackStack = rememberNavBackStack(Notes)
    val remindersBackStack = rememberNavBackStack(Reminders)

    var selectedTab by rememberSaveable {
        mutableStateOf(AppTab.NOTES)
    }

    val backStack = when (selectedTab) {
        AppTab.NOTES -> notesBackStack
        AppTab.REMINDERS -> remindersBackStack
    }

    fun navigateBack() {
        when {
            backStack.size > 1 -> {
                backStack.removeAt(backStack.lastIndex)
            }

            selectedTab == AppTab.REMINDERS -> {
                selectedTab = AppTab.NOTES
            }
        }
    }

    BackHandler(
        enabled = selectedTab == AppTab.REMINDERS &&
                backStack.size == 1
    ) {
        navigateBack()
    }

    val currentRoute = backStack.last()

    val showBottomBar =
        currentRoute !is NoteEditor &&
                currentRoute !is ReminderEditor

    val showFab = when (currentRoute) {
        Notes, Reminders, is Folder -> true
        else -> false
    }

    val appEntryProvider = entryProvider {
        entry<Notes> {
            NotesScreen(
                onNoteClick = { noteId ->
                    notesBackStack.add(NoteEditor(noteId = noteId))
                },
                onFolderClick = { folderId ->
                    notesBackStack.add(Folder(folderId = folderId))
                }
            )
        }

        entry<Folder> { route ->
            FolderScreen(
                folderId = route.folderId,
                onNoteClick = { noteId ->
                    notesBackStack.add(NoteEditor(noteId = noteId))
                },
                onBack = ::navigateBack
            )
        }

        entry<NoteEditor> { route ->
            NoteEditorScreen(
                noteId = route.noteId,
                folderId = route.folderId,
                onBack = ::navigateBack
            )
        }

        entry<Reminders> {
            RemindersScreen(
                onReminderClick = { reminderId ->
                    remindersBackStack.add(
                        ReminderEditor(reminderId = reminderId)
                    )
                }
            )
        }

        entry<ReminderEditor> { route ->
            ReminderEditorScreen(
                reminderId = route.reminderId,
                onBack = ::navigateBack
            )
        }
    }

    val notesEntries = rememberDecoratedNavEntries(
        backStack = notesBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = appEntryProvider
    )

    val remindersEntries = rememberDecoratedNavEntries(
        backStack = remindersBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = appEntryProvider
    )

    val activeEntries = when (selectedTab) {
        AppTab.NOTES -> notesEntries
        AppTab.REMINDERS -> remindersEntries
    }

    AppShell(
        modifier = modifier.fillMaxSize(),
        snackbarHostState = snackbarHostState,
        bottomBar = {
            if (showBottomBar) {
                AppBottomBar(
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        if (selectedTab == tab) {
                            while (backStack.size > 1) {
                                backStack.removeAt(backStack.lastIndex)
                            }
                        } else {
                            selectedTab = tab
                        }
                    }
                )
            }
        },
        floatingActionButton = {
            if (showFab) {
                AppFloatingActionButton(
                    contentDescription = when (currentRoute) {
                        Reminders -> "Create reminder"
                        else -> "Create note"
                    },
                    onClick = {
                        when (currentRoute) {
                            Notes -> {
                                backStack.add(NoteEditor())
                            }

                            is Folder -> {
                                backStack.add(
                                    NoteEditor(folderId = currentRoute.folderId)
                                )
                            }

                            Reminders -> {
                                backStack.add(ReminderEditor())
                            }

                            else -> Unit
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            entries = activeEntries,
            onBack = ::navigateBack
        )
    }
}