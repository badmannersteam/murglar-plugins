rootProject.name = "murglar-plugins"

include("core")
include("core-plugin-gradle-plugin")
include("android-plugin-base")
include("android-plugin-gradle-plugin")

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }
}

dependencyResolutionManagement {
    versionCatalogs {
        repositories {
            mavenLocal()
            mavenCentral()
            gradlePluginPortal()
            google()
        }
        create("libs") {
            version("murglar-plugins", "10.0-SNAPSHOT")

            version("kotlin", "2.4.21")
            version("android-build-plugin", "9.5.3")

            version("min-sdk", "24")
            version("target-sdk", "37")
            version("build-tools", "37.0.0")

            library("kotlin-bom", "org.jetbrains.kotlin", "kotlin-bom").versionRef("kotlin")
            library("kotlin-stdlib", "org.jetbrains.kotlin", "kotlin-stdlib").withoutVersion()
            library("kotlinx-coroutines", "org.jetbrains.kotlinx", "kotlinx-coroutines-core").version("1.11.0")
            library("kotlinx-json", "org.jetbrains.kotlinx", "kotlinx-serialization-json").version("1.13.0")
            library("time-backport", "org.threeten", "threetenbp").version("1.7.5")
            library("commons-text", "org.apache.commons", "commons-text").version("1.15.0")
            library("fuzzywuzzy", "me.xdrop", "fuzzywuzzy").version("1.4.0")

            library("kotlin-gradle-plugin", "org.jetbrains.kotlin", "kotlin-gradle-plugin").versionRef("kotlin")
            library("kotlin-noarg", "org.jetbrains.kotlin", "kotlin-noarg").versionRef("kotlin")
            library("kotlin-allopen", "org.jetbrains.kotlin", "kotlin-allopen").versionRef("kotlin")
            library("kotlin-serialization", "org.jetbrains.kotlin", "kotlin-serialization").versionRef("kotlin")
            library("android-build-plugin", "com.android.tools.build", "gradle").versionRef("android-build-plugin")
            library("shadow", "com.gradleup.shadow", "shadow-gradle-plugin").version("9.6.1")

            plugin("kotlin", "org.jetbrains.kotlin.jvm").versionRef("kotlin")
            plugin("kotlin-noarg", "org.jetbrains.kotlin.plugin.noarg").versionRef("kotlin")
            plugin("kotlin-allopen", "org.jetbrains.kotlin.plugin.allopen").versionRef("kotlin")
            plugin("buildconfig", "com.github.gmazzo.buildconfig").version("6.1.2")
            plugin("android-library-plugin", "com.android.library").versionRef("android-build-plugin")
        }
    }
}
