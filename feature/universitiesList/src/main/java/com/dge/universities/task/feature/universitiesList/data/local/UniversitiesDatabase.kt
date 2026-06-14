package com.dge.universities.task.feature.universitiesList.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.dge.universities.task.feature.universitiesList.data.local.converters.ListStringConverter
import com.dge.universities.task.feature.universitiesList.data.local.dao.UniversitiesDao
import com.dge.universities.task.feature.universitiesList.data.local.entities.UniversityEntity

@Database(
    entities = [
        UniversityEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
@TypeConverters(ListStringConverter::class)
internal abstract class UniversitiesDatabase : RoomDatabase() {
    abstract fun universitiesDao(): UniversitiesDao
}
