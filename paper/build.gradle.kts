plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"
project.version = rootProject.property("paper_version").toString()

repositories {
    maven("https://repo.nexomc.com/releases/")
}

dependencies {
    compileOnly(libs.bundles.shared)

    api(project(":common"))

    api(libs.fusion.paper)
}

tasks {
    shadowJar {
        archiveBaseName.set("${rootProject.name}-Paper")

        destinationDirectory.set(file(rootProject.layout.projectDirectory.dir("jars")))

        from(rootProject.layout.projectDirectory.dir("configs").dir("minecraft")) {
            into("/")
        }

        listOf(
            "com.ryderbelserion.fusion",
            "com.zaxxer"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }
}