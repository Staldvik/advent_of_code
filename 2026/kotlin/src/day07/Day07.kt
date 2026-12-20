package day07

import utils.Pos
import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution
import kotlin.collections.getOrPut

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

sealed interface FlatRule {
    data class At(val pos: Pos, val node: String) : FlatRule
    data class Between(val first: String, val second: String, val third: String) : FlatRule
    data class Offset(val to: String, val from: String, val delta: Pos) : FlatRule
}

fun FlatRule.members(): List<String> = when (this) {
    is FlatRule.At -> listOf(node)
    is FlatRule.Between -> listOf(first, second, third)
    is FlatRule.Offset -> listOf(to, from)
}

fun FlatRule.contains(target: String): Boolean = this.members().contains(target)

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
        val rules = input.map { line ->
            val parts = line.split(" ")
            when {
                parts.getOrNull(2) == "at" -> FlatRule.At(parts.last().toPos(), parts[0])
                parts.getOrNull(2) == "between" -> FlatRule.Between(parts[0], parts[3], parts[5])
                parts.getOrNull(1) == "is" -> FlatRule.Offset(parts[0], parts.last(), parts[2].toPos())
                else -> error("Line not recognized: $line")
            }
        }
        rules.find { it.contains("X") }.println("RULES")

        val cache = mutableMapOf<String, Pos>()
        cache.put("X", Pos(0,0))

        var solvable = rules.filter { rule -> rule.members().count { !cache.contains(it) } == 1 }

        while (solvable.isNotEmpty()) {
            for (rule in solvable) {
                if (rule.contains("X")) {
                    println("X WAS SEEN")
                }

                when (rule) {
                    is FlatRule.At -> cache[rule.node] = rule.pos
                    is FlatRule.Between -> {
                        val firstPos = cache[rule.first]
                        val secondPos = cache[rule.second]
                        val thirdPos = cache[rule.third]

                        when {
                            firstPos == null -> cache[rule.first] =
                                Pos((secondPos!!.y + thirdPos!!.y) / 2, (secondPos.x + thirdPos.x) / 2)

                            secondPos == null -> cache[rule.second] =
                                Pos(2 * firstPos.y - thirdPos!!.y, 2 * firstPos.x - thirdPos.x)

                            thirdPos == null -> cache[rule.third] =
                                Pos(2 * firstPos.y - secondPos.y, 2 * firstPos.x - secondPos.x)

                            else -> {
                                cache[rule.first] = firstPos
                                cache[rule.second] = secondPos
                                cache[rule.third] = thirdPos
                            }
                        }
                    }

                    is FlatRule.Offset -> {
                        val fromPos = cache[rule.from]
                        val toPos = cache[rule.to]

                        when {
                            fromPos == null -> cache[rule.from] = Pos(toPos!!.y - rule.delta.y, toPos.x - rule.delta.x)
                            toPos == null -> cache[rule.to] = Pos(fromPos.y + rule.delta.y, fromPos.x + rule.delta.x)
                            else -> {
                                cache[rule.to] = toPos
                                cache[rule.from] = fromPos
                            }
                        }
                    }
                }
            }

            solvable = rules.filter { rule -> rule.members().count { !cache.contains(it) } == 1 }
        }

        rules.filter { rule -> rule.members().count { !cache.contains(it) } == 1 }.println("Solvable")
        rules.filter { rule -> rule.members().count { !cache.contains(it) } > 1 }.size.println("?")

        val x = cache["X"] ?: error("No X found")
        return "${x.y},${x.x}"
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, example, part1Expected, "part1 example")
    solve("part1", ::part1, input)

// The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, example, part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
