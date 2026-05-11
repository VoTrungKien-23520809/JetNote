package com.kienvo.jetnote.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Migrations cho Room DB.
 *
 * Lưu ý: Code hiện tại đang dùng fallbackToDestructiveMigration() (xoá sạch dữ liệu).
 * File này chuẩn bị migration để app nâng cấp kiểu doanh nghiệp (giữ dữ liệu).
 */
object NoteMigrations {

    /**
     * 2 -> 3: Không đổi schema thực tế (entity Note vẫn cùng cột),
     * nhưng bump version để loại bỏ destructive migration và chuẩn hoá đường đi nâng cấp.
     */
    val MIGRATION_2_3: Migration = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            // No-op (schema unchanged)
        }
    }

    val MIGRATION_3_4: Migration = object : Migration(3, 4) {
        override fun migrate(db: SupportSQLiteDatabase) {
            // 0xFF000000.toInt() is -16777216 (Color.Black)
            db.execSQL("ALTER TABLE notes_tbl ADD COLUMN note_title_color INTEGER NOT NULL DEFAULT -16777216")
            db.execSQL("ALTER TABLE notes_tbl ADD COLUMN note_desc_color INTEGER NOT NULL DEFAULT -16777216")
        }
    }
}
