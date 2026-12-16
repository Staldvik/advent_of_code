package utils

fun <T> List<T>.rotateLeft(n: Int): List<T> {
    if (isEmpty()) return this
    val shift = n.mod(size)
    return drop(shift) + take(shift)
}

fun <T> permutationsWithRepetition(items: List<T>, maxLen: Int): List<List<T>> {
    val result = mutableListOf<List<T>>()

    fun helper(current: MutableList<T>) {
        if (current.isNotEmpty()) result.add(current.toList())
        if (current.size == maxLen) return

        for (item in items) {
            current.add(item)
            helper(current)
            current.removeAt(current.lastIndex)
        }
    }

    helper(mutableListOf())
    return result
}