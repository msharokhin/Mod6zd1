plugins {
    alias(libs.plugins.android.application)
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.module6task1"
    compileSdk = 36 // Рекомендую сменить на стабильную версию

    defaultConfig {
        applicationId = "com.example.module6task1"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildFeatures {
        compose = true // БЕЗ ЭТОГО COMPOSE НЕ РАБОТАЕТ
    }

    composeOptions {
        // Эта версия должна соответствовать версии Kotlin в проекте
        kotlinCompilerExtensionVersion = "1.5.1"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17 // Обнови до 17 для новых AGP
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // Core & Lifecycle
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.1")

    // Compose BOM (управляет версиями ui, material3 и т.д.)
    val composeBom = platform("androidx.compose:compose-bom:2023.08.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.7.2")

    // Navigation (оставь ОДНУ запись)[cite: 1]
    implementation("androidx.navigation:navigation-compose:2.7.2")

    // Network (Retrofit + OkHttp)[cite: 1]
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

    // Image Loading
    implementation("io.coil-kt:coil-compose:2.4.0")
    implementation("com.google.android.material:material:1.12.0")

    // И библиотека Compose Material 3
    implementation("androidx.compose.material3:material3")
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    debugImplementation("androidx.compose.ui:ui-tooling")
}