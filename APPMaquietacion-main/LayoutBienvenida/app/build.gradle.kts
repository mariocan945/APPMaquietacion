
plugins {
    id("com.android.application") version "8.13.0" // He tenido que bajar la versión de 8.4.2 a 8.3.2
    // Una versión común para Kotlin que funciona bien con AGP 8.3.2 es 1.9.22 o similar.
}

android {
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.layoutexamples"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    namespace = "com.example.layoutexamples"
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}
