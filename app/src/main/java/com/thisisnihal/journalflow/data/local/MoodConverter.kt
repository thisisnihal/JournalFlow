package com.thisisnihal.journalflow.data.local

import androidx.room.TypeConverter
import com.thisisnihal.journalflow.data.model.Mood

class MoodConverter {

    @TypeConverter
    fun fromString(value: String?): Mood? {
        return value?.let { Mood.valueOf(it) }
    }

    @TypeConverter
    fun toString(mood: Mood?): String? {
        return mood?.name
    }
}
