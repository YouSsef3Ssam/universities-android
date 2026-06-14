package com.dge.universities.task.core.navigation.args

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class UniversityArgs(
    val alphaTwoCode: String,
    val country: String,
    val domains: List<String>,
    val name: String,
    val stateProvince: String?,
    val webPages: List<String>,
) : Parcelable
