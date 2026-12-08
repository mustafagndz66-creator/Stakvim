plugins {
    id("com.android.application")
}

android {
    namespace = "com.foldtakvim.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.foldtakvim.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Kendi anahtarınız yoksa yayın sürümü de hata ayıklama anahtarıyla imzalanır,
            // böylece doğrudan telefona kurulabilir.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
