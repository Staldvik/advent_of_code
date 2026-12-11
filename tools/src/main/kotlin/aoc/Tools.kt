package aoc

import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.time.LocalDate
import java.time.ZoneId

private const val BASE_URL = "https://adventofcode.com"
private const val USER_AGENT = "github.com/Staldvik/advent_of_code (input fetcher)"

/** Usage: <fetch|newDay> [year] [day]. Run from the repo root (the Gradle tasks do this). */
fun main(args: Array<String>) {
    val command = args.getOrNull(0) ?: error("Usage: <fetch|newDay> [year] [day]")
    val today = LocalDate.now(AOC_ZONE)
    val year = args.getOrNull(1)?.takeIf { it.isNotBlank() }?.toInt() ?: today.year
    val day = args.getOrNull(2)?.takeIf { it.isNotBlank() }?.toInt() ?: askDay(defaultDay(today))
    require(day in 1..daysIn(year)) { "$year has days 1..${daysIn(year)}, got $day" }

    val root = File("").absoluteFile
    fetch(root, year, day)
    if (command == "newDay") createDay(root, year, day)
}

/** Puzzles unlock at midnight US Eastern. */
val AOC_ZONE: ZoneId = ZoneId.of("America/New_York")

/** From 2025 the event has 12 days. */
fun daysIn(year: Int) = if (year >= 2025) 12 else 25

fun defaultDay(date: LocalDate): Int? =
    date.dayOfMonth.takeIf { date.monthValue == 12 && it <= daysIn(date.year) }

/** println, not print: Gradle's rich console can hide a line without a line break. */
private fun askDay(default: Int?): Int {
    while (true) {
        println(if (default != null) "Day [$default]:" else "Day:")
        val answer = readlnOrNull() ?: error("No day given - pass -Pday=<n>")
        parseDay(answer, default)?.let { return it }
        println("Not a day: '$answer'")
    }
}

/** Blank answer means the default; null when the answer is not a number (or blank without a default). */
fun parseDay(answer: String, default: Int?): Int? =
    answer.trim().ifEmpty { return default }.toIntOrNull()

private fun fetch(root: File, year: Int, day: Int) {
    val token = System.getenv("AOC_SESSION_TOKEN")
    require(!token.isNullOrBlank()) { "AOC_SESSION_TOKEN is not set" }
    val dir = root.resolve("$year/files/day%02d".format(day))

    // Download everything before touching disk, so a failure leaves nothing half-made
    val input = dir.resolve("input.txt").takeUnless { it.exists() }?.let { get("$BASE_URL/$year/day/$day/input", token) }
    val examples = extractExamples(get("$BASE_URL/$year/day/$day", token))

    dir.mkdirs()
    input?.let { dir.resolve("input.txt").writeText(it) ; println("Wrote input.txt") }
    // Never overwrite: earlier blocks keep their index, part 2 blocks get appended after solving part 1
    examples.forEachIndexed { i, example ->
        val file = dir.resolve("example${i + 1}.txt")
        if (!file.exists()) {
            file.writeText(example)
            println("Wrote ${file.name}")
        }
    }
    println("Files in ${dir.relativeTo(root)}: ${dir.list()?.sorted()}")
}

private fun createDay(root: File, year: Int, day: Int) {
    val name = "day%02d".format(day)
    val target = root.resolve("$year/kotlin/src/$name/Day%02d.kt".format(day))
    if (target.exists()) {
        println("${target.relativeTo(root)} already exists")
        return
    }
    val template = root.resolve("$year/kotlin/src/template/DayXX.kt")
    target.parentFile.mkdirs()
    target.writeText(dayFromTemplate(template.readText(), name))
    println("Created ${target.relativeTo(root)}")
}

fun dayFromTemplate(template: String, packageName: String) =
    template.replaceFirst("package template", "package $packageName")

private val client = HttpClient.newHttpClient()

private fun get(url: String, token: String): String {
    val request = HttpRequest.newBuilder(URI.create(url))
        .header("Cookie", "session=$token")
        .header("User-Agent", USER_AGENT)
        .timeout(Duration.ofSeconds(10))
        .build()
    val response = client.send(request, HttpResponse.BodyHandlers.ofString())
    check(response.statusCode() == 200) {
        "GET $url failed with ${response.statusCode()} (not released yet, or expired session token?)"
    }
    return response.body()
}

private val preCode = Regex("""(?s)<pre><code>(.*?)</code></pre>""")
private val tag = Regex("<[^>]+>")

/** All <pre><code> blocks on a puzzle page, as plain text. */
fun extractExamples(html: String): List<String> =
    preCode.findAll(html).map { match ->
        match.groupValues[1]
            .replace(tag, "")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&amp;", "&")
            .trimEnd('\n')
    }.toList()
