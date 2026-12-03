plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.utxicotepec.menusandroid"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.utxicotepec.menusandroid"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }

}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    implementation("com.google.android.material:material:1.12.0")
    // Jetpack Compose
    val composeBom = platform(
        "androidx.compose:compose-bom:2026.09.00"
    )
    implementation(composeBom)
// Material Design 3
    implementation("androidx.compose.material3:material3")
// Interfaz de Compose
    implementation("androidx.compose.ui:ui")
}



