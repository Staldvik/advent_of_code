package day03

import utils.Dir
import utils.Grid
import utils.Pos
import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution
import kotlin.math.abs

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: Long? = 5
    val part2Expected: Long? = null

    fun part1(input: List<String>): Long {
        val grid = Grid.fromInput(input);
        val trees = grid.findAll('#')

        val squares: MutableSet<Set<Pos>> = mutableSetOf()

        trees.forEach { tree ->
            val downRights = trees.filter {
                tree.getDirTo(it) == Dir(1, 1) // Down to the right
            }

            downRights.forEach { diagonal ->
                val distance = tree.getDistTo(diagonal, withDiagonal = true)
                // check up
                val upTree = trees.find { it.x == diagonal.x && it.y < diagonal.y && diagonal.getDistTo(it) == distance }
                if (upTree == null) return@forEach

                // check left
                val leftTree = trees.find { it.y == diagonal.y && it.x < diagonal.x && diagonal.getDistTo(it) == distance }
                if (leftTree == null) return@forEach

                val square = setOf(tree, diagonal, upTree, leftTree)

                if (!squares.contains(square)) {
                    squares.add(square)
                }
            }
        }

        return squares.size.toLong()
    }

    fun part2(input: List<String>): Long {
        return 0
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, parseInput("example9"), part1Expected, "part1 example")
    solve("part1", ::part1, input) // 777 too high, 708 too high, 52 "not right"

    // The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, example, part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
