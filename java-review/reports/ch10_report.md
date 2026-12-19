# Chapter 10 Review Report — `chapter_10_oop_foundations_classes_objects_and_references.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `ObjectAccessDemo.java`, `IslandOfIsolation.java`, and `BankAccountOop.java` compiled cleanly with `javac 21.0.13.1`. Procedural snippet explicitly labeled as fragment. |
| 2 | Output | PASS | Verified exact output of all 3 runnable programs (`Hi, I am Aarav (Roll #999)`, `Hi, I am Diya (Roll #102)`, `Balance: 1250.50`). |
| 3 | Claims | PASS | **Real memory-model bug fixed in Q1:** `static` fields live on the **Heap** (in HotSpot since JDK 8, with the `java.lang.Class` object), NOT in Metaspace (Metaspace holds class metadata). |
| 4 | Attribution | PASS | `javac` definite assignment vs JVM zero-initialization and tracing GC clearly attributed. |
| 5 | Consistency | PASS | Now consistent with Ch 13 (`static` fields on Heap) and Ch 02 (`BigDecimal` used for `BankAccountOop` money). |
| 6 | Forward references | PASS | Added `(see Ch 13)`, `(see Ch 24)`, `(see Ch 26)` (`==` vs `.equals()`), `(see Ch 30)`, `(see Ch 37)`. |
| 7 | Hygiene | PASS | **Fixed wrong `<title>`** (was Chapter 06!); wrapped `IslandOfIsolation`; added Procedural vs OOP `BankAccount` side-by-side (plan requirement); 1/1 SVG with `viewBox`; 1/1 table wrapped in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s; added `10.7 Quick Revision`. |
| 8 | Version | PASS | Helpful NPE (**JEP 358**, `https://openjdk.org/jeps/358`): opt-in in Java 14 (`-XX:+ShowCodeDetailsInExceptionMessages`), default from Java 15 (verified via `search_web`). |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 06: 1D Arrays & Linear RAM Internals` | `Chapter 10: OOP Foundations — Classes, Objects & References` | Fix wrong title | reasoned |
| Sec 10.1 | Missing `BankAccount` side-by-side | Added Procedural vs OOP `BankAccountOop` (using `BigDecimal`) | Match curriculum plan | compiled & run |
| Sec 10.2 | No forward ref for `==` vs `.equals()` | Added `(see Ch 26)` | Rule 6 | reasoned |
| Sec 10.4 | `"Since Java 14+"` (imprecise); unwrapped `IslandOfIsolation` | Opt-in in 14, default from 15 (JEP 358); wrapped in `public class IslandOfIsolation` | Rules 1 & 8 | compiled & run + `search_web` |
| Q1 | `"static variables live in Metaspace"` | `"Class metadata lives in Metaspace; objects and static fields live on the Heap (JDK 8+)"` | Real memory-model bug fix | reasoned (consistent with Ch 13) |
| Sec 10.5 & Q5 | Unreferenced `Integer`, `ArrayList`, `static` | Added `(see Ch 13)`, `(see Ch 24)`, `(see Ch 30)` | Rule 6 | reasoned |
| Sec 10.7 (new) | Missing Quick Revision box | Added `10.7 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `ObjectAccessDemo`: `Hi, I am Aarav (Roll #999)` / `Hi, I am Diya (Roll #102)`
- `IslandOfIsolation`: `Both nodes now unreachable from GC Roots`
- `BankAccountOop`: `Balance: 1250.50`

## 4. Snippets NOT Compiled

- Procedural `BankAccount` snippet (labeled `Procedural Fragment`).
