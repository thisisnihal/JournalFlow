package com.thisisnihal.journalflow.di

import android.content.Context
import androidx.room.Room
import com.thisisnihal.journalflow.data.local.JournalDao
import com.thisisnihal.journalflow.data.local.JournalDatabase
import com.thisisnihal.journalflow.data.repository.JournalRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideJournalDatabase(
        @ApplicationContext context: Context
    ): JournalDatabase {
        return Room.databaseBuilder(
            context,
            JournalDatabase::class.java,
            "journal_db"
        ).build()
    }

    @Provides
    fun provideJournalDao(db: JournalDatabase): JournalDao {
        return db.journalDao()
    }

    @Provides
    @Singleton
    fun provideJournalRepository(
        journalDao: JournalDao
    ): JournalRepository {
        return JournalRepository(journalDao)
    }
}
