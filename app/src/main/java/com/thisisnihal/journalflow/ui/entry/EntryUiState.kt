package com.thisisnihal.journalflow.ui.entry

import com.thisisnihal.journalflow.data.model.Mood
import java.time.LocalDate

data class EntryUiState(
    val date: LocalDate,
    val title: String = "",
    val content: String = "",
    val mood: Mood = Mood.NEUTRAL,
    val isExisting: Boolean = false
)
