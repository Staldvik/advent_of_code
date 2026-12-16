package day05

import utils.parseInput
import utils.permutationsWithRepetition
import utils.println
import utils.solve
import utils.testSolution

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

     fun applyTo(state: Int) {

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
    val part2Expected: Long? = null

    fun part1(input: List<String>): Long {
        val buttons = input[0].split(" ").map(Button::fromString)

        val combinations = permutationsWithRepetition(buttons, 3)
        val uniqueOutputs = mutableSetOf("0")

        combinations.println("These combinations were found")

        combinations.forEach { combination ->
            var display = "0"
            for (button in combination) {
                when (button) {
                    is Button.Append -> display = when (display) {
                        "0" -> button.value
                        else -> display + button.value
                    }.toString()

                    is Button.Multiply -> display = when (display) {
                        "0" -> "0"
                        else -> display.toInt() * button.value
                    }.toString()

                    is Button.Divide -> display = when (display) {
                        "0" -> "0"
                        else -> display.toInt() / button.value
                    }.toString()

                    is Button.Replace -> display = display.replace(button.from.toString(), button.to.toString())
                    is Button.Oct -> display = display.toInt().toString(8)
                    is Button.Backspace -> display =
                        if (display.length == 1) "0"
                        else display.substring(0, display.length - 1)
                }
            }
            uniqueOutputs.add(display)
        }

        buttons.println("Buttons found")

        return uniqueOutputs.sumOf { it.toLong() }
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
