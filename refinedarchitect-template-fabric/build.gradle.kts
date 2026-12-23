plugins {
    id("com.refinedmods.refinedarchitect.fabric")
}

refinedarchitect {
    modId = "refinedarchitecttemplate"
    fabric()
    publishing {
        // maven = true
        // curseForge = "project id"
        // curseForgeRequiredDependencies = listOf("fabric-api")
        // modrinth = "project id"
        // modrinthRequiredDependencies = listOf("fabric-api")
    }
}

base {
    archivesName.set("refinedarchitect-template-fabric")
}

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":refinedarchitect-template-common"))
    commonJava(project(path = ":refinedarchitect-template-common", configuration = "commonJava"))
    commonResources(project(path = ":refinedarchitect-template-common", configuration = "commonResources"))
}
