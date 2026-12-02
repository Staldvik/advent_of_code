package utils

import java.math.BigInteger
import java.security.MessageDigest

/** Converts string to md5 hash. */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

fun String.allIndexesOf(substring: String): List<Int> {
    return this.windowed(substring.length).toList().withIndex().mapNotNull { (index, it) ->
        if (it == substring) index
        else null
    }
}

fun <T> List<T>.exceptIndex(index: Int): List<T> {
    return this.filterIndexed { i, _ -> i != index }
}
