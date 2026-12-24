import net.fabricmc.loom.LoomGradleExtension
import net.fabricmc.loom.api.LoomGradleExtensionAPI

plugins {
	id("net.fabricmc.fabric-loom")
	id("maven-publish")
	id("org.jetbrains.kotlin.jvm")
	id("net.fabricmc.fabric-loom-remap") version "1.17.19"
}

version = "${property("mod_version")}+${sc.current.version}"
base.archivesName = property("archives_base_name") as String

repositories {
	maven("https://repo.polyfrost.org/releases")

	maven("https://maven.terraformersmc.com/") {
		name = "Terraformers"
	}

	maven("https://maven.meteordev.org/releases") {
		name = "meteor-maven"
	}

	maven("https://pkgs.dev.azure.com/djtheredstoner/DevAuth/_packaging/public/maven/v1")


	mavenCentral()
}

loom {
	splitEnvironmentSourceSets()


	mods {
		create("ping-offset-miner") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.named("client").get())
		}
	}
}

fabricApi {
	configureDataGeneration {
		client.set(true)
	}
}

configurations {
	named("clientImplementation") {
		extendsFrom(configurations.getByName("implementation"))
	}
}

val devauthVersion = "1.2.2"

val fabricApiVersion = when {
	sc.current.version.startsWith("26.1") -> property("fabric_api_26_1_2_version").toString()
	sc.current.version.startsWith("26.2") -> property("fabric_api_26_2_version").toString()
	sc.current.version.startsWith("26.3") -> property("fabric_api_26_3_version").toString()
	else -> throw GradleException("No Fabric API version configured for Minecraft ${sc.current.version}")
}

val oneConfigMinecraftVersion = when {
	sc.current.version.startsWith("26.1") -> "26.1"
	sc.current.version.startsWith("26.2") -> "26.2"
	sc.current.version.startsWith("26.3") -> "26.3"
	else -> throw GradleException("No OneConfig artifact configured for Minecraft ${sc.current.version}")
}

dependencies {
	runtimeOnly("me.djtheredstoner:DevAuth-fabric:1.2.2")
	minecraft("com.mojang:minecraft:${sc.current.version}")

	// fabric api
	implementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")

	// fabric loader
	implementation("net.fabricmc:fabric-loader:${property("loader_version")}")

	// OneConfig
	modImplementation("org.polyfrost.oneconfig:$oneConfigMinecraftVersion-fabric:${property("oneconfig_version")}")
	modImplementation("org.polyfrost.oneconfig:compose-bundle:${property("compose_bundle_version")}")
	modImplementation("net.fabricmc:fabric-language-kotlin:${property("fabric_language_kotlin_version")}")


	// orbit
	implementation("meteordevelopment:orbit:${property("orbit_version")}")
	annotationProcessor("meteordevelopment:orbit:${property("orbit_version")}")
	include("meteordevelopment:orbit:${property("orbit_version")}")

	implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
}

tasks.processResources {
	val props = mapOf(
		"version" to project.version,
		"minecraft" to (project.findProperty("mod.mc_compat") ?: sc.current.version),
		"fabricApiVersion" to fabricApiVersion
	)

	inputs.properties(props)

	filesMatching("fabric.mod.json") {
		expand(props)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release.set(25)
}

java {
	withSourcesJar()
}

tasks.jar {
	inputs.property("archivesName", base.archivesName)

	from("LICENSE") {
		rename { "${it}_${inputs.properties["archivesName"]}" }
	}
}

publishing {
	publications {
		create<MavenPublication>("mavenJava") {
			artifactId = property("archives_base_name").toString()
			from(components["java"])
		}
	}
}

kotlin {
	jvmToolchain(25)
}