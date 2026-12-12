# Advent of Code

Kotlin years are one Gradle build (`:y2015` … `:y2026`), sharing `common` (utils) and `tools` (fetching).

## Daily flow

```fish
set -gx AOC_SESSION_TOKEN <session cookie>   # once, e.g. in ~/.config/fish/config.fish
./gradlew newDay          # asks for the day; its input + examples, and <year>/kotlin/src/dayXX/DayXX.kt from the template
./gradlew fetch           # later: picks up the part 2 examples after solving part 1
```

You can also pass the token directly to either task with `-Ptoken=<token>`.
The environment variable is used when the Gradle property is not provided; prefer it
for sensitive tokens to avoid recording the token in shell history.

Both ask for the day (Enter = today, US Eastern time); skip the question with `-Pday=<n>`. `-Pyear=<yyyy>` defaults to this year.
Files land in `<year>/files/dayXX/` (git-ignored). Examples are never overwritten, so hand-made ones are safe.

## New year

Copy `2026/kotlin/build.gradle.kts` and `2026/kotlin/src/template/` into `<year>/kotlin/`. The module is picked up automatically.

## Clojure (2026)

`2026/clojure` is a Leiningen project that reads the same `2026/files/dayXX/` inputs (day taken from the namespace `aoc.dayXX`).

```fish
cd 2026/clojure
cp src/aoc/template.clj src/aoc/day03.clj   # then rename the ns to aoc.day03
lein run -m aoc.day03
lein test
```
