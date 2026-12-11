package day04

import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: Long? = 1
    val part2Expected: Long? = null

    val COLORS = "roygbv"

    fun part1(input: List<String>): Long {
        input.println("In")

        return 0
    }

    fun part2(input: List<String>): Long {
        return 0
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, example, part1Expected, "part1 example")
    solve("part1", ::part1, input)

    // The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, example, part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
