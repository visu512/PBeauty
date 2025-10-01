plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
    id("kotlin-parcelize")
    id("com.google.firebase.crashlytics")


}

android {
    namespace = "com.pretty.pnbeauty"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.pretty.pnbeauty"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += setOf(
                "META-INF/NOTICE.md",
                "META-INF/LICENSE.md",
                "META-INF/NOTICE.txt",
                "META-INF/LICENSE.txt",
                "/META-INF/{AL2.0,LGPL2.1}"
            )
        }
    }
}

//dependencies {
//    // Core & Lifecycle
//    implementation("androidx.core:core-ktx:1.15.0")
//    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.6.2")
//
//    // Compose BOM
//    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
//    implementation("androidx.compose.ui:ui")
//    implementation("androidx.compose.ui:ui-graphics")
//    implementation("androidx.compose.ui:ui-tooling-preview")
//    implementation("androidx.compose.material3:material3")
//    implementation("androidx.compose.material:material-icons-extended")
//
//    // Firebase (Auth + Firestore)
//    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))
//    implementation("com.google.firebase:firebase-auth-ktx")
//    implementation("com.google.firebase:firebase-firestore-ktx")
//
//    // Navigation
//    implementation("androidx.navigation:navigation-compose:2.8.0")
//
//    // DataStore
//    implementation("androidx.datastore:datastore-preferences:1.0.0")
//
//    // Coil
//    implementation("io.coil-kt:coil-compose:2.4.0")
//
//    // Other deps
//    implementation("com.google.code.gson:gson:2.9.0")
//    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.1")
//    implementation("com.google.protobuf:protobuf-javalite:3.24.0")
//
//    // AndroidX & Material
//    implementation("androidx.appcompat:appcompat:1.6.1")
//    implementation("com.google.android.material:material:1.9.0")
//    implementation("androidx.activity:activity-compose:1.8.0")
//    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
//
//    // Credentials API (for Google Sign-in if needed)
//    implementation("androidx.credentials:credentials:1.2.0")
//    implementation("androidx.credentials:credentials-play-services-auth:1.2.0")
//    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.0")
//
//    // google play integrity
//    implementation("com.google.android.play:integrity:1.2.0")
//
//    implementation("com.google.android.gms:play-services-auth:20.7.0")
////    implementation(libs.play.services.location)
//
//    // trust index review
////    implementation ("io.trustindex:android-sdk:1.0.0")
//
//    implementation("com.sun.mail:android-mail:1.6.7")
//    implementation("com.sun.mail:android-activation:1.6.7")
//
//    // retrofit api
//    implementation("com.squareup.retrofit2:retrofit:2.9.0")
//    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
//    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
//    implementation(libs.play.services.location)
//
//    // crash anyalytics
//    implementation("com.google.firebase:firebase-crashlytics-ndk")
//    implementation("com.google.firebase:firebase-analytics")
//
//    // email
//    implementation ("com.sun.mail:android-mail:1.6.7")
//    implementation ("com.sun.mail:android-activation:1.6.7")
//
//    implementation ("androidx.preference:preference-ktx:1.2.1")
//
//    implementation ("com.google.firebase:firebase-auth:22.3.1")
//    implementation ("com.google.firebase:firebase-firestore:24.10.2")
//    implementation ("com.google.android.gms:play-services-auth:20.7.0")
//    implementation ("com.google.android.gms:play-services-location:21.0.1")
//
//    // For phone authentication without reCAPTCHA
//    implementation ("com.google.android.gms:play-services-safetynet:18.0.1")
//    implementation(libs.firebase.messaging)
//
//    // Testing
//    testImplementation("junit:junit:4.13.2")
//    androidTestImplementation("androidx.test.ext:junit:1.1.5")
//    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
//    androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.00"))
//    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
//    debugImplementation("androidx.compose.ui:ui-tooling")
//    debugImplementation("androidx.compose.ui:ui-test-manifest")
//}




dependencies {
    // Core & Lifecycle
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.6.2")

    // Compose BOM
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    // Firebase BOM (USE ONLY THIS FOR FIREBASE)
    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-firestore-ktx")
    implementation("com.google.firebase:firebase-crashlytics-ndk")
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-messaging")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.8.0")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Coil
    implementation("io.coil-kt:coil-compose:2.4.0")

    // Other deps
    implementation("com.google.code.gson:gson:2.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.1")
    implementation("com.google.protobuf:protobuf-javalite:3.24.0")

    // AndroidX & Material
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.activity:activity-compose:1.8.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Credentials API (for Google Sign-in if needed)
    implementation("androidx.credentials:credentials:1.2.0")
    implementation("androidx.credentials:credentials-play-services-auth:1.2.0")
    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.0")

    // google play integrity
    implementation("com.google.android.play:integrity:1.2.0")

    implementation("com.google.android.gms:play-services-auth:20.7.0")
    implementation("com.google.android.gms:play-services-location:21.0.1")

    // For phone authentication without reCAPTCHA
    implementation("com.google.android.gms:play-services-safetynet:18.0.1")

    // email
    implementation("com.sun.mail:android-mail:1.6.7")
    implementation("com.sun.mail:android-activation:1.6.7")

    implementation("androidx.preference:preference-ktx:1.2.1")

    // retrofit api
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")


    /// otp less sdk
    implementation("io.github.otpless-tech:otpless-android-sdk:2.3.3")



    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}







