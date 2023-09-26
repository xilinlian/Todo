package com.thoughtworks.todo.data.datasource

import androidx.room.TypeConverter
import java.util.Calendar

class DateConverters {
    @TypeConverter
    fun calenderToTimestamp(calendar: Calendar): Long? {
        return calendar.timeInMillis
    }

    @TypeConverter
    fun fromTimestamp(timestamp: Long): Calendar? {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        return calendar
    }
}