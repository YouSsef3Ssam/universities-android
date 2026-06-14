package com.dge.universities.task.feature.universitiesList.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.dge.universities.task.feature.universitiesList.common.UNIVERSITIES_TABLE_NAME
import com.dge.universities.task.feature.universitiesList.data.local.converters.ListStringConverter

@Entity(tableName = UNIVERSITIES_TABLE_NAME)
@TypeConverters(ListStringConverter::class)
internal class UniversityEntity(
    @PrimaryKey
    val id: String,
    val alphaTwoCode: String,
    val country: String,
    val domains: List<String>,
    val name: String,
    val stateProvince: String?,
    val webPages: List<String>,
)
