import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
    id(libs.plugins.dge.linting.get().pluginId)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.ksp)
    alias(libs.plugins.android.secrets)
}

secrets {
    defaultPropertiesFileName = "network.properties"
}

android {
    namespace = NameSpace.Core.NETWORK
    buildFeatures.buildConfig = true
}

dependencies {
    /** Hilt */
    implementation(libs.hilt)
    ksp(libs.hilt.ksp)

    /** Ktor - Network */
    api(libs.bundles.retrofit)

    /** Pluto */
    debugImplementation(libs.bundles.pluto.debug)
    releaseImplementation(libs.bundles.pluto.release)
}
