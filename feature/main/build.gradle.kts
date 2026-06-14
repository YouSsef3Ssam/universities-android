import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.compose.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    alias(libs.plugins.kotlin.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = NameSpace.Feature.MAIN
}

dependencies {
    /** Core Modules */
    implementation(projects.core.ui)
    implementation(projects.core.navigation)

    /** Feature Modules */
    implementation(projects.feature.universitiesList)
    implementation(projects.feature.universityDetails)

    /** Hilt */
    implementation(libs.hilt)
    ksp(libs.hilt.ksp)
}
