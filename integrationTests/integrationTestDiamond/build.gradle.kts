plugins {
    id("buildsrc.convention.kotlin-jvm")
    id("buildsrc.convention.testing")
}

dependencies {
    testImplementation(kotlin("test"))
    kspTest(project(":projects:mediaktor-koin"))
    testImplementation(project(":projects:mediaktor-koin"))
    testImplementation(project(":projects:mediaktor-core"))
    testImplementation(libs.kotlinxCoroutines)
    testImplementation(libs.koin.core)
}