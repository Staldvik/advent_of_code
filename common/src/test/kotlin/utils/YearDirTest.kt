package utils

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class YearDirTest {
    @Test
    fun `finds year dir from build output path`() {
        val root = Files.createTempDirectory("aoc").toFile()
        val year = root.resolve("2026").apply { resolve("files").mkdirs() }
        val classes = year.resolve("kotlin/build/classes/kotlin/main").apply { mkdirs() }

        assertEquals(year, findYearDir(classes))
        assertNull(findYearDir(root))
        root.deleteRecursively()
    }
}
