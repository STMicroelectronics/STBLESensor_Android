/*
 * Copyright (c) 2022(-0001) STMicroelectronics.
 * All rights reserved.
 * This software is licensed under terms that can be found in the LICENSE file in
 * the root directory of this software component.
 * If no LICENSE file comes with this software, it is provided AS-IS.
 */

val stCompileSdk = rootProject.extra["stCompileSdk"] as Int
val stCompileSdkMinor = rootProject.extra["stCompileSdkMinor"] as Int
val stMinSdk = rootProject.extra["stMinSdk"] as Int

plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.googleHilt)
    
    alias(libs.plugins.devtoolsKsp)
    
    alias(libs.plugins.kotlinSerialization)
}


android {
    namespace = "com.st.high_speed_data_log"
    //compileSdk = stCompileSdk
    compileSdk {
        version = release(stCompileSdk) {
           minorApiLevel = stCompileSdkMinor
        }
    }

    defaultConfig {
        minSdk = stMinSdk

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    configurations.all {
        exclude(group = "org.bouncycastle", module = "bcprov-jdk18on")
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
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
        buildConfig = true
        viewBinding = true
    }
}

hilt {
    enableAggregatingTask = true
}

dependencies {
    // Blue ST module:
    // - Core
    implementation(project(":st_core"))
    // - UI
    implementation(project(":st_ui"))
    // - Preferences
    implementation(project(":st_preferences"))
    // - PnP-L
    implementation(project(":st_pnpl"))

    // Blue ST SDK
    implementation(libs.st.sdk)

    // MPAndroid Chart
    //implementation(libs.philjay.mpandroidchart)

    // Hilt
    implementation(libs.hilt.android)
    
    implementation(libs.androidx.compose.material3)
    ksp(libs.hilt.compiler)

    // Dependency required for API desugaring.
    coreLibraryDesugaring(libs.desugar.jdk.libs.nio)
}
