
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cococare.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.cococare.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        buildConfigField(
            "String",
            "DEFAULT_API_BASE_URL",
            "\"http://10.0.2.2:8000/\""
        )

        buildConfigField(
            "String",
            "DEFAULT_API_TOKEN",
            "\"CocoCare-2026-ChangeThisToken\""
        )
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
