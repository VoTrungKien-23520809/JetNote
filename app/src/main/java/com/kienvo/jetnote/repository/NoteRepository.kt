package com.kienvo.jetnote.repository

import com.kienvo.jetnote.data.NoteDatabaseDao
import com.kienvo.jetnote.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import java.util.UUID
import javax.inject.Inject

class NoteRepository @Inject constructor(
    private val noteDatabaseDao: NoteDatabaseDao
) {
    suspend fun upsertNote(note: Note) = noteDatabaseDao.upsert(note)

    suspend fun updateNote(note: Note) = noteDatabaseDao.update(note)

    suspend fun deleteNote(note: Note) = noteDatabaseDao.deleteNote(note)

    suspend fun deleteAllNotes() = noteDatabaseDao.deleteAll()

    fun observeNoteById(id: UUID): Flow<Note?> =
        noteDatabaseDao.observeNoteById(id)
            .flowOn(Dispatchers.IO)
            .conflate()

    suspend fun getNoteById(id: UUID): Note? = noteDatabaseDao.getNoteById(id)

    fun getAllNotes(): Flow<List<Note>> =
        noteDatabaseDao.getNotes()
            .flowOn(Dispatchers.IO)
            .conflate()

    fun getNotesByQuery(query: String): Flow<List<Note>> =
        noteDatabaseDao.getNotesByQuery(query)
            .flowOn(Dispatchers.IO)
            .conflate()
}