package utils

import kotlin.time.measureTimedValue

/** The cleaner shorthand for printing output. */
fun Any?.println(name: String? = null) {
    name?.let { print("$name: ") }
    println(this)
}

/**
 * Runs [solver] on [input] and checks the result against [expected].
 * Skips (with a note) when [expected] is null, e.g. while it's still unknown.
 */
fun <T> testSolution(solver: (List<String>) -> T, input: List<String>, expected: T?, name: String = "test") {
    if (expected == null) {
        println("$name: skipped (no expected value)")
        return
    }
    val (result, time) = measureTimedValue { solver(input) }
    check(result == expected) { "$name: expected $expected, got $result" }
    println("$name: ✓ $result ($time)")
}

/** Runs [solver] on [input], prints the answer with timing and returns it. */
fun <T> solve(name: String, solver: (List<String>) -> T, input: List<String>): T {
    val (result, time) = measureTimedValue { solver(input) }
    println("$name: $result ($time)")
    return result
}
