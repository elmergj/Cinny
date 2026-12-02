package io.github.elmergj.cinny.presentation.notes.editor

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.elmergj.cinny.domain.model.Note
import io.github.elmergj.cinny.domain.repository.NoteRepository
import io.github.elmergj.cinny.domain.usecase.notes.NoteAutosaveCoordinator
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.Instant
import javax.inject.Inject

@HiltViewModel
class NoteEditorViewModel @Inject constructor(
    private val noteRepository: NoteRepository,
    private val autosaveCoordinator: NoteAutosaveCoordinator,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private companion object {
        const val NOTE_ID_KEY = "editor_note_id"
    }

    private val _noteId = MutableStateFlow<Long?>(null)
    val noteId = _noteId.asStateFlow()

    private val _title = MutableStateFlow("")
    val title = _title.asStateFlow()

    private val _content = MutableStateFlow("")
    val content = _content.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _isClosing = MutableStateFlow(false)
    val isClosing = _isClosing.asStateFlow()

    val isSaving = autosaveCoordinator.isSaving

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private var initialized = false

    init {
        viewModelScope.launch {
            autosaveCoordinator.saveError.collect { failed ->
                if (failed) {
                    _error.value = "Failed to save note"
                } else if (_error.value == "Failed to save note") {
                    _error.value = null
                }
            }
        }
    }

    fun initialize(
        noteId: Long?,
        folderId: Long?
    ) {
        if (initialized || _isLoading.value || _isClosing.value) return

        _isLoading.value = true

        viewModelScope.launch {
            try {
                _error.value = null

                val existingId =
                    savedStateHandle.get<Long>(NOTE_ID_KEY) ?: noteId

                val id = existingId ?: createNote(folderId)

                savedStateHandle[NOTE_ID_KEY] = id

                loadNote(id)

                initialized = true

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = "Failed to initialize note"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun createNote(folderId: Long?): Long {
        val now = Instant.now()

        val note = Note(
            id = 0L,
            title = "",
            content = "",
            createdAt = now,
            updatedAt = now,
            folderId = folderId,
            isPinned = false
        )

        return noteRepository.createNote(note)
    }

    private suspend fun loadNote(id: Long) {
        val note = noteRepository.getNoteById(id)
            ?: error("Note not found")

        autosaveCoordinator.setNote(note)

        _noteId.value = note.id
        _title.value = note.title
        _content.value = note.content
    }

    fun onTitleChanged(value: String) {
        if (!initialized || _isClosing.value ||
            _title.value == value
        ) return

        _title.value = value
        scheduleAutosave()
    }

    fun onContentChanged(value: String) {
        if (!initialized || _isClosing.value ||
            _content.value == value
        ) return

        _content.value = value
        scheduleAutosave()
    }

    private fun scheduleAutosave() {
        if (_noteId.value == null) return

        autosaveCoordinator.onEdited(
            title = _title.value,
            content = _content.value,
            scope = viewModelScope
        )
    }

    fun closeNote(onClosed: () -> Unit) {
        if (_isClosing.value || _isLoading.value) return

        _isClosing.value = true

        viewModelScope.launch {
            try {
                if (autosaveCoordinator.flush()) {
                    autosaveCoordinator.clear()
                    onClosed()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = "Failed to close note"
            } finally {
                _isClosing.value = false
            }
        }
    }
}