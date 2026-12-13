package day04

import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: Long? = 16
    val part2Expected: Long? = null

    val COLORS = "roygbv".toList()

    fun match(pattern: String, check: String): Boolean {
        val repeatingPattern = pattern.repeat(check.length / pattern.length + 1)
        return check.indices.all { pos -> check[pos] == '?' || check[pos] == repeatingPattern[pos] }
    }

    fun stringAt(arr: CharArray, n: Int): String {
        val base = arr.size
        val sb = StringBuilder()
        var x = n
        while (x >= 0) {
            sb.append(arr[x % base])
            x = x / base - 1
        }
        return sb.reverse().toString()
    }

    fun solve(line: String): Int {
        val requiredLength = line.length
        val unique = line.toSet().filter { it != '?' }

        var sum = 0
        var testPattern = ""

        for (n in 0..1000000000) {
            val testPattern = stringAt(COLORS.toCharArray(), n)
            if (testPattern.startsWith("yryy")) {
                testPattern.println("Starts right?")
            }
            if (match(testPattern, line)) {
                return testPattern.length
            }
        }

        throw Error("Eh: " + line)
    }

    fun part1(input: List<String>): Long {
        input.println("Input")

        return input.sumOf { solve(it) }.toLong()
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
