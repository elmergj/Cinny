package io.github.elmergj.cinny.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Notes : NavKey

@Serializable
data class NoteEditor(
    val noteId: Long? = null,
    val folderId: Long? = null
) : NavKey

@Serializable
data class Folder(
    val folderId: Long
) : NavKey

@Serializable
data object Reminders : NavKey

@Serializable
data class ReminderEditor(
    val reminderId: Long? = null
) : NavKey
