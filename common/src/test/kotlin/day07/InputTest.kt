package day07

import utils.parseInput
import utils.readInput
import java.nio.file.Files
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

// Lives in package day07 so the caller-based day lookup resolves to files/day07
class InputTest {
    private val yearDir = Files.createTempDirectory("aoc").toFile().resolve("2030").apply {
        resolve("files/day07").mkdirs()
        resolve("files/day07/example1.txt").writeText("  a\nb\n\n")
    }

    init {
        System.setProperty("aoc.yearDir", yearDir.path)
    }

    @AfterTest
    fun cleanup() {
        System.clearProperty("aoc.yearDir")
        yearDir.parentFile.deleteRecursively()
    }

    @Test
    fun `parseInput keeps leading whitespace and drops trailing newlines`() {
        assertEquals(listOf("  a", "b"), parseInput("example1"))
    }

    @Test
    fun `resolves day from caller inside a lambda`() {
        val lines = listOf(1).map { parseInput("example1") }.single()
        assertEquals("b", lines.last())
    }

    @Test
    fun `readInput returns whole text`() {
        assertEquals("  a\nb", readInput("example1"))
    }

    @Test
    fun `missing file gives helpful error`() {
        val e = assertFailsWith<IllegalStateException> { parseInput("example2") }
        assert("gradlew fetch" in e.message!!)
    }
}
