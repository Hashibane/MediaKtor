package buildsrc.convention

plugins {
    id("org.jetbrains.kotlin.multiplatform")
}

group = rootProject.group
version = rootProject.version

kotlin {
    jvm {
        javaToolchains {
            version = 21
        }
    }
}