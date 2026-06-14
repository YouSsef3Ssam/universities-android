package com.dge.universities.task.feature.universitiesList.common.di

import android.content.Context
import androidx.room.Room
import com.dge.universities.task.feature.universitiesList.common.DATABASE_NAME
import com.dge.universities.task.feature.universitiesList.data.local.UniversitiesDatabase
import com.dge.universities.task.feature.universitiesList.data.local.dao.UniversitiesDao
import com.pluto.plugins.rooms.db.PlutoRoomsDBWatcher
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {
    @Provides
    @Singleton
    fun provideUniversitiesDatabase(
        @ApplicationContext context: Context,
    ): UniversitiesDatabase {
        return Room.databaseBuilder(
            context,
            UniversitiesDatabase::class.java,
            DATABASE_NAME,
        )
            .fallbackToDestructiveMigration(true)
            .build()
            .apply {
                PlutoRoomsDBWatcher.watch(DATABASE_NAME, UniversitiesDatabase::class.java)
            }
    }

    @Provides
    @Singleton
    fun provideUniversitiesDao(database: UniversitiesDatabase): UniversitiesDao = database.universitiesDao()
}
