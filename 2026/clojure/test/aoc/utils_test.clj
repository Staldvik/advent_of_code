(ns aoc.utils-test
  (:require [aoc.utils :as u]
            [clojure.java.io :as io]
            [clojure.test :refer [deftest is testing]])
  (:import (java.nio.file Files)
           (java.nio.file.attribute FileAttribute)))

(defn- count-lines [input] (count input))

(deftest day-name-test
  (is (= "day02" (u/day-name 'aoc.day02)))
  (is (thrown? clojure.lang.ExceptionInfo (u/day-name 'aoc.template))))

(deftest find-year-dir-test
  (let [root    (.toFile (Files/createTempDirectory "aoc" (make-array FileAttribute 0)))
        year    (io/file root "2026")
        nested  (io/file year "clojure/src/aoc")]
    (.mkdirs (io/file year "files"))
    (.mkdirs nested)
    (is (= year (u/find-year-dir nested)))
    (is (nil? (u/find-year-dir root)))))

(deftest test-solution-test
  (testing "passes on match"
    (is (nil? (u/test-solution count-lines ["a" "b"] 2))))
  (testing "fails on mismatch"
    (is (thrown? clojure.lang.ExceptionInfo (u/test-solution count-lines ["a"] 2))))
  (testing "skips when expected is nil"
    (is (nil? (u/test-solution count-lines ["a"] nil)))))

(deftest solve-test
  (is (= 1 (u/solve "part1" count-lines ["a"]))))
