package day05

import utils.parseInput
import utils.permutationsWithRepetition
import utils.println
import utils.solve
import utils.testSolution
import java.util.Stack

sealed interface Button {
    data class Append(val value: Int) : Button
    data class Multiply(val value: Int) : Button
    data class Divide(val value: Int) : Button
    data class Replace(val from: Int, val to: Int) : Button
    data object Oct : Button
    data object Backspace : Button

    companion object {
        fun fromString(button: String): Button {
            return when {
                button == "[bksp]" -> Backspace
                button == "[oct]" -> Oct
                button.startsWith("[*") -> {
                    val value = button.removePrefix("[*").removeSuffix("]").toInt()
                    Multiply(value)
                }

                button.startsWith("[/") -> {
                    val value = button.removePrefix("[/").removeSuffix("]").toInt()
                    Divide(value)
                }

                button.contains("->") -> {
                    val from = button.split("->")[0].removePrefix("[").toInt()
                    val to = button.split("->")[1].removeSuffix("]").toInt()
                    Replace(from, to)
                }

                button.startsWith("[") && button.endsWith("]") -> Append(button.removeSurrounding("[", "]").toInt())
                else -> throw IllegalArgumentException("Unknown button: $button")
            }


        }


    }

    fun applyTo(state: Int): Int {
        return when (this) {
            is Append -> when (state) {
                0 -> value.toString()
                else -> state.toString() + value.toString()
            }.toInt()

            is Multiply -> when (state) {
                0 -> "0"
                else -> (state * value).toString()
            }.toInt()

            is Divide -> when (state) {
                0 -> "0"
                else -> (state / value).toString()
            }.toInt()

            is Replace -> state.toString().replace(from.toString(), to.toString()).toInt()

            is Oct -> state.toString(8).toInt()

            is Backspace -> if (state.toString().length == 1) 0
            else state.toString().substring(0, state.toString().length - 1).toInt()
        }
    }
}

class Machine(val buttons: List<Button>, val maxDigits: Int? = null) {
    fun nextStates(currentState: Int): List<Int> = buttons.map { apply(currentState, it) }

    private fun apply(currentState: Int, button: Button): Int {
        val next = button.applyTo(currentState)
        return if (maxDigits != null && next.toString().length > maxDigits) {
            currentState
        } else {
            next
        }
    }

    companion object {
        fun fromString(line: String, maxDigits: Int? = null): Machine =
            Machine(line.split(" ").map(Button::fromString), maxDigits)
    }
}

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: Long? = 4268
    val part2Expected: Long? = 35332647

    fun part1(input: List<String>): Long {
        val machine = Machine.fromString(input[0])
        val combinations = permutationsWithRepetition(machine.buttons, 3)
        val uniqueOutputs = mutableSetOf(0)

        combinations.forEach { combination ->
            var state = 0
            for (button in combination) {
                state = button.applyTo(state)
            }
            uniqueOutputs.add(state)
        }

        return uniqueOutputs.sumOf { it.toLong() }
    }

    fun part2(input: List<String>): Long {
        val machine = Machine.fromString(input[0], 4)
        val visited = mutableSetOf<Int>()
        val stack = Stack<Int>()
        stack.add(0)

        while (stack.isNotEmpty()) {
            val next = stack.pop()
            if (visited.contains(next)) continue
            val reachable = machine.nextStates(next)
            stack.addAll(reachable)
            visited.add(next)
        }

        return visited.sumOf { it.toLong() }
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, example, part1Expected, "part1 example")
    solve("part1", ::part1, input)

    // The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, example, part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
