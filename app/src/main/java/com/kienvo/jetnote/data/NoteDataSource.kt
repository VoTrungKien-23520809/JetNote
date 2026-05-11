package com.kienvo.jetnote.data

import com.kienvo.jetnote.model.Note

class NoteDataSource {
    fun loadNotes(): List<Note> {
        return listOf(
            Note(title = "Học Jetpack Compose", description = "Hoàn thành Section 18 Note App."),
            Note(title = "Họp Team Project", description = "Thảo luận với Nhật Đăng, Đạt và Quyền về kiến trúc Database cho Game App."),
            Note(title = "Nộp báo cáo UIT", description = "Chuẩn bị Đồ án chuyên ngành MLOps với Jenkins."),
            Note(title = "Đi siêu thị", description = "Mua thẻ Data mạng Khu B KTX.")
        )
    }
}