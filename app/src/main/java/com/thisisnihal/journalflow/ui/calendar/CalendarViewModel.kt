package com.thisisnihal.journalflow.ui.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thisisnihal.journalflow.data.repository.JournalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val journalRepository: JournalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState.asStateFlow()

    init {
        observeMonth(_uiState.value.currentMonth)
    }

    fun onMonthChanged(month: YearMonth) {
        _uiState.value = _uiState.value.copy(currentMonth = month)
        observeMonth(month)
    }

    private fun observeMonth(month: YearMonth) {
        viewModelScope.launch {
            journalRepository.entriesForMonth(month).collectLatest { entries ->
                val map = entries.associate { it.date to it.mood }
                _uiState.value = _uiState.value.copy(moodsByDate = map)
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun daysForMonth(): List<LocalDate?> {
        val month = _uiState.value.currentMonth
        val firstOfMonth = month.atDay(1)
        val firstDayOfWeek = firstOfMonth.dayOfWeek.value % 7
        val daysInMonth = month.lengthOfMonth()
        val cells = mutableListOf<LocalDate?>()
        repeat(firstDayOfWeek) { cells.add(null) }
        for (day in 1..daysInMonth) {
            cells.add(month.atDay(day))
        }
        while (cells.size % 7 != 0) {
            cells.add(null)
        }
        return cells
    }
}
