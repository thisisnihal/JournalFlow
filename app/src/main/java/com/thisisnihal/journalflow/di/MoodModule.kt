package com.thisisnihal.journalflow.di

import android.content.Context
import com.thisisnihal.journalflow.data.repository.EmotionLexicon
import com.thisisnihal.journalflow.data.repository.LexiconMoodPredictor
import com.thisisnihal.journalflow.data.repository.MoodPredictor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MoodModule {

    @Provides
    @Singleton
    fun provideEmotionLexicon(
        @ApplicationContext context: Context
    ): EmotionLexicon = EmotionLexicon(context)

    @Provides
    @Singleton
    fun provideMoodPredictor(
        lexicon: EmotionLexicon
    ): MoodPredictor = LexiconMoodPredictor(lexicon)
}
