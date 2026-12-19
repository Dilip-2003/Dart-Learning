# Module 6 Interview Bank Report — Functional Java, Exceptions, JVM GC & Concurrency

- **File:** `java/module_06_interview_bank.html`
- **Source JDK Tested:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)`
- **Verification Tool:** `verify_chapter.py` not present; ran PowerShell HTML gate check + `node --check subjects.js`.

## 8-Point Self-Review
| # | Check | Status | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `java-review/snippets/m6_bank/M6BankVerify.java` compiled and executed on JDK 21.0.13.1 covering all 5 coding problems (Q6–Q10). |
| 2 | Output | PASS | All sample outputs and inline comments match exact `M6BankVerify` stdout (`{java=2, jvm=2, stream=1}`, `{}`, `42/0`, `100/1..3`, `[1, 2, 3, 4, 5]`, `100000`, `false, value=A, stamp=3`, `[user:ok, FALLBACK:timeout, EMPTY]`). |
| 3 | Claims | PASS | Separated HotSpot ergonomics (`JEP 248`) from JVM spec; `System.gc()` described as hint only; no "faster" claims for `Runnable` or parallel streams; `StampedLock` explicitly marked not reentrant; `volatile` visibility/ordering vs atomicity. |
| 4 | Attribution | PASS | `javac` attributed for `invokedynamic` lambdas and checked exceptions; HotSpot/library attributed for GC, `ForkJoinPool`, and `ThreadPoolExecutor`. |
| 5 | Consistency | PASS | Consistent with Ch 25, Ch 34–41 (`BigDecimal` avoided cleanly; integer/String tasks used). |
| 6 | Forward references | PASS | All topics link back cleanly to Ch 25 and Ch 34–41. |
| 7 | Hygiene | PASS | `<title>` correct, 10 Q&As (5 4-part theory + 5 6-step coding), 0 banned phrases, 0 raw LaTeX, 0 prose `!`, 0 stray backticks, registered in `subjects.js`. |
| 8 | Version | PASS | `JEP 248` (Java 9), `JEP 444` (Java 21 final), and `JEP 491` (Java 24, explicitly noted **not runtime-verified on JDK 21**). |

## Change Log
| Location | Issue / Action | Fix / Implementation | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `java/module_06_interview_bank.html` | New file | Built 5 theory Q&As (Q1–Q5) + 5 6-step coding solutions (Q6–Q10) | Complete Module 6 capstone | HTML gate + `M6BankVerify` |
| `subjects.js` | Missing `java_m6_bank` | Registered `java_m6_bank` pointing to `java/module_06_interview_bank.html` | Avoid broken/missing hub link | `node --check subjects.js` |

## Snippets Compiled & Real Output
- `java-review/snippets/m6_bank/M6BankVerify.java` (JDK `21.0.13.1`):
  ```
  Q6 freq = {java=2, jvm=2, stream=1}
  Q6 empty = {}
  Q7 valid = 42, fallbackCalls=0
  Q7 invalid = 100, fallbackCalls=1
  Q7 negative = 100, fallbackCalls=2
  Q7 overflow = 100, fallbackCalls=3
  Q8 received = [1, 2, 3, 4, 5]
  Q9 casCounter = 100000
  Q9 abaStaleUpdated = false, value=A, stamp=3
  Q10 fanOut = [user:ok, FALLBACK:timeout, EMPTY]
  ```

## Snippets NOT Compiled
- Java 24 `JEP 491` behavior cited in Q5: **not runtime-verified** on JDK 21.0.13.1 (source: `https://openjdk.org/jeps/491`).
