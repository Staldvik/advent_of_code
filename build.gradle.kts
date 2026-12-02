// ./gradlew fetch  [-Pday=3] [-Pyear=2026]  download input + any new examples (defaults: today)
// ./gradlew newDay [-Pday=3] [-Pyear=2026]  fetch + create <year>/kotlin/src/dayXX/DayXX.kt from the template
listOf("fetch", "newDay").forEach { command ->
    tasks.register<JavaExec>(command) {
        group = "aoc"
        classpath = project(":tools").extensions.getByType<SourceSetContainer>()["main"].runtimeClasspath
        mainClass.set("aoc.ToolsKt")
        workingDir = rootDir
        args(command, findProperty("year") ?: "", findProperty("day") ?: "")
    }
}
