plugins {
    id("net.fabricmc.fabric-loom")
    kotlin("jvm")
}

val minecraft_version: String by project
val loader_version: String by project
val fabric_api_version: String by project
val fabric_kotlin_version: String by project
val sodium_version: String by project

repositories {
    maven("https://api.modrinth.com/maven")
}

kotlin {
    jvmToolchain(25)
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraft_version")
    implementation("net.fabricmc:fabric-loader:$loader_version")
    implementation("net.fabricmc.fabric-api:fabric-api:$fabric_api_version")
    implementation("net.fabricmc:fabric-language-kotlin:$fabric_kotlin_version")
    compileOnly("maven.modrinth:sodium:$sodium_version")
}
