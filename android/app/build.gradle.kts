plugins {
    id("com.android.application")
}

val ksFile = System.getenv("WR_KEYSTORE")

android {
    namespace = "com.ddsoftware.watchrank"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ddsoftware.watchrank"
        minSdk = 26
        targetSdk = 35
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1.0.${System.getenv("GITHUB_RUN_NUMBER") ?: "0"}"
    }

    signingConfigs {
        if (ksFile != null) {
            create("release") {
                storeFile = file(ksFile)
                storePassword = System.getenv("WR_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("WR_KEY_ALIAS")
                keyPassword = System.getenv("WR_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = if (ksFile != null) signingConfigs.getByName("release")
                            else signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
