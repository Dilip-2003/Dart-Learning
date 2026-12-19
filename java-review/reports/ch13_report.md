# Chapter 13 Review Report — `chapter_13_static_and_final_keywords.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `Chapter13Verify.java` (constant folding, inheritance static/instance/ctor order, `final int[]`) compiled cleanly with `javac 21.0.13.1`. `FinalRefAndBlank.java` labeled `Fragment`. |
| 2 | Output | PASS | Verified `MAX=100` prints before `Config loaded`, `1..6` inheritance init order, `nums[0]=99`. |
| 3 | Claims | PASS | Removed `Always access`, `never needs`, `guarantees`, excess `!`; fixed Q1 version-unqualified claim on removing `static` from `main`. |
| 4 | Attribution | PASS | Constant folding attributed to `javac`; class initialization to the JVM. |
| 5 | Consistency | PASS | Consistent with Ch 10 (`static` fields on Heap), Ch 11 (instance blocks only after `super(...)`). |
| 6 | Forward references | PASS | Added `(see Ch 11)`, `(see Ch 16)`, `(see Ch 24)`, `(see Ch 25)`, `(see Ch 27)`, `(see Ch 28)`, `(see Ch 31)`, `(see Ch 34)`. |
| 7 | Hygiene | PASS | **Fixed wrong `<title>`** (was Chapter 06!); added `static` nested classes preview, effectively-final note, & inheritance static init order; 1/1 SVG with `viewBox`; 1/1 table in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s; added `13.5 Quick Revision`. |
| 8 | Version | PASS | **JEP 512** (final in Java 25, `https://openjdk.org/jeps/512`) and JEP 445 (preview in Java 21) cited accurately; noted *not runtime-verified on JDK 25*. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 06: 1D Arrays & Linear RAM Internals` | `Chapter 13: static & final Keywords` | Fix wrong title | reasoned |
| Sec 13.1 | Missing `static` nested class preview & forward refs | Added static nested class note + `(see Ch 10, Ch 24, Ch 25)` | Chapter 13 fix requirement | reasoned |
| Sec 13.2 | Missing inheritance static init order | Added `Parent static → Child static → Parent instance → Parent() → Child instance → Child()` | Chapter 13 fix requirement | compiled & run |
| Sec 13.3 | Unlabeled fragment; missing effectively-final note | Labeled `Fragment`; added effectively-final note `(see Ch 25, Ch 34)` | Rules 1 & 6 | compiled & run |
| Q1, Q3, Q6 | Unqualified `main` error; imprecise Q3 wording; missing forward refs | Qualified with JEP 512 (Java 25); aligned Q3 with Ch 11; added forward refs | Rules 5, 6, 8 | `search_web` + reasoned |
| Sec 13.5 (new) | Missing Quick Revision box | Added `13.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch13/Chapter13Verify.java` → exit `0`:
```text
MAX=100
Config loaded
SEED=true
1. Parent static
2. Child static
3. Parent instance
4. Parent ctor
5. Child instance
6. Child ctor
nums[0]=99
```

## 4. Snippets NOT Compiled

- Java 25 instance `main` (**JEP 512**) — not runnable on installed JDK `21.0.13.1`.
