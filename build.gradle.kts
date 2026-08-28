plugins {
    `java-plugin`
}

rootProject.description = rootProject.property("description").toString()
rootProject.group = rootProject.property("group").toString()