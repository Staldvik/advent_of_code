rootProject.name = "advent-of-code"

include("common", "tools")

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

// Every <year>/kotlin folder becomes the module :y<year>
rootDir.listFiles { f -> f.isDirectory && f.name.matches(Regex("\\d{4}")) }
    ?.filter { it.resolve("kotlin/build.gradle.kts").exists() }
    ?.sortedBy { it.name }
    ?.forEach { yearDir ->
        include("y${yearDir.name}")
        project(":y${yearDir.name}").projectDir = yearDir.resolve("kotlin")
    }
