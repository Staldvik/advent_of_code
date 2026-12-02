package utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class OutputTest {
    private fun count(input: List<String>): Long = input.size.toLong()

    @Test
    fun `testSolution passes on match`() = testSolution(::count, listOf("a", "b"), 2)

    @Test
    fun `testSolution fails on mismatch`() {
        assertFailsWith<IllegalStateException> { testSolution(::count, listOf("a"), 2) }
    }

    @Test
    fun `testSolution skips when expected is null`() = testSolution(::count, listOf("a"), null)

    @Test
    fun `solve returns result`() = assertEquals(1L, solve("part1", ::count, listOf("a")))
}
