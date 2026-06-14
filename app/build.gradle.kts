import com.dge.universities.task.utils.NameSpace


plugins {
    id(libs.plugins.dge.android.application.get().pluginId)
    id(libs.plugins.dge.compose.get().pluginId)
    id(libs.plugins.dge.testing.unit.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.ksp)
}

android {
    namespace = NameSpace.APP

    defaultConfig {
        applicationId = NameSpace.APPLICATION_ID
    }
    buildFeatures.buildConfig = true
}

dependencies {
    /** Core Modules */
    implementation(projects.core.ui)

    /** Feature Modules */
    implementation(projects.feature.main)

    /** Hilt */
    implementation(libs.hilt)
    ksp(libs.hilt.ksp)

    /** Pluto */
    debugImplementation(libs.bundles.pluto.debug)
    releaseImplementation(libs.bundles.pluto.release)

    /** Unit Testing */
    testImplementation(libs.retrofit.converter.gson)
}
