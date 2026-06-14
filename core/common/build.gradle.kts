import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.compose.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.ksp)
}

android {
    namespace = NameSpace.Core.COMMON
}

dependencies {
    /** Hilt */
    implementation(libs.hilt)
    ksp(libs.hilt.ksp)
}
