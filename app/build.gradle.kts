plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.workbench"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.workbench"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":feature-legacy-xml"))
    implementation(project(":feature-broken-ui"))
    implementation(project(":feature-logic-gap"))
    implementation("androidx.activity:activity-ktx:1.9.3")
}