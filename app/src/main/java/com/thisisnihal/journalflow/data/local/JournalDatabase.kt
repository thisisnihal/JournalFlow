package com.thisisnihal.journalflow.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.thisisnihal.journalflow.data.model.JournalEntry

@Database(
    entities = [JournalEntry::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(
    LocalDateConverter::class,
    MoodConverter::class
)
abstract class JournalDatabase : RoomDatabase() {
    abstract fun journalDao(): JournalDao
}
