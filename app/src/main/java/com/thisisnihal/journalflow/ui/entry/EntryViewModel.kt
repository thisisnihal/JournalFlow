package com.thisisnihal.journalflow.ui.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thisisnihal.journalflow.data.model.JournalEntry
import com.thisisnihal.journalflow.data.model.Mood
import com.thisisnihal.journalflow.data.repository.JournalRepository
import com.thisisnihal.journalflow.data.repository.MoodPredictor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class EntryViewModel @Inject constructor(
    private val repository: JournalRepository,
    private val moodPredictor: MoodPredictor
) : ViewModel() {

    private val _uiState = MutableStateFlow<EntryUiState?>(null)
    val uiState: StateFlow<EntryUiState?> = _uiState.asStateFlow()

    fun load(date: LocalDate) {
        viewModelScope.launch {
            repository.entryForDate(date).collectLatest { entry ->
                if (entry == null) {
                    _uiState.value = EntryUiState(date = date)
                } else {
                    _uiState.value = EntryUiState(
                        date = date,
                        title = entry.title,
                        content = entry.content,
                        mood = entry.mood,
                        isExisting = true
                    )
                }
            }
        }
    }

    fun updateTitle(newTitle: String) {
        val current = _uiState.value ?: return
        _uiState.value = current.copy(title = newTitle)
    }

    fun updateContent(newContent: String) {
        val current = _uiState.value ?: return
        _uiState.value = current.copy(content = newContent)
    }

    fun updateMood(mood: Mood) {
        val current = _uiState.value ?: return
        _uiState.value = current.copy(mood = mood)
    }

    fun save() {
        val state = _uiState.value ?: return
        viewModelScope.launch {
            repository.upsert(
                JournalEntry(
                    id = 0,
                    date = state.date,
                    title = state.title,
                    content = state.content,
                    mood = state.mood
                )
            )
        }
    }

    fun suggestMood() {
        val current = _uiState.value ?: return
        viewModelScope.launch {
            val prediction = moodPredictor.predict(current.content)
            if (prediction != null) {
                _uiState.value = current.copy(mood = prediction.mood)
            }
        }
    }

}
