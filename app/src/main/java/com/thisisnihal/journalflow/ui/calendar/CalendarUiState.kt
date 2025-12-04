package com.thisisnihal.journalflow.ui.calendar

import com.thisisnihal.journalflow.data.model.Mood
import java.time.LocalDate
import java.time.YearMonth


data class CalendarUiState(
    val currentMonth: YearMonth = YearMonth.now(),
    val moodsByDate: Map<LocalDate, Mood> = emptyMap()
)
