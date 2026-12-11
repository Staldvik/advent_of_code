package aoc

import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ToolsTest {
    @Test
    fun `extracts examples, strips tags and unescapes`() {
        val html = """
            <p>Example:</p><pre><code>1 &lt; 2
            <em>x</em> &amp;&amp; y
            </code></pre><p>More</p><pre><code>  .#.
            </code></pre>
        """.trimIndent()
        assertEquals(listOf("1 < 2\nx && y", "  .#."), extractExamples(html))
    }

    @Test
    fun `default day only in December within event length`() {
        assertEquals(3, defaultDay(LocalDate.of(2026, 12, 3)))
        assertNull(defaultDay(LocalDate.of(2026, 12, 13)))
        assertEquals(20, defaultDay(LocalDate.of(2024, 12, 20)))
        assertNull(defaultDay(LocalDate.of(2026, 11, 30)))
    }

    @Test
    fun `parses day answer, blank means default`() {
        assertEquals(7, parseDay(" 7 ", 11))
        assertEquals(11, parseDay("", 11))
        assertEquals(11, parseDay("  ", 11))
        assertNull(parseDay("", null))
        assertNull(parseDay("seven", 11))
    }

    @Test
    fun `template gets day package`() {
        assertEquals("package day05\n\nfun main() {}", dayFromTemplate("package template\n\nfun main() {}", "day05"))
    }
}
