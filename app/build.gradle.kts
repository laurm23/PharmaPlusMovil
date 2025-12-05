plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.pharmaplus"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.pharmaplus.mobile"
        minSdk = 21
        targetSdk = 33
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    // AndroidX
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // CardView para las cards mejoradas
    implementation("androidx.cardview:cardview:1.0.0")

    // Volley para peticiones HTTP
    implementation("com.android.volley:volley:1.2.1")

    // DEPENDENCIAS PARA TESTING
    // JUnit 4 para tests unitarios (REQUERIDO)
    testImplementation("junit:junit:4.13.2")

}