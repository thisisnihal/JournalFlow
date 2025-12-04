package com.thisisnihal.journalflow.data.repository

import com.thisisnihal.journalflow.data.model.Mood
import com.thisisnihal.journalflow.data.model.MoodPrediction
import javax.inject.Inject
import kotlin.math.abs

class LexiconMoodPredictor @Inject constructor(
    private val lexicon: EmotionLexicon
) : MoodPredictor {

    override suspend fun predict(text: String): MoodPrediction? {
        if (text.isBlank()) return null

        val lower = text.lowercase()
        val words = lower.split(" ", ",", ".", "!", "?", ";", ":")

        val scoreMap = mutableMapOf<Mood, Int>()

        fun countMatches(list: Set<String>, mood: Mood) {
            val count = words.count { it in list }
            scoreMap[mood] = count
        }

        countMatches(lexicon.happy, Mood.HAPPY)
        countMatches(lexicon.excited, Mood.EXCITED)
        countMatches(lexicon.sad, Mood.SAD)
        countMatches(lexicon.angry, Mood.ANGRY)
        countMatches(lexicon.tired, Mood.TIRED)
        countMatches(lexicon.neutral, Mood.NEUTRAL)

        val best = scoreMap.maxByOrNull { it.value } ?: return null

        val confidence = best.value.toFloat() / (words.size + 1)

        return MoodPrediction(best.key, abs(confidence))
    }
}
