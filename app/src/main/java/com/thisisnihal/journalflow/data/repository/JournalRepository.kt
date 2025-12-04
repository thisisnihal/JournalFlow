package com.thisisnihal.journalflow.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.thisisnihal.journalflow.data.local.JournalDao
import com.thisisnihal.journalflow.data.model.JournalEntry
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class JournalRepository @Inject constructor(
    private val journalDao: JournalDao
) {

    @RequiresApi(Build.VERSION_CODES.O)
    fun entriesForMonth(month: YearMonth): Flow<List<JournalEntry>> {
        val start = month.atDay(1)
        val end = month.atEndOfMonth()
        return journalDao.entriesBetween(start, end)
    }

    fun entryForDate(date: LocalDate): Flow<JournalEntry?> {
        return journalDao.entryForDate(date)
    }

    suspend fun upsert(entry: JournalEntry) {
        journalDao.upsert(entry)
    }
}
