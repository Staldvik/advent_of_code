package day10

import utils.parseInput
import utils.println

data class Machine(val lights: List<String>, val buttons: List<List<Int>>) {}

fun main() {
    val part1Expected = 50
    val part2Expected = 8

    fun part1(input: List<String>): Int {
        val machines = input.map { line ->
            val lights = line.split(" ").first().drop(1).dropLast(1).toCharArray().toList().map { it.toString() }
            val buttons = line.split(" ").drop(1).takeWhile { it.startsWith("(") }.map { it.slice(1..<it.length-1).split(",").map { it.toInt() } }
            Machine(lights, buttons)
        }

        machines.println("Machines")
        return 2
    }

    fun part2(input: List<String>): Int {
        return 2;
    }

    fun testSolution(solver: (List<String>) -> Int, input: List<String>, expected: Int) {
        val result = solver(input)
        check(result == expected) { "Expected $expected but got $result" }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = parseInput("example1")
    testSolution(::part1, testInput, part1Expected)
    //testSolution(::part2, testInput, part2Expected)

    // Read the input from the `src/Day01.txt` file.
    val input = parseInput("input")
    testSolution(::part1, input, 1)
    testSolution(::part2, input, 1)
}
