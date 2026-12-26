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
    implementation(libs.android.build.plugin)
}
