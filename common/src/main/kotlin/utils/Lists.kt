package utils

fun <T> List<T>.rotateLeft(n: Int): List<T> {
    if (isEmpty()) return this
    val shift = n.mod(size)
    return drop(shift) + take(shift)
}