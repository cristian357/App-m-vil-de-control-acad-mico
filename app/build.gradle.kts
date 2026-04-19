plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.controlacademico"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.controlacademico"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Librerías básicas
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("io.github.jan-tennert.supabase:gotrue-kt:2.5.0")
    implementation("io.ktor:ktor-client-android:2.3.0")
    // OKHTTP (CLAVE)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}