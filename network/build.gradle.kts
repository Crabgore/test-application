import org.gradle.kotlin.dsl.implementation

plugins {
    id("com.android.library")
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.ktorfit)
}

android {
    namespace = "com.example.network"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }
}

dependencies {
    implementation(projects.core)

    //Koin
    implementation(project.dependencies.platform(libs.koin.bom))
    implementation(libs.koin.core)

    // Ktor
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.json)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.serialization)
    implementation(libs.ktor.serialization.json)
    implementation(libs.ktor.client.logging)

    // Ktorfit
    implementation(libs.ktorfit.lib)

}
