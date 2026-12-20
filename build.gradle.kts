plugins {
    id("java-library")
    id("idea")
    id("eclipse")
    id("maven-publish")
    id("net.minecraftforge.gradle") version "[7.0.29,8.0)"
}

val minecraft_version: String by project
val forge_version: String by project
val mod_id: String by project
val mod_version: String by project
val maven_group: String by project
val archives_base_name: String by project

version = "$mod_version-$minecraft_version"
group = maven_group

base {
    archivesName = archives_base_name
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
    withSourcesJar()
}

minecraft {
    useDefaultAccessTransformer()

    runs {
        configureEach {
            workingDir.convention(layout.projectDirectory.dir("run"))
            systemProperty("eventbus.api.strictRuntimeChecks", "true")
            systemProperty("forge.logging.console.level", "info")
            args("--mixin.config=$mod_id.mixins.json")
        }

        register("client") {
            systemProperty("forge.enabledGameTestNamespaces", mod_id)
        }

        register("server") {
            args("--nogui")
        }
    }
}

repositories {
    minecraft.mavenizer(this)
    maven(fg.forgeMaven)
    maven(fg.minecraftLibsMaven)
    maven("https://repo.spongepowered.org/repository/maven-public/")
    mavenCentral()
}

dependencies {
    implementation(minecraft.dependency("net.minecraftforge:forge:$minecraft_version-$forge_version"))

    annotationProcessor("net.minecraftforge:eventbus-validator:7.0.6")

    implementation("io.github.llamalad7:mixinextras-common:${project.properties["mixin_extras_version"]}")

    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
}

tasks.processResources {
    val replaceProperties = mapOf(
        "version" to project.version.toString(),
        "mod_id" to mod_id
    )
    inputs.properties(replaceProperties)

    filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) {
        expand(replaceProperties)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.named<Jar>("jar") {
    from("LICENSE")
    manifest {
        attributes["MixinConfigs"] = "$mod_id.mixins.json"
    }
}
