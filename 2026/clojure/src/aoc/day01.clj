(ns aoc.day01
    (:require [aoc.utils :refer [parse-input solve test-solution]]))

;; nil = not known yet, the check is skipped
(def part1-expected 1)
(def part2-expected 2)

(defn part1 [input]
      (println input)
      1)

(defn part2 [input]
      0)

(defn -main [& _]
      (let [example (parse-input "example1")
            input (parse-input "input")]
           (test-solution part1 example part1-expected "part1 example")
           (solve "part1" part1 input)

           ;; The part 2 example often differs: refetch (./gradlew fetch) and use example2
           (test-solution part2 example part2-expected "part2 example")
           (solve "part2" part2 input)))
