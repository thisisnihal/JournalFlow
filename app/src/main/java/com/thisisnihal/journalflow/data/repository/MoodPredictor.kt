package com.thisisnihal.journalflow.data.repository

import com.thisisnihal.journalflow.data.model.Mood
import com.thisisnihal.journalflow.data.model.MoodPrediction

interface MoodPredictor {
    suspend fun predict(text: String): MoodPrediction?
}
