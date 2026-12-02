package utils

import java.io.File

/**
 * Reads `<year>/files/dayXX/<name>.txt` as a single string (trailing newlines removed).
 * Year and day are inferred from the calling solution's package (`dayXX`) and location.
 */
fun readInput(name: String): String = readPuzzleFile(callerClass(), name)

/** Reads `<year>/files/dayXX/<name>.txt` as lines. See [readInput]. */
fun parseInput(name: String): List<String> = readPuzzleFile(callerClass(), name).lines()

internal fun readPuzzleFile(caller: Class<*>, name: String): String {
    val file = puzzleDir(caller).resolve("$name.txt")
    check(file.exists()) { "Missing ${file.path}. Fetch it with: ./gradlew fetch -Pday=<day>" }
    return file.readText().trimEnd('\n', '\r')
}

internal fun puzzleDir(caller: Class<*>): File {
    val day = caller.packageName
    require(day.matches(Regex("day\\d{2}"))) { "Expected solution in package dayXX, was '$day'" }
    val yearDir = System.getProperty("aoc.yearDir")?.let(::File)
        ?: codeLocation(caller)?.let(::findYearDir)
        ?: findYearDir(File("").absoluteFile)
        ?: error("Could not locate <year>/files for $day. Set -Daoc.yearDir=<repo>/<year>")
    return yearDir.resolve("files/$day")
}

/** Nearest ancestor (or self) named as a year that contains a `files` folder. */
internal fun findYearDir(start: File): File? =
    generateSequence(start) { it.parentFile }
        .firstOrNull { it.name.matches(Regex("\\d{4}")) && it.resolve("files").isDirectory }

private fun codeLocation(caller: Class<*>): File? =
    runCatching { File(caller.protectionDomain.codeSource.location.toURI()) }.getOrNull()

/** First class on the stack outside this package, i.e. the solution calling into utils. */
private fun callerClass(): Class<*> =
    StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).walk { frames ->
        frames.map { it.declaringClass }
            .filter { it.packageName != "utils" }
            .findFirst()
            .orElseThrow()
    }
