package buildsrc.convention

plugins {
    id("buildsrc.convention.kotlin-kmp-jvm")
}

kotlin {
    mingwX64()
    linuxX64()
    linuxArm64()

    iosX64()
    iosArm64()
    watchosArm32()
    watchosArm64()
    watchosDeviceArm64()
    watchosSimulatorArm64()
    watchosX64()
    tvosArm64()
    tvosSimulatorArm64()

    js(IR) {
        nodejs()
        browser()
        binaries.executable()
    }

    wasmJs {
        nodejs()
        binaries.executable()
    }
}