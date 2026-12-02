package day01

import utils.parseInput
import utils.testSolution

fun main() {
    val part1Expected = 186276
    val part2Expected = 193050

    fun part1(input: List<String>): Int {
        val grouped = input.groupBy { it }
        return grouped.entries.sortedBy { (_, value) -> value.size }.reversed().take(3)
            .fold(1) { acc, entry -> acc * entry.key.toInt() }
    }

    fun part2(input: List<String>): Int {
        val grouped = input.groupBy { it }
        return grouped.entries.sortedBy { (_, value) -> value.size }.take(3)
            .fold(1) { acc, entry -> acc * entry.key.toInt() }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = parseInput("example1")
    testSolution(::part1, testInput, part1Expected)
    testSolution(::part2, testInput, part2Expected)

    // Read the input from the `src/Day01.txt` file.
    val input = parseInput("input")
    testSolution(::part1, input, 76923790)
    testSolution(::part2, input, 117046800)
}
