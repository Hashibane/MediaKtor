plugins {
    id("buildsrc.convention.testing")
    id("buildsrc.convention.kotlin-kmp")
}

kotlin {
    sourceSets {
        commonTest.dependencies {
            implementation(project(":projects:mediaktor-koin"))
            implementation(project(":projects:mediaktor-core"))
            implementation(libs.kotlinxCoroutines)
            implementation(libs.koin.core)
        }
    }
}

dependencies {
    add("kspMingwX64Test", project(":projects:mediaktor-koin"))
    add("kspLinuxX64Test", project(":projects:mediaktor-koin"))
    add("kspMacosArm64Test", project(":projects:mediaktor-koin"))
}