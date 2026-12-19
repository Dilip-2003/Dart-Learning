# Chapter 41 Report — Executors, CompletableFuture & Virtual Threads

- **File:** `java/chapter_41_executors_completablefuture_and_virtual_threads.html`
- **Source JDK Tested:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)`
- **Verification Tool:** `verify_chapter.py` not present; ran PowerShell HTML gate check + `node --check subjects.js`.

## 8-Point Self-Review
| # | Check | Status | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `java-review/snippets/ch41/Chapter41Verify.java` compiled and executed on JDK 21.0.13.1. Code blocks in HTML are explicitly labeled as excerpts from `Chapter41Verify.java`. |
| 2 | Output | PASS | Every output comment matches real `Chapter41Verify` stdout (`poolSize=1, queue=0`, `poolSize=1, queue=1`, `poolSize=2, queue=1`, `Future result = 42`, `cfResult = Java 21 LTS`, `recovered = recovered:boom`, `allOf = A+B`, `handled = handled:ok`, `isVirtual = true`). |
| 3 | Claims | PASS | Separated `ThreadPoolExecutor` Javadoc queue-before-max rule from `ForkJoinPool` note; softened `"never created"` and `"Always qualify"`; version-qualified virtual thread `synchronized` pinning (Java 21–23 vs. Java 24 JEP 491). |
| 4 | Attribution | PASS | Runtime pooling/mounting/scheduling attributed to `java.util.concurrent` library / JVM runtime; virtual thread pinning rules attributed to JDK version releases. |
| 5 | Consistency | PASS | Links back to `ForkJoinPool`/parallel streams (Ch 35) and `ReentrantLock` (Ch 40). |
| 6 | Forward references | PASS | Final chapter of the curriculum; no unresolved forward references. |
| 7 | Hygiene | PASS | `<title>` correct, sections `41.1`–`41.5`, 2 inline SVGs with `viewBox`, 6 4-part `.q-card`s matching plan, Quick Revision box, 0 banned phrases, 0 raw LaTeX, 0 `!`, 0 stray backticks, CSS class `.box.warn` fixed. |
| 8 | Version | PASS | Virtual Threads finalized in Java 21 ([JEP 444](https://openjdk.org/jeps/444)); pinning change in Java 24 ([JEP 491](https://openjdk.org/jeps/491)) explicitly marked **not runtime-verified on JDK 21**. |

## Change Log
| Location | Old text / Issue | New text / Fix | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `_body_41.html` `41.1` | Missing runnable `ThreadPoolExecutor` excerpt and `ForkJoinPool` note | Added `ForkJoinPool` work-stealing note + `ThreadPoolExecutor` excerpt with verified output comments | Match curriculum plan & show verified stdout | compiled & ran |
| `_body_41.html` `41.2` / `41.3` | Snippet titles lacked fragment label | Labeled as `(excerpt from Chapter41Verify.java)` | Comply with fragment-labeling rule | reasoned |
| `_body_41.html` `41.3` | Used undefined `.box.trap` class | Changed to `.box.warn` | Match stylesheet in `_head_tpl.txt` | reasoned |
| `_body_41.html` Q1/Q5 | `"never created"` / `"Always qualify"` | Softened to `"not created because the queue does not fill"` / `"Qualify"` | Writing standard rule 2 | reasoned |
| `java/chapter_41_...html` | New file | Assembled with UTF-8 no-BOM + fixed `<title>` | Deliver Ch 41 | HTML gate + `node --check` |

## Snippets Compiled & Real Output
- `java-review/snippets/ch41/Chapter41Verify.java` (compiled & ran on JDK `21.0.13.1`):
  ```
  === ThreadPoolExecutor queue-before-max rule ===
  After submit #1: poolSize=1, queue=0
  After submit #2: poolSize=1, queue=1
  After submit #3: poolSize=2, queue=1
  === Callable / Future ===
  Future result = 42
  === CompletableFuture chaining & error handling ===
  cfResult = Java 21 LTS
  recovered = recovered:boom
  allOf = A+B
  handled = handled:ok
  === Virtual Threads (Java 21, JEP 444) ===
  isVirtual = true
  ```

## Snippets NOT Compiled
- Java 24 `JEP 491` unmounting-inside-`synchronized` behavior: **not runtime-verified** (installed JDK is `21.0.13.1`; verified spec claim via `search_web` citing `https://openjdk.org/jeps/491`).
