package com.thisisnihal.journalflow.data.repository

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import org.json.JSONArray

class EmotionLexicon @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private fun loadList(name: String): Set<String> {
        val input = context.assets.open("emotions/$name.json").bufferedReader().readText()
        val arr = JSONArray(input)
        return (0 until arr.length()).map { arr.getString(it) }.toSet()
    }

    val happy = loadList("happy")
    val sad = loadList("sad")
    val angry = loadList("angry")
    val tired = loadList("tired")
    val neutral = loadList("neutral")
    val excited = loadList("excited")
}
