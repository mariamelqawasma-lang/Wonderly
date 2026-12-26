plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.rosiejournal.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.wonderly.app.preview"
        minSdk = 23
        targetSdk = 35
        versionCode = 3
        versionName = "1.1-preview"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
