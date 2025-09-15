plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")        // ⚡ 不写版本号
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" // ⚡ 必须和 Kotlin 一致
}

android {
    namespace = "com.example.hw2_2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.hw2_2"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.05.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.0")

    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
