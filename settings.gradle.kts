pluginManagement {
	repositories {
		mavenLocal()
		mavenCentral()
		gradlePluginPortal()
		maven("https://maven.fabricmc.net/") { name = "Fabric" }
		maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
		maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
		maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
		maven("https://maven.parchmentmc.org") { name = "ParchmentMC" }
	}
	includeBuild("build-logic")
}

plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
	// Keep in sync with the `stonecutter` version in gradle/libs.versions.toml!
	id("dev.kikugie.stonecutter") version "0.10"
	id("dev.kikugie.loom-back-compat") version "0.4.3"
}

stonecutter {
	create(rootProject) {
		fun match(version: String, vararg loaders: String) =
			loaders.forEach { version("$version-$it", version).buildscript = "build.$it.gradle.kts" }

//		match("1.12.2", "forge")
		match("1.20.1", "forge")
		match("1.20.6", "neoforge")
//		match("1.21", "neoforge")
		match("1.21.1", "neoforge")
		match("1.21.2", "neoforge")
		match("1.21.3", "neoforge")
		match("1.21.4", "neoforge")
		match("1.21.5", "neoforge")
		match("1.21.8", "neoforge")
		match("1.21.10", "neoforge")
		match("1.21.11", "neoforge")
		match("26.1.2", "neoforge")
		match("26.2", "neoforge")
		match("26.3", "neoforge")

		vcsVersion = "26.3-neoforge"
	}
}
