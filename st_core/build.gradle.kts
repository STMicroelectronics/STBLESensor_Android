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
    alias(libs.plugins.googleHilt)
    
    alias(libs.plugins.devtoolsKsp)
}


android {
    namespace = "com.st.core"
    //compileSdk = stCompileSdk
    compileSdk {
        version = release(stCompileSdk) {
           minorApiLevel = stCompileSdkMinor
        }
    }

    defaultConfig {
        minSdk = stMinSdk

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        buildConfig = true
    }

    ksp {
        arg("room.schemaLocation", "$projectDir/schemas")
        arg("room.generateKotlin", "true")
    }
}

hilt {
    enableAggregatingTask = true
}

dependencies {
    // Blue ST SDK
    implementation(libs.st.sdk)

    // Hilt
    implementation(libs.hilt.android)
    
    ksp(libs.hilt.compiler)

    // Room
    implementation(libs.bundles.room)
    ksp(libs.androidx.room.compiler)
    annotationProcessor(libs.androidx.room.compiler)

    // Coroutines
    api(libs.kotlinx.coroutines.core)

    // Compat
    api(libs.bundles.compat)

    // KTX
    api(libs.bundles.ktx)

    // Retrofit
    api(libs.bundles.network)

    // Test
    //testApi(libs.junit.core)

    // Dependency required for API desugaring.
    coreLibraryDesugaring(libs.desugar.jdk.libs.nio)
}
