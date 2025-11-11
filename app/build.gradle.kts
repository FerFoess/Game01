plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "mx.edu.utng.arg.game01"
    compileSdk = 36 // Se mantiene el 36, que es más nuevo que 34

    defaultConfig {
        applicationId = "mx.edu.utng.arg.game01"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables { // <-- AÑADIDO
            useSupportLibrary = true
        }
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
        // <-- ACTUALIZADO (Tu primer archivo usaba Java 17, el segundo Java 11. Esto es CRÍTICO)
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17" // <-- ACTUALIZADO
    }
    buildFeatures {
        compose = true
    }
    composeOptions { // <-- AÑADIDO (Bloque entero)
        kotlinCompilerExtensionVersion = "1.5.3"
    }
    packaging { // <-- AÑADIDO (Bloque entero, muy útil para evitar conflictos)
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Dependencias que ya tenías (¡bien!)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // --- DEPENDENCIAS AÑADIDAS DEL PRIMER ARCHIVO ---
    // (Asumiendo que así se llaman en tu archivo libs.versions.toml)

    // Lifecycle y ViewModel (Faltaban)
    implementation(libs.androidx.lifecycle.viewmodel.compose) // <-- AÑADIDO
    implementation(libs.androidx.lifecycle.runtime.compose) // <-- AÑADIDO

    // Coroutines (Faltaban)
    implementation(libs.kotlinx.coroutines.android) // <-- AÑADIDO
    implementation(libs.kotlinx.coroutines.core)    // <-- AÑADIDO

    // --- RESTO DE DEPENDENCIAS (Testing) ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}