import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.compose.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    id(libs.plugins.dge.testing.unit.get().pluginId)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.ksp)
}

android {
    namespace = NameSpace.Feature.UNIVERSITIES_LIST
}

dependencies {
    /** Core Modules */
    implementation(projects.core.ui)
    implementation(projects.core.navigation)
    implementation(projects.core.localization)
    implementation(projects.core.common)
    implementation(projects.core.network)

    /** UI */
    implementation(libs.material.icons.extended)

    /** Hilt */
    implementation(libs.hilt)
    implementation(libs.hilt.navigation.compose)
    ksp(libs.hilt.ksp)

    /** Storage */
    implementation(libs.bundles.storage.room)
    ksp(libs.room.compiler)

    /** Pluto Room Database */
    debugImplementation(libs.pluto.room.debug)
    releaseImplementation(libs.pluto.room.release)
}
