package com.thisisnihal.journalflow.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.thisisnihal.journalflow.data.model.JournalEntry
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {

    @Query("SELECT * FROM journal_entries WHERE date BETWEEN :start AND :end ORDER BY date ASC")
    fun entriesBetween(start: LocalDate, end: LocalDate): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_entries WHERE date = :date LIMIT 1")
    fun entryForDate(date: LocalDate): Flow<JournalEntry?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entry: JournalEntry)
}
