import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    id(libs.plugins.dge.testing.unit.get().pluginId)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.ksp)
    id("kotlin-parcelize")
}

android {
    namespace = NameSpace.Feature.UNIVERSITY_DETAILS

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    /** UI */
    implementation(libs.bundles.androidx)
    implementation(libs.constraintlayout)

    /** Core Modules */
    implementation(projects.core.ui)
    implementation(projects.core.localization)
    implementation(projects.core.navigation)
    implementation(projects.core.common)

    /** Hilt */
    implementation(libs.hilt)
    ksp(libs.hilt.ksp)
}
