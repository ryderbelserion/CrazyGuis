plugins {
    `java-plugin`
}

rootProject.description = rootProject.property("description").toString()
rootProject.group = rootProject.property("group").toString()

// https://github.com/granny/Pl3xMap/blob/0547bbba3f0b7468db17983412e95bf59a1a0b7d/build.gradle.kts#L10
tasks {
    jar {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE

        subprojects {
            dependsOn(project.tasks.build)
        }

        archiveClassifier = ""

        val files = subprojects.filter { it.name != "common" && it.name != "api" }.mapNotNull {
            val file = it.tasks.jar.get().archiveFile

            if (file.isPresent) {
                zipTree(file.get().asFile)
            } else {
                null
            }
        }

        from(files) {
            exclude("META-INF/MANIFEST.MF")
        }

        doFirst {
            files.forEach { file ->
                file.matching { include("META-INF/MANIFEST.MF") }.files.forEach {
                    manifest.from(it)
                }
            }
        }
    }
}