import net.fabricmc.loom.LoomGradleExtension
import net.fabricmc.loom.api.LoomGradleExtensionAPI

plugins {
	id("net.fabricmc.fabric-loom")
	id("maven-publish")
	id("org.jetbrains.kotlin.jvm")
	id("net.fabricmc.fabric-loom-remap") version "1.14-SNAPSHOT"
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

val fabricApiVersion = when (sc.current.version) {
	"26.1.2" -> "0.155.5+26.1.2"
	"26.2" -> "0.161.2+26.2"
	else -> property("fabric_api_version").toString()
}
val oneConfigVersion = property("oneconfig_version").toString()
val oneConfigMinecraftVersion = if (sc.current.version == "26.1.2") "26.1" else sc.current.version

loom {
	splitEnvironmentSourceSets()


	mods {
		create("ping-offset-miner") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.named("client").get())
		}
	}
}

sourceSets.named("client") {
	java {
		exclude("pom/rewrite/screen/click/**")
		exclude("pom/rewrite/screen/hud/HudEditScreen.java")
		exclude("pom/rewrite/screen/hud/HudElement.java")

		if (sc.current.version == "26.3") {
			exclude("pom/rewrite/utility/render/CustomPipelines.java")
			exclude("pom/rewrite/utility/render/RenderClass.java")
			exclude("pom/rewrite/utility/render/RenderUtil.java")
			exclude("pom/rewrite/utility/stats/ParticlePacketAccessors.java")
			srcDir("src/26.3/client")
		}
	}

	resources {
		if (sc.current.version == "26.3") {
			srcDir("src/26.3/client/resources")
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


dependencies {
	runtimeOnly("me.djtheredstoner:DevAuth-fabric:1.2.2")
	minecraft("com.mojang:minecraft:${sc.current.version}")

	// fabric api
	implementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")

	// fabric loader
	implementation("net.fabricmc:fabric-loader:${property("loader_version")}")

	// OneConfig API (the mod itself remains a user-installed dependency)
	for (module in arrayOf("config", "config-impl", "events", "hud")) {
		compileOnly("org.polyfrost.oneconfig:$module:$oneConfigVersion") {
			isTransitive = false
		}
	}
	compileOnly("org.polyfrost:polycompose-core:${property("polycompose_version")}") {
		isTransitive = false
	}
	compileOnly("org.polyfrost.oneconfig:$oneConfigMinecraftVersion-fabric:$oneConfigVersion") {
		isTransitive = false
	}

	// orbit
	implementation("meteordevelopment:orbit:${property("orbit_version")}")
	annotationProcessor("meteordevelopment:orbit:${property("orbit_version")}")
	include("meteordevelopment:orbit:${property("orbit_version")}")

	implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
}

tasks.processResources {
	val props = mapOf(
		"version" to project.version,
		"oneconfig" to oneConfigVersion,
		"minecraft" to (project.findProperty("mod.mc_compat") ?: sc.current.version),
		"mixin_config" to if (sc.current.version == "26.3") "ping-offset-miner-26.3.mixins.json" else "ping-offset-miner.mixins.json"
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