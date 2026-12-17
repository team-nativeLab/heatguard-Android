plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.nativelap.heartguard"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.nativelap.heartguard"
        minSdk = 34
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

tasks
    .matching { task ->
        task.name == "preReleaseBuild" ||
            task.name == "assembleRelease" ||
            task.name == "bundleRelease"
    }.configureEach {
        dependsOn(":data:validateReleaseServerConfiguration")
    }

dependencies {
    implementation(project(":feature:auth"))
    implementation(project(":feature:site"))
    implementation(project(":feature:profile"))
    implementation(project(":feature:account"))
    implementation(project(":feature:inquiry"))
    implementation(project(":feature:home"))
    implementation(project(":feature:checklist"))
    implementation(project(":feature:emergency"))
    implementation(project(":feature:notification"))
    implementation(project(":feature:record"))
    implementation(project(":feature:history"))

    implementation(project(":core"))
    implementation(project(":core:designsystem"))
    testImplementation(libs.junit)
    debugImplementation(platform(libs.androidx.compose.bom))
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.play.services.location)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
