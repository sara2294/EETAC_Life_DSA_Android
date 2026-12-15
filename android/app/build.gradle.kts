plugins {
    alias(libs.plugins.android.application)
}

val hasUnity = findProject(":unityLibrary") != null

android {
    namespace = "edu.upc.dsa.eetaclife"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "edu.upc.dsa.eetaclife"
        minSdk = if (hasUnity) 26 else 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

// Apply Unity-specific manifest rules only
// when the exported module exists.
    if (hasUnity) {
        sourceSets.named("debug") {
            manifest.srcFile("src/unity/AndroidManifest.xml")
        }

        sourceSets.named("release") {
            manifest.srcFile("src/unity/AndroidManifest.xml")
        }

        packaging {
            jniLibs {
                useLegacyPackaging = true
            }
        }

        androidResources {
            noCompress.addAll(
                listOf(
                    ".unity3d",
                    ".ress",
                    ".resource",
                    ".obb",
                    ".bundle",
                    ".unityexp"
                )
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Unity integration
    if (hasUnity) {
        implementation(project(":unityLibrary"))
    }

    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}