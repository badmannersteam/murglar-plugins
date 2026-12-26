plugins {
    `java-library`
    `maven-publish`
    alias(libs.plugins.kotlin)
    alias(libs.plugins.kotlin.noarg)
    alias(libs.plugins.kotlin.allopen)
}

dependencies {
    api(platform(libs.kotlin.bom))

    api(libs.kotlin.stdlib)
    api(libs.kotlinx.coroutines)
    api(libs.kotlinx.json)
    api(libs.time.backport)
    api(libs.commons.text)
    api(libs.fuzzywuzzy)
}

kotlin {
    jvmToolchain(17)
}

java {
    withSourcesJar()
    withJavadocJar()
}

noArg {
    annotation("com.badmanners.murglar.lib.core.utils.contract.Model")
}

allOpen {
    annotation("com.badmanners.murglar.lib.core.utils.contract.Model")
}

publishing {
    publications {
        register<MavenPublication>("release") {
            from(components["java"])
        }
    }
}