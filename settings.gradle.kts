plugins {
	// Auto-provisions a JDK matching the Java toolchain (17) if one isn't installed locally.
	id("org.gradle.toolchains.foojay-resolver-convention") version "0.9.0"
}

rootProject.name = "marketplace-backend"
