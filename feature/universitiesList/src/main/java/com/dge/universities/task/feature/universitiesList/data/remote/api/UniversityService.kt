package com.dge.universities.task.feature.universitiesList.data.remote.api

import com.dge.universities.task.feature.universitiesList.common.COUNTRY_QUERY_PARAMETER
import com.dge.universities.task.feature.universitiesList.common.GET_UNIVERSITIES_ENDPOINT
import com.dge.universities.task.feature.universitiesList.data.remote.dto.UniversityResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

internal interface UniversityService {
    @GET(GET_UNIVERSITIES_ENDPOINT)
    suspend fun getUniversitiesByCountry(
        @Query(COUNTRY_QUERY_PARAMETER) country: String,
    ): List<UniversityResponseDto>
}
