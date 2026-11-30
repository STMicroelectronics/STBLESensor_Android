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
val stTargetSdk = rootProject.extra["stTargetSdk"] as Int

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.arturboschDetekt)
    alias(libs.plugins.googleHilt)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.devtoolsKsp)
    alias(libs.plugins.jaredsburrowsLicense)
}

android {
    namespace = "com.st.bluems"
    //compileSdk = stCompileSdk
    compileSdk {
        version = release(stCompileSdk) {
           minorApiLevel = stCompileSdkMinor
        }
    }

    defaultConfig {
        applicationId = "com.st.bluems"
        minSdk = stMinSdk
        targetSdk = stTargetSdk
        versionCode = 377
        versionName = "5.3.6"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }

        manifestPlaceholders["appAuthRedirectScheme"] = "stblesensor"

        buildConfigField(
            type = "String",
            name = "VESPUCCI_ENVIRONMENT",
            value = "\"PROD\"" // "\"PRE_PROD\" ""\"DEV\""
        )
    }

    configurations.all {
        exclude(group = "org.bouncycastle", module = "bcprov-jdk18on")
    }



    buildTypes {
//        debug {
//            isMinifyEnabled = true
//            isShrinkResources = true
//
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true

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
        compose = true
        viewBinding = true
    }

    packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }
}

hilt {
    enableAggregatingTask = true
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
    arg("room.generateKotlin", "true")
}

licenseReport {
    // Generate reports
    generateCsvReport = false
    generateHtmlReport = true
    generateJsonReport = false
    generateTextReport = false

    // Copy reports - These options are ignored for Java projects
    copyCsvReportToAssets = false
    copyHtmlReportToAssets = true
    copyJsonReportToAssets = false
    copyTextReportToAssets = false
    useVariantSpecificAssetDirs = false

    // Ignore licenses for certain artifact patterns
    //ignoredPatterns = []

    // Show versions in the report - default is false
    showVersions = true
}

detekt {
    config.setFrom("../detekt-config-compose.yml")
}

dependencies {
    // Blue ST module:
    // - Core
    implementation(project(":st_core"))
    // - UI
    implementation(project(":st_ui"))
    // - Preferences
    implementation(project(":st_preferences"))
    // - User Profiling
    implementation(project(":st_user_profiling"))
    // - Welcome
    implementation(project(":st_welcome"))
    // - Licenses
    implementation(project(":st_licenses"))
    // - Terms
    implementation(project(":st_terms"))
    // - Download Terms
    implementation(project(":st_download_terms"))
    // - Demos
    implementation(project(":st_demo_showcase"))
    // - Discover Catalog
    implementation(project(":st_catalog"))
    // - Login
    implementation(project(":st_login"))

    // - Remote Config (if present)
    if (findProject(":st_remote_config") != null) {
        implementation(project(":st_remote_config"))
    }

    // Private / Internal module (if present)
    if (findProject(":st_internal") != null) {
        implementation(project(":st_internal"))
    }

    // Blue ST SDK
    implementation(libs.st.sdk)

    // Room
    implementation(libs.bundles.room)
    ksp(libs.androidx.room.compiler)
    annotationProcessor(libs.androidx.room.compiler)

    // Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    //Glance widget
    implementation(libs.bundles.glance)

    // Dependency required for API desugaring.
    coreLibraryDesugaring(libs.desugar.jdk.libs.nio)


    debugImplementation(libs.androidx.compose.uitestmanifest)
}
