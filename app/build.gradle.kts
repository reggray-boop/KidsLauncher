plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.kidslauncher.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kidslauncher.app"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    // Release signing: uses your own key when the build server provides one
    // (see README, "Build the APK on GitHub"), otherwise the debug key.
    fun env(name: String): String? = System.getenv(name)?.takeIf { it.isNotBlank() }
    val keystoreFile = env("KEYSTORE_FILE")
    signingConfigs {
        if (keystoreFile != null) {
            create("release") {
                storeFile = file(keystoreFile)
                storePassword = env("KEYSTORE_PASSWORD")
                // KEY_ALIAS / KEY_PASSWORD are optional: the build server detects the alias,
                // and the key password defaults to the keystore password.
                keyAlias = env("KEY_ALIAS") ?: env("DETECTED_KEY_ALIAS")
                keyPassword = env("KEY_PASSWORD") ?: env("KEYSTORE_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName(if (keystoreFile != null) "release" else "debug")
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
