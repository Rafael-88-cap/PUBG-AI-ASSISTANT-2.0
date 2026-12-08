plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.pubgboostai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.pubgboostai"
        minSdk = 26
        targetSdk = 35
        versionCode = 7
        versionName = "7.0"
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation(
        platform("androidx.compose:compose-bom:2025.05.00")
    )
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
}
