package com.kienvo.jetnote.di

import android.content.Context
import androidx.room.Room
import com.kienvo.jetnote.data.NoteDatabase
import com.kienvo.jetnote.data.NoteDatabaseDao
import com.kienvo.jetnote.data.NoteMigrations
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    // 1. Dạy Hilt cách cung cấp DAO
    @Singleton
    @Provides
    fun provideNoteDao(noteDatabase: NoteDatabase): NoteDatabaseDao {
        return noteDatabase.noteDao()
    }

    // 2. Dạy Hilt cách cung cấp Database (Chỉ 1 bản duy nhất toàn app)
    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): NoteDatabase {
        return Room.databaseBuilder(
            context,
            NoteDatabase::class.java,
            "notes_db" // Tên file database lưu trong máy
        )
            .addMigrations(NoteMigrations.MIGRATION_2_3, NoteMigrations.MIGRATION_3_4)
            .build()
    }
}