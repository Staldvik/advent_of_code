// A year module: solutions live directly in src/dayXX/
plugins {
    id("aoc-kotlin")
}

kotlin {
    sourceSets.main { kotlin.srcDir("src") }
}

sourceSets.main {
    java.srcDir("src")
}
