plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val bloomieStoreFile = System.getenv("BLOOMIE_KEYSTORE_PATH")
val bloomieStorePassword = System.getenv("BLOOMIE_STORE_PASSWORD")
val bloomieKeyAlias = System.getenv("BLOOMIE_KEY_ALIAS")
val bloomieKeyPassword = System.getenv("BLOOMIE_KEY_PASSWORD")

android {
    namespace = "com.rosiejournal.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.wonderly.app"
        minSdk = 23
        targetSdk = 35
        versionCode = 5
        versionName = "1.3"
    }

    signingConfigs {
        if (bloomieStoreFile != null && bloomieStorePassword != null &&
            bloomieKeyAlias != null && bloomieKeyPassword != null) {
            create("bloomie") {
                storeFile = file(bloomieStoreFile)
                storePassword = bloomieStorePassword
                keyAlias = bloomieKeyAlias
                keyPassword = bloomieKeyPassword
            }
        }
    }

    buildTypes {
        getByName("debug") {
            if (bloomieStoreFile != null && bloomieStorePassword != null &&
                bloomieKeyAlias != null && bloomieKeyPassword != null) {
                signingConfig = signingConfigs.getByName("bloomie")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
