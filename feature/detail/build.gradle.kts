plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    // 1. 添加这行以支持 kapt (解决你现在的报错)
    id("kotlin-kapt")

    // 2. 如果你在 libs.versions.toml 里定义了 hilt 插件，建议也加上它
    // 如果还没定义，可以先手动添加 Hilt 插件（前提是根目录配置好了）
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.software.detail"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    buildFeatures {
        viewBinding = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(project(":common")) // 依赖 common

    // Hilt 为 ViewModel 提供的支持
    implementation("com.google.dagger:hilt-android:2.44")
    kapt("com.google.dagger:hilt-compiler:2.44")

    // Fragment 扩展（用于 viewModels() 委托）
    implementation("androidx.fragment:fragment-ktx:1.6.1")

    // ExoPlayer (如果是视频详情页需要)
    implementation("androidx.media3:media3-exoplayer:1.1.0")
    implementation("androidx.media3:media3-ui:1.1.0")

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}