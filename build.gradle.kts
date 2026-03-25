// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.android.library) apply false
    // Hilt 插件
    id("com.google.dagger.hilt.android") version "2.44" apply false

    // Kotlin Serialization 插件
    id("org.jetbrains.kotlin.plugin.serialization") version "1.8.20" apply false
}