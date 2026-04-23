plugins {
    id("com.android.library")
    alias(libs.plugins.kotlinSerialization)
}

android {
    namespace = "com.example.core"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }
}

dependencies {

    // AndroidX
    implementation(libs.androidx.core.ktx)

    //Koin
    implementation(project.dependencies.platform(libs.koin.bom))
    implementation(libs.koin.core)

    // KotlinX
    implementation(libs.kotlinx.serialization.json)
}
