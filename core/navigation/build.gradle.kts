import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.compose.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    id("kotlin-parcelize")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = NameSpace.Core.NAVIGATION
}

dependencies {
    /** Navigation */
    api(libs.compose.navigation)

    /** Utils */
    implementation(libs.kotlinx.serialization.json)
}
