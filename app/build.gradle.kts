plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.ratnakardwivedi1071994.shayriapp"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.ratnakardwivedi1071994.shayriapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 5
        versionName = "3.2.3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}