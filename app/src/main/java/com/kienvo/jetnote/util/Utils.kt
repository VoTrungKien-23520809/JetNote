package com.kienvo.jetnote.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDate(time: Long): String {
    val date = Date(time)
    // Pattern "EEE, d MMM hh:mm a" sẽ ra dạng: "Sun, 5 May 10:30 AM"
    val format = SimpleDateFormat("EEE, d MMM hh:mm a", Locale.getDefault())
    return format.format(date)
}