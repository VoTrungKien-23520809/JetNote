package com.kienvo.jetnote.data

import androidx.room.TypeConverter
import java.util.Date
import java.util.UUID

class NoteTypeConverter {
    // 1. Chuyển đổi UUID <-> String
    @TypeConverter
    fun fromUUID(uuid: UUID?): String? {
        return uuid?.toString()
    }

    @TypeConverter
    fun toUUID(uuidString: String?): UUID? {
        return uuidString?.let { UUID.fromString(it) }
    }

    // 2. Chuyển đổi Date <-> Long (Timestamp)
    @TypeConverter
    fun fromDate(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun toDate(timestamp: Long?): Date? {
        return timestamp?.let { Date(it) }
    }
}