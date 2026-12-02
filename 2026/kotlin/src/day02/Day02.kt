package day02

import utils.parseInput
import utils.println

val PATTERN = "roygbv"

fun patternFrom(pos: Int): String {
    val parts = PATTERN.substring(pos % PATTERN.length) + PATTERN.substring(0, pos % PATTERN.length)
    return parts
}

fun distanceTo(goal: Char, fromPos: Int): Int {
    patternFrom(fromPos).let {
        val indexOfGoal = it.indexOf(goal)
        return if (indexOfGoal == 0) { it.length } else { indexOfGoal }
    }
}

fun main() {
    val part1Expected = 16
    val part2Expected = 33

    fun part1(input: List<String>): Int {
        val program = input[0];

        var pos = 0
        program.forEach { goal ->
           pos += distanceTo(goal, pos)
        }

        pos.println("Pos")
        return pos;
    }

    fun part2(input: List<String>): Int {
        val program = input[0];
        val options = program.toMutableList()

        var last = PATTERN[0]
        var resultingProgram = ""
        for (i in 0 until program.length) {
            val res = options.maxBy { option ->  distanceTo(option, PATTERN.indexOf(last)) }
            options.remove(res)
            last = res;
            resultingProgram += res
        }
        resultingProgram.println("Test")

        var pos = 0
        resultingProgram.forEach { goal ->
           pos += distanceTo(goal, pos)
        }

        pos.println("Pos")
        return pos;
    }

    fun testSolution(solver: (List<String>) -> Int, input: List<String>, expected: Int) {
        val result = solver(input)
        check(result == expected) { "Expected $expected but got $result" }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = parseInput("example1")
    testSolution(::part1, testInput, part1Expected)
    testSolution(::part2, parseInput("example2"), part2Expected)

    // Read the input from the `src/Day01.txt` file.
    val input = parseInput("input")
    testSolution(::part1, input, 3743)
    testSolution(::part2, input, 6241) // 6240 too low
}
