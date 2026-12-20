package day07

import utils.Pos
import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution

sealed interface Rule {
    data class At(val pos: Pos) : Rule
    data class Between(val first: String, val second: String) : Rule
    data class Offset(val from: String, val delta: Pos) : Rule
}

private fun String.toPos(): Pos {
    val (y, x) = split(",")
    return Pos(y.toInt(), x.toInt())
}

private fun parseRules(input: List<String>): Map<String, Rule> =
    input.filter(String::isNotBlank).associate { line ->
        val parts = line.split(" ")
        val node = parts[0]
        val rule = when {
            parts.getOrNull(2) == "at" -> Rule.At(parts.last().toPos())
            parts.getOrNull(2) == "between" -> Rule.Between(parts[3], parts[5])
            parts.getOrNull(1) == "is" -> Rule.Offset(parts.last(), parts[2].toPos())
            else -> error("Line not recognized: $line")
        }
        node to rule
    }

private fun evaluate(node: String, rules: Map<String, Rule>, cache: MutableMap<String, Pos> = mutableMapOf()): Pos =
    cache.getOrPut(node) {
        when (val rule = rules[node] ?: error("Unknown node: $node")) {
            is Rule.At -> rule.pos
            is Rule.Between -> {
                val first = evaluate(rule.first, rules, cache)
                val second = evaluate(rule.second, rules, cache)
                Pos((first.y + second.y) / 2, (first.x + second.x) / 2)
            }
            is Rule.Offset -> {
                val from = evaluate(rule.from, rules, cache)
                Pos(from.y + rule.delta.y, from.x + rule.delta.x)
            }
        }
    }

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: String? = "10185,13797"
    val part2Expected: String? = null

    fun part1(input: List<String>): String {
        val rules = parseRules(input);
        val goal = evaluate("SHOVEL", rules)
        return "${goal.y},${goal.x}"
    }

    fun part2(input: List<String>): String {
        val rules = parseRules(input);
        val goal = evaluate("X", rules)
        return "${goal.y},${goal.x}"
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, example, part1Expected, "part1 example")
    solve("part1", ::part1, input)

// The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, example, part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
