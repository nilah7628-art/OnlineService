plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.onlineservice"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.onlineservice"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // Library lifecycle dan navigation untuk navigation drawer
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    // Library untuk menampilkan gambar bulat (circle)
    implementation(libs.circleimageview)

    // Library meenampilkan gambar melalui url
    implementation(libs.glide)
    annotationProcessor(libs.glide.compiler)

    // Library untuk menampilkan gambar bergerak splashscreen
    implementation(libs.lottie)

    // Library untuk request API
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)

    // Library untuk logging hasil request API
    implementation(libs.okhttp.logging.interceptor)

    // Library untuk permission dan file picker
    implementation(libs.easypermissions)
    implementation(libs.imagepicker)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}
