# Advent of Code

Kotlin years are one Gradle build (`:y2015` … `:y2026`), sharing `common` (utils) and `tools` (fetching).

## Daily flow

```fish
set -gx AOC_SESSION_TOKEN <session cookie>   # once, e.g. in ~/.config/fish/config.fish
./gradlew newDay          # today's input + examples, and <year>/kotlin/src/dayXX/DayXX.kt from the template
./gradlew fetch           # later: picks up the part 2 examples after solving part 1
```

Both take `-Pday=<n>` and `-Pyear=<yyyy>` (default: today, US Eastern time).
Files land in `<year>/files/dayXX/` (git-ignored). Examples are never overwritten, so hand-made ones are safe.

## New year

Copy `2026/kotlin/build.gradle.kts` and `2026/kotlin/src/template/` into `<year>/kotlin/`. The module is picked up automatically.
