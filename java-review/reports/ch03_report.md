# Chapter 03 Review Report — `chapter_03_casting_type_promotion_operators_bitwise.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All 6 snippets compiled cleanly with `javac 21.0.13.1` (`PreVsPostIncrement.java` and `ShortCircuitDemo.java` wrapped from fragments into runnable classes). |
| 2 | Output | PASS | All printed-output comments matched exact runtime output (`small=44`, `negWrap=-126`, `result=626.7784146484375`, `constByte=10`, `98`, `b`, `pre=6, post=6, final a=7`, `y=22, x=12`, `r1=false, b=20`, `r2=false, b=21`, `30Java1020`, `r=12, i=7`, bitwise/shifts, `-4 is Even`, `a=9, b=5`). |
| 3 | Claims | PASS | Removed `on steroids`, `ALWAYS`, `strictly`, excess `!`; verified `JLS §15.26.2` compound assignment rule (`search_web` on `docs.oracle.com`). |
| 4 | Attribution | PASS | Constant narrowing, numeric promotion, and compound-assignment implicit casts attributed to `javac`. |
| 5 | Consistency | PASS | Consistent with Ch 02 (`short ↔ char`, 2's complement), Ch 28 (`String`), Ch 36 (`NullPointerException`). |
| 6 | Forward references | PASS | Added `(see Ch 28)` for `String` and `(see Ch 36)` for `NullPointerException`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 02); renumbered `2.8`→`3.3`, `2.10`→`3.5`, added `3.2` heading; added **Figure 3.2** (now 2/2 SVGs with `viewBox`, matching plan); 2/2 tables wrapped in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s with all 4 parts; Problems 1–2 updated with `Constraints` + Brute Force→Optimal; added `3.9 Quick Revision`. |
| 8 | Version | PASS | JLS §15.26.2 verified via `search_web` (`docs.oracle.com/javase/specs/jls/`). |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 02: ...` | `Chapter 03: Type Casting, Promotion Rules, Operators, Short-Circuiting & Bitwise Shifts` | Fix wrong title | reasoned |
| Headings | `2.8 Arithmetic...`, `2.10 Bitwise...`, missing `3.2` heading | `3.2`, `3.3`, `3.5` | Match Chapter 03 numbering | reasoned |
| Sec 3.1 | Missing constant narrowing & `char` arithmetic | Added `byte b = 10;` constant narrowing & `'a' + 1` (`98`) / `(char)('a' + 1)` (`'b'`) | Chapter 03 fix requirement | compiled & run |
| Sec 3.3–3.4 | `PreVsPostIncrement.java` & `ShortCircuitDemo.java` were unwrapped fragments | Wrapped in `public class ... { main(...) }`, added forward links `(see Ch 28)`, `(see Ch 36)` | Rule 1 & Rule 5 | compiled & run |
| Sec 3.5 | Only 1 SVG in chapter (plan asks for 2) | Added **Figure 3.2** (SVG for `<<`, `>>`, `>>>` bit fill rules) | Match plan SVG count | reasoned |
| Sec 3.6 | `like BODMAS on steroids`, `ALWAYS` | Calm technical wording | Rules 2 & 7 | reasoned |
| Sec 3.7 | Problems 1 & 2 missing Constraints / Brute Force → Optimal labels | Expanded to full 6-step format | Writing Standard #1 | compiled & run |
| Sec 3.8 Q1–Q6 | Incomplete 1–2 part cards | Standardized all 6 Q&As to 4 parts; verified JLS §15.26.2 | Rule 9 & accuracy | `search_web` + compiled |
| Sec 3.9 (new) | Missing Quick Revision box | Added `3.9 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

All 6 snippets in `java-review/snippets/ch03/` compiled cleanly with `javac 21.0.13.1` and ran with exit `0`:
- `TypePromotionDemo`: `small=44, negWrap=-126, truncated=15, d=20, x=100, result=626.7784146484375`, `constByte=10, nextCode=98, nextChar=b`, `byte300=44 | byte150=-106`
- `PreVsPostIncrement`: `pre=6, post=6, final a=7`, `y=22, x=12`, `r=12, i=7`
- `ShortCircuitDemo`: `r1=false, b is still 20`, `r2=false, b changed to 21`, `30Java`, `Java1020`, `30Java1020`
- `BitwiseAndShiftsDemo`: `2 & 3 = 2`, `2 | 3 = 3`, `2 ^ 3 = 1`, `~2 = -3`, `-128`, `0`, `2`, `-64`, `-1`, `2147483647`
- `BitwiseEvenOdd`: `-4 is Even`
- `XorSwap`: `Swapped: a=9, b=5`

## 4. Snippets NOT Compiled

- None.
