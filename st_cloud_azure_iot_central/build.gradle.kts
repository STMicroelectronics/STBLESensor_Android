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
    
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.devtoolsKsp)
}


android {
    namespace = "com.st.cloud_azure_iot_central"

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
    // ST Preferences
    implementation(project(":st_preferences"))

    // Blue ST SDK
    implementation(libs.st.sdk)

    // Hilt
    implementation(libs.hilt.android)
    
    ksp(libs.hilt.compiler)

    // Opening the camera for scanning the QRCode
    implementation(libs.bundles.camera)

    // Azure IoT Central
    implementation(libs.bundles.iotCentral)

    // Dependency required for API desugaring.
    coreLibraryDesugaring(libs.desugar.jdk.libs.nio)

    implementation(libs.guava)
}
