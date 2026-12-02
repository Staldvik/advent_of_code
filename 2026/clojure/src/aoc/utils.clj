(ns aoc.utils
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn day-name
  "`aoc.day02` -> \"day02\"."
  [ns-name]
  (let [day (last (str/split (str ns-name) #"\."))]
    (when-not (re-matches #"day\d{2}" day)
      (throw (ex-info (str "Expected solution in namespace aoc.dayXX, was '" ns-name "'") {})))
    day))

(defn find-year-dir
  "Nearest ancestor (or self) named as a year that contains a `files` folder."
  [start]
  (->> (iterate #(.getParentFile ^java.io.File %) (.getAbsoluteFile (io/file start)))
       (take-while some?)
       (filter #(and (re-matches #"\d{4}" (.getName ^java.io.File %))
                     (.isDirectory (io/file % "files"))))
       first))

(defn- source-dir []
  (when-let [url (io/resource "aoc/utils.clj")]
    (when (= "file" (.getProtocol url))
      (io/file (.toURI url)))))

(defn year-dir []
  (or (some-> (System/getProperty "aoc.yearDir") io/file)
      (some-> (source-dir) find-year-dir)
      (find-year-dir (System/getProperty "user.dir"))
      (throw (ex-info "Could not locate <year>/files. Set -Daoc.yearDir=<repo>/<year>" {}))))

(defn read-puzzle-file
  "Reads `<year>/files/dayXX/<name>.txt` (trailing newlines removed)."
  [ns-name name]
  (let [day  (day-name ns-name)
        file (io/file (year-dir) "files" day (str name ".txt"))]
    (when-not (.exists file)
      (throw (ex-info (str "Missing " file ". Fetch it with: ./gradlew fetch -Pday=<day>") {})))
    (str/replace (slurp file) #"[\r\n]+$" "")))

(defmacro read-input
  "Input file as a single string. Day is taken from the calling namespace."
  [name]
  `(read-puzzle-file '~(ns-name *ns*) ~name))

(defmacro parse-input
  "Input file as a vector of lines. Day is taken from the calling namespace."
  [name]
  `(str/split-lines (read-puzzle-file '~(ns-name *ns*) ~name)))

(defn- timed [f]
  (let [start  (System/nanoTime)
        result (f)]
    [result (format "%.3fms" (/ (- (System/nanoTime) start) 1e6))]))

(defn test-solution
  "Runs `solver` on `input` and checks the result against `expected`.
  Skips (with a note) when `expected` is nil, e.g. while it's still unknown."
  ([solver input expected] (test-solution solver input expected "test"))
  ([solver input expected name]
   (if (nil? expected)
     (println (str name ": skipped (no expected value)"))
     (let [[result time] (timed #(solver input))]
       (when-not (= expected result)
         (throw (ex-info (str name ": expected " expected ", got " result)
                         {:expected expected :actual result})))
       (println (str name ": ✓ " result " (" time ")"))))))

(defn solve
  "Runs `solver` on `input`, prints the answer with timing and returns it."
  [name solver input]
  (let [[result time] (timed #(solver input))]
    (println (str name ": " result " (" time ")"))
    result))
