package day03

import utils.Dir
import utils.Grid
import utils.Pos
import utils.parseInput
import utils.println
import utils.solve
import utils.testSolution
import kotlin.collections.plus
import kotlin.math.abs

fun main() {
    // null = not known yet, the check is skipped
    val part1Expected: Long? = 1
    val part2Expected: Long? = 196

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

//    fun part2(input: List<String>): Long {
//        val grid = Grid.fromInput(input);
//        val trees = grid.findAll('#');
//
//        val squares: MutableSet<Set<Pos>> = mutableSetOf()
//        trees.forEach { tree ->
//            println()
//            tree.println("Checking tree")
//            // Find groups of two
//            val neighbors = trees.filter { it != tree }.groupBy { tree.getDistTo(it) }
//            neighbors.println("Neighbors")
//
//            neighbors.forEach { (distance, group) ->
//                val combinations = group.flatMapIndexed { index, pos ->
//                    group.drop(index + 1).map { pos to it }
//                }
//
//                combinations.forEach { combination ->
//                    // See if those two has a common neighbour thats equal length away (and is not original tree)
//                    val found = trees.find { it != tree && it.getDistTo(combination.first) == distance && it.getDistTo(combination.second) == distance} ?: return@forEach
//                    val possibleSquare = setOf(combination.first, combination.second, found, tree);
//                    if (possibleSquare.size < 4) {
//                        println("Just picked up something here..")
//                    }
//                    squares.add(setOf(combination.first, combination.second, found, tree))
//                }
//
//            }
//
//
//        }
//
//        // ???
//        squares.println("Found ${squares.size} squares")
//
//        for (sq in squares) {
//            println()
//            grid.printWithOnly(sq.toList())
//        }
//
//        // Profit
//        return squares.size.toLong()
//    }

    fun part2(input: List<String>): Long {
        val grid = Grid.fromInput(input);
        val trees = grid.findAll('#')

        val squares: MutableSet<Set<Pos>> = mutableSetOf()

        trees.forEach { t1 ->
            val assumedEdges = trees.filter { t2 -> t2 != t1 }
            assumedEdges.forEach { t2 ->
                val dx = t2.x - t1.x
                val dy = t2.y - t1.y

                val t3 = trees.find { it.x == t2.x - dy && it.y == t2.y + dx }
                if (t3 == null) return@forEach

                val t4 = trees.find { it.x == t1.x - dy && it.y == t1.y + dx }
                if (t4 == null) return@forEach

                // Se om dette er nok, evt må vi sjekke på andre siden av edge også

                squares.add(setOf(t1, t2, t3, t4))
            }
        }

        squares.println("Fant disse firkantene")
        return squares.size.toLong()
    }

    val example = parseInput("example1")
    val input = parseInput("input")

    testSolution(::part1, parseInput("example1"), part1Expected, "part1 example")
    solve("part1", ::part1, input) // 777 too high, 708 too high, 52 "not right"

    // The part 2 example often differs: refetch (./gradlew fetch) and use example2
    testSolution(::part2, parseInput("example9"), part2Expected, "part2 example")
    solve("part2", ::part2, input)
}
