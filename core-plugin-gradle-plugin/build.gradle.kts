plugins {
    `kotlin-dsl`
    `maven-publish`
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(platform(libs.kotlin.bom))

    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.kotlin.noarg)
    implementation(libs.kotlin.allopen)
    implementation(libs.kotlin.serialization)
    implementation(libs.shadow)
}

