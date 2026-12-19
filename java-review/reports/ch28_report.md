# Chapter 28 Review Report

- **File:** `java/chapter_28_strings_pool_immutability_and_builders.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets (`StringPoolDemo` + 4 Unicode-safe String problems) verified in `java-review/snippets/ch28/Chapter28Verify.java` (`javac -encoding UTF-8`, exit `0`). |
| 2 | Output | PASS | Verified stdout matches every comment (`true, true, false, false, true, true`; `avaJ`; emoji preserved as single code point; `true`, `false`, `true`, `false`, `w`, `-1`). |
| 3 | Claims | PASS | Separated HotSpot SCP/Compact Strings details from spec; qualified `StringBuffer` thread safety (individual calls synchronized; compound ops still need locking); no hype/`!`. |
| 4 | Attribution | PASS | Constant folding attributed to `javac` (JLS §15.28); `StringConcatFactory` runtime concat to JDK 9+ `invokedynamic`. |
| 5 | Consistency | PASS | Consistent with Ch 13 (constant folding), Ch 27 (immutability), and Ch 31 (`HashMap` cached hashCode). |
| 6 | Forward references | PASS | Added `(see Ch 31)`, `(see Ch 35)`, `(see Ch 39)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 1 `.table-scroll` table, 4 6-step String problems, 6 4-part `.q-card`s matching plan, `28.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Cited JEP 254 (Java 9 final, Compact Strings: `https://openjdk.org/jeps/254`) and SCP Java 7 Heap move (both verified via `search_web`, not raw HTML fetch). |

## Snippets Compiled & Run

- `java-review/snippets/ch28/Chapter28Verify.java` (`javac -encoding UTF-8` exit `0`, stdout verified).
