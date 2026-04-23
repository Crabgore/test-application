plugins {
    id("com.android.library")
}

android {
    namespace = "com.example.utils"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }
}

dependencies {

    // AndroidX
    implementation(libs.androidx.core.ktx)
}
