plugins {
    java
}

group = "me.subzerofrezer"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    // Current Paper API example from Paper docs. Change this if your server uses another MC/Paper version.
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")
}

java {
    // Paper 26.x docs currently target modern Java. If your server is older, lower this together with paper-api.
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release.set(25)
    }

    processResources {
        filteringCharset = "UTF-8"
        filesMatching("plugin.yml") {
            expand(
                "version" to project.version,
                "description" to "Reusable Paper plugin blueprint for Minecraft plugins"
            )
        }
    }

    jar {
        archiveBaseName.set("MinecraftPluginBlueprint")
    }
}
