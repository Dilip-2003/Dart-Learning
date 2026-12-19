# Chapter 02 Review Report — `chapter_02_primitives_number_systems_2s_complement_ieee754.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | Both `NumberSystemsDemo.java` and `FloatPrecisionAndBigDecimal.java` compiled cleanly with `javac 21.0.13.1`. |
| 2 | Output | PASS | **Real bug caught & fixed:** `printf("%.20f%n", 0.7f)` prints `0.69999998807907100000` (not `...7104492`). Added exact verified outputs to `NumberSystemsDemo.java` and `new BigDecimal(0.7)` line. |
| 3 | Claims | PASS | Removed/softened `ingenious`, `Never`, `Always`, `actually`, `Cool Shortcut`, and excess `!`; explained `boolean` JVM-dependent size footnote. |
| 4 | Attribution | PASS | Base conversion, underscore stripping, octal literal parsing, and `0.7` encoding attributed to `javac`; `boolean` bytecode representation noted per JVM spec. |
| 5 | Consistency | PASS | Consistent with Ch 01, Ch 03 (`short ↔ char`), Ch 06, Ch 10, Ch 28 (`String`). |
| 6 | Forward references | PASS | Added `(see Ch 03)`, `(see Ch 06)`, `(see Ch 10)`, `(see Ch 28)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (removed Type Casting & Operators); fixed `2-Step Recipe` → `3-Step Recipe`; 2/2 SVGs with `viewBox`; 2/2 tables wrapped in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s with all 4 parts; added `2.7 Quick Revision`. |
| 8 | Version | PASS | Unnamed variables/patterns `_` cited precisely: preview in Java 21 (`https://openjdk.org/jeps/443`, JEP 443) and final in Java 22 (`https://openjdk.org/jeps/456`, JEP 456). |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `...Type Casting & Operators` | `Chapter 02: Primitives, Keywords vs. Literals, Number Systems, 2's Complement & IEEE 754` | Match actual chapter scope | reasoned |
| Sec 2.1 (L710) | `used for unnamed patterns in Java 21+` | Preview in Java 21 (JEP 443), final in Java 22 (JEP 456) | Exact version/status | `search_web` (`openjdk.org/jeps/456`) |
| Sec 2.2 (L725–803) | `ONLY`, `Never zero-pad`, missing outputs in `NumberSystemsDemo` | Calm wording; exact verified output comments | Rules 2, 4, 7 | compiled & run |
| Sec 2.3 (L817–903) | Missing forward refs, unannotated `JVM-dependent*`, `faster on 32/64-bit CPUs`, no UTF-16 surrogate-pair note | Added forward refs, JVM spec footnote for `boolean`, BMP/surrogate note | Rules 2, 5, 6 | reasoned |
| Sec 2.4 (L915–924) | `ingenious`, `The 2-Step Recipe` (3 steps), `Cool Shortcut Formula` | Removed hype; renamed to `The 3-Step Recipe` and `Shortcut Formula` | Rule 7 & accuracy | reasoned |
| Sec 2.5 (L994–1070) | `printf("%.20f%n", 0.7f)` comment `0.69999998807907104492`, `false!!`, `Never`/`Always` | Exact output `0.69999998807907100000`; added `new BigDecimal(0.7)` output; calmed wording | Real runtime output fix | compiled & run |
| Sec 2.6 Q2–Q6 | Incomplete `.q-card` parts (1–3 parts each) | Standardized all 6 Q&As to full 4-part structure | Rule 9 | reasoned |
| Sec 2.7 (new) | Missing Quick Revision box | Added `2.7 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch02/NumberSystemsDemo.java` → exit `0`:
```text
5, 5, 7, 10
341256789 | 10.54 | 6.022E23
a | true
```
- `java-review/snippets/ch02/FloatPrecisionAndBigDecimal.java` → exit `0`:
```text
0.69999998807907100000
0.30000000000000004
false
0.3
0.6999999999999999555910790149937383830547332763671875
```

## 4. Snippets NOT Compiled

- None (all Java program blocks in Chapter 02 were compiled and run).
