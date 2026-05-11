package com.kienvo.jetnote.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kienvo.jetnote.model.Note

@Database(entities = [Note::class], version = 4, exportSchema = false)
@TypeConverters(NoteTypeConverter::class)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDatabaseDao
}