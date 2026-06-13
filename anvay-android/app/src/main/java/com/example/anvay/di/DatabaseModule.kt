package com.example.anvay.di

import android.content.Context
import androidx.room.Room
import com.example.anvay.data.db.AnvayDatabase
import com.example.anvay.data.db.MemoryDao
import com.example.anvay.data.db.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// ─────────────────────────────────────────────────────────────
//  DatabaseModule — Hilt DI module for Room database
// ─────────────────────────────────────────────────────────────

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAnvayDatabase(
        @ApplicationContext context: Context
    ): AnvayDatabase = Room.databaseBuilder(
        context,
        AnvayDatabase::class.java,
        "anvay_database"
    )
        .fallbackToDestructiveMigration()   // MVP — no migrations needed yet
        .build()

    @Provides
    @Singleton
    fun provideMemoryDao(db: AnvayDatabase): MemoryDao = db.memoryDao()

    @Provides
    @Singleton
    fun provideTaskDao(db: AnvayDatabase): TaskDao = db.taskDao()
}
