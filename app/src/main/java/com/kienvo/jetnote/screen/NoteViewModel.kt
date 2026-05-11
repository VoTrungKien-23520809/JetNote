package com.kienvo.jetnote.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kienvo.jetnote.model.Note
import com.kienvo.jetnote.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val noteList: StateFlow<List<Note>> =
        _searchQuery
            .debounce(250)
            .flatMapLatest { query ->
                if (query.isBlank()) repository.getAllNotes() else repository.getNotesByQuery(query)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    private val _editingNoteId = MutableStateFlow<UUID?>(null)

    val editingNote: StateFlow<Note?> =
        _editingNoteId
            .flatMapLatest { id ->
                if (id == null) {
                    kotlinx.coroutines.flow.flowOf(null)
                } else {
                    repository.observeNoteById(id)
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = null
            )

    fun startCreateNewNote() {
        _editingNoteId.value = null
    }

    fun startEditNote(noteId: UUID) {
        _editingNoteId.value = noteId
    }

    fun upsertNote(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.upsertNote(note)
    }

    fun removeNote(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteNote(note)
    }
}