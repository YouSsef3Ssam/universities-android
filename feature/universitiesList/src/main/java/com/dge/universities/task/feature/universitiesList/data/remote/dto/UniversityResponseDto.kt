package com.dge.universities.task.feature.universitiesList.data.remote.dto

import com.google.gson.annotations.SerializedName

internal data class UniversityResponseDto(
    @SerializedName("alpha_two_code")
    val alphaTwoCode: String? = null,
    @SerializedName("country")
    val country: String? = null,
    @SerializedName("domains")
    val domains: List<String?>? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("state-province")
    val stateProvince: String? = null,
    @SerializedName("web_pages")
    val webPages: List<String?>? = null,
)
