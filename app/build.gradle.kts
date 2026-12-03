plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.toji.test3.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.toji.test3.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        vectorDrawables.useSupportLibrary = true
    }

    val keystorePath = System.getenv("TOJI_KEYSTORE_PATH")
    val keystoreFile = keystorePath?.takeIf { it.isNotBlank() }?.let { file(it) }
    signingConfigs {
        if (keystoreFile?.exists() == true) {
            create("release") {
                storeFile = keystoreFile
                storePassword = System.getenv("TOJI_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("TOJI_KEY_ALIAS")
                keyPassword = System.getenv("TOJI_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            if (keystoreFile?.exists() == true) {
                signingConfig = signingConfigs.getByName("release")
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
    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    
implementation(platform("androidx.compose:compose-bom:2025.11.00"))

implementation("androidx.activity:activity-compose:1.12.0")
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-tooling-preview")
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.material:material-icons-extended")

debugImplementation("androidx.compose.ui:ui-tooling")

}
