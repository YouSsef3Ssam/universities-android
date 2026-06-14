package com.dge.universities.task.feature.universitiesList.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.dge.universities.task.feature.universitiesList.common.UNIVERSITIES_TABLE_NAME
import com.dge.universities.task.feature.universitiesList.data.local.entities.UniversityEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface UniversitiesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(universities: List<UniversityEntity>)

    @Query("SELECT * FROM $UNIVERSITIES_TABLE_NAME WHERE country = :country")
    fun getAllUniversities(country: String): Flow<List<UniversityEntity>>

    @Query("DELETE FROM $UNIVERSITIES_TABLE_NAME")
    suspend fun clearUniversities()
}
