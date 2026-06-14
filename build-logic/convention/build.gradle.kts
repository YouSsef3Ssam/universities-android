plugins {
    `kotlin-dsl`
}

group = "com.dge.universities.task.buildlogic"

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
    implementation(libs.ktlint.gradle)
    implementation(libs.detekt.gradle)
}

gradlePlugin {
    /**
     * Register convention plugins so they are available in the build scripts of the application
     */
    plugins {
        register("dgeUniversitiesAndroidApplication") {
            id = "dge.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("dgeUniversitiesAndroidLibrary") {
            id = "dge.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("dgeUniversitiesCompose") {
            id = "dge.compose"
            implementationClass = "ComposeConventionPlugin"
        }
        register("dgeUniversitiesUnitTest") {
            id = "dge.testing.unit"
            implementationClass = "UnitTestingConventionPlugin"
        }
        register("dgeUniversitiesLinting") {
            id = "dge.linting"
            implementationClass = "LintingConventionPlugin"
        }
    }
}