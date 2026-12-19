# Chapter 04 Review Report — `chapter_04_control_flow_selection_switch_pattern_matching.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All 3 snippets compiled cleanly with `javac 21.0.13.1` (`PatternMatchingSwitch21.java` wrapped from standalone method into runnable class with `main`). |
| 2 | Output | PASS | All printed-output comments match real output verbatim (`Grade B`, `2024 is Leap Year`, `Wednesday`, `Type: Weekday`, and all 5 `describe(...)` outputs). |
| 3 | Claims | PASS | Softened/removed `strict`, `massive`, `ONLY`, `ZERO`, `Relaxing!`, excess `!`; kept JVM spec caveat on `lookupswitch` search algorithm. |
| 4 | Attribution | PASS | **Fixed heading 4.3:** changed `"How the JVM Builds Jump Tables"` → `"How javac Emits Jump Tables"`. Tagged jump-table bytecode internals `Advanced / optional`. |
| 5 | Consistency | PASS | Consistent with Ch 24 (wrappers), Ch 27 (`enum`), Ch 28 (`String`), Ch 36 (`NullPointerException`). |
| 6 | Forward references | PASS | Added `(see Ch 24)`, `(see Ch 27)`, `(see Ch 28)`, `(see Ch 36)`. |
| 7 | Hygiene | PASS | Renamed `Lecture07_Selection.java` → `SelectionDemo.java` (`public class SelectionDemo`), removed `Practice PDF Bonus`, renamed `ModernSwitchJava21.java` → `SwitchDemo.java`, fixed duplicate `4.4` section numbering (`4.5 Q&As`, `4.6 Quick Revision`), 1/1 SVG with `viewBox` (matches plan), 0 banned phrases, 6/6 `.q-card`s with all 4 parts, added Quick Revision box. |
| 8 | Version | PASS | Pattern Matching for `switch` cited as final in Java 21 (`https://openjdk.org/jeps/441`, JEP 441, verified via `search_web`). |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| Sec 4.2 (L682–700) | `Lecture07_Selection.java` / `public class Demo`, `Practice PDF Bonus` | `SelectionDemo.java` / `public class SelectionDemo`, `Leap Year check`, exact output comments | Remove banned phrases & match filename to class | compiled & run |
| Sec 4.3 (L715–721) | `How the JVM Builds Jump Tables`, `massive`, `ONLY` | `How javac Emits Jump Tables`, `Advanced / optional`, forward links | Correct attribution (`javac` vs JVM) | reasoned |
| Sec 4.4 (L781–826) | `ModernSwitchJava21.java` (`class SwitchDemo`), unwrapped `PatternMatchingSwitch21` fragment | `SwitchDemo.java`, wrapped `PatternMatchingSwitch21` with `main`, cited JEP 441, exact outputs | Rules 1, 7, 8 | compiled & run + `search_web` |
| Sec 4.5 Q1–Q6 | Duplicate `4.4` heading; incomplete 1–3 part `.q-card`s | Renumbered to `4.5`; standardized all 6 Q&As to 4 parts | Rule 9 & section numbering | reasoned |
| Sec 4.6 (new) | Missing Quick Revision box | Added `4.6 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

All 3 snippets in `java-review/snippets/ch04/` compiled cleanly with `javac 21.0.13.1` and ran with exit `0`:
- `SelectionDemo`: `Grade B`, `2024 is Leap Year`
- `SwitchDemo`: `Wednesday`, `Type: Weekday`
- `PatternMatchingSwitch21`: `Missing input (null)`, `Positive int: 5`, `Non-positive int: -2`, `String of length 4`, `Other object`

## 4. Snippets NOT Compiled

- None.
