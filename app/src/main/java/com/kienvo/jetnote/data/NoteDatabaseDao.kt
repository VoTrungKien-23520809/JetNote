package com.kienvo.jetnote.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.kienvo.jetnote.model.Note
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface NoteDatabaseDao {
    @Query("SELECT * from notes_tbl ORDER BY note_is_pinned DESC, note_entry_date DESC")
    fun getNotes(): Flow<List<Note>>

    @Query(
        "SELECT * from notes_tbl " +
            "WHERE note_title LIKE '%' || :searchQuery || '%' " +
            "OR note_description LIKE '%' || :searchQuery || '%' " +
            "ORDER BY note_is_pinned DESC, note_entry_date DESC"
    )
    fun getNotesByQuery(searchQuery: String): Flow<List<Note>>

    @Query("SELECT * from notes_tbl WHERE id = :id LIMIT 1")
    fun observeNoteById(id: UUID): Flow<Note?>

    @Query("SELECT * from notes_tbl WHERE id = :id LIMIT 1")
    suspend fun getNoteById(id: UUID): Note?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(note: Note)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(note: Note)

    @Query("DELETE from notes_tbl")
    suspend fun deleteAll()

    @Delete
    suspend fun deleteNote(note: Note)
}