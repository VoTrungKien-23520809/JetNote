package com.kienvo.jetnote

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// Từ khóa tối thượng để kích hoạt Hilt cho toàn bộ ứng dụng
@HiltAndroidApp
class NoteApplication : Application() {
}