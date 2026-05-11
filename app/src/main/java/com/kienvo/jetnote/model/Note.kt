package com.kienvo.jetnote.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant
import java.util.Date
import java.util.UUID

// Cấu trúc của một Ghi chú
// 1. Phù phép thành Table trong Database
@Entity(tableName = "notes_tbl")
data class Note(
    // 2. Định nghĩa Khóa Chính (Primary Key)
    @PrimaryKey
    val id: UUID = UUID.randomUUID(),

    // 3. Đổi tên cột cho đẹp
    @ColumnInfo(name = "note_title")
    val title: String,

    @ColumnInfo(name = "note_description")
    val description: String,

    @ColumnInfo(name = "note_entry_date")
    val entryDate: Date = Date.from(Instant.now()),

    @ColumnInfo(name = "note_color")
    val color: Int = 0xFFF28B82.toInt(), // Color cho Desktop của Note

    @ColumnInfo(name = "note_title_color")
    val titleColor: Int = 0xFF000000.toInt(), // <--- THÊM MỚI: Màu của chữ Tiêu đề

    @ColumnInfo(name = "note_desc_color")
    val descColor: Int = 0xFF000000.toInt(), // <--- THÊM MỚI: Màu của chữ Nội dung

    @ColumnInfo(name = "note_is_pinned")
    val isPinned: Boolean = false
)