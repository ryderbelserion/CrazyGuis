plugins {
    `java-plugin`
}

project.group = "${rootProject.group}.common"

repositories {
    maven("https://libraries.minecraft.net/")
}

dependencies {
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.fusion.kyori)
    compileOnly(libs.brigadier)
}