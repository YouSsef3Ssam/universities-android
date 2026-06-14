// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
        mavenCentral()
    }

    dependencies {
        classpath(libs.android.gradle.plugin)
        classpath(libs.kotlin.gradle.plugin)
        classpath(libs.compose.plugin)
    }
}

plugins {
    alias(libs.plugins.dge.android.application) apply false
    alias(libs.plugins.dge.android.library) apply false
    alias(libs.plugins.dge.linting) apply false
    alias(libs.plugins.dge.compose) apply false
    alias(libs.plugins.dge.testing.unit) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.kotlin.ksp) apply false
    alias(libs.plugins.android.secrets) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.junit5.pluing) apply false
}