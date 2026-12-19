# Chapter 16 Review Report

- **File:** `java/chapter_16_inheritance_and_super_keyword.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All classes/methods verified inside `java-review/snippets/ch16/Chapter16Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | All printed outputs match real `java Chapter16Verify` stdout (`1. Animal(String): Bruno`, `2. Dog(String)`, `Bruno is eating`, `Bruno (Lab) barks`, `Animal sound`, `Bruno vs Dog`, `Init 1..6`, `TrapChild.init(): role = null`, `TrapChild ctor: role = Admin`, matching `identityHashCode` `2061475679`). |
| 3 | Claims | PASS | Fixed wrong `"Access them via super(...)"` claim; qualified `"Every Java class"` (except `Object`); qualified single Heap object as conceptual; removed `!` and `"guarantees"`. |
| 4 | Attribution | PASS | `javac` inserts implicit `super()`; JVM allocates object and dispatches overridden methods dynamically (including inside parent constructor). |
| 5 | Consistency | PASS | Consistent with Ch 11 (constructors, JEP 513, overridable-in-ctor trap), Ch 13 (static init order), and Ch 17 (field hiding). |
| 6 | Forward references | PASS | Added `(see Ch 17)`, `(see Ch 18)`, `(see Ch 20)`, `(see Ch 21)`, `(see Ch 26)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), wrapped `SingleInheritance` & `SuperDemo` with `main`, kept 2 SVGs (`viewBox`) and 1 `.table-scroll` table, standardized 6 Q&As to 4-part format, added `16.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | Cited JEP 513 (Java 25 final, Flexible Constructor Bodies: `https://openjdk.org/jeps/513`). Not runnable on JDK 21 — marked as version-qualified prose only. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 16: Inheritance &amp; the super Keyword` | Wrong copied title | HTML check |
| `16.1` | `"without a getter or super(...)"`; commented usage in `SingleInheritance` | Corrected `super(...)` claim; added `main` + outputs; excepted `Object`; softened Heap claim | Accuracy & runnable code | Compiled & run |
| `16.3` | No warning on `Dog.label` field hiding; no full init order; no parent-ctor-calls-override trap; unqualified `"first statement"` | Added field-hiding warning, `FullInitOrderDemo`, `CtorOverrideTrap`, `SuperDemo.main`, JEP 513 note | Review checklist & accuracy | Compiled & run |
| `16.4` (Q1–Q6) | Mixed labels, `"super(...)"` access claim in Q2, `!` in Q6 | Standardized 4-part labels, fixed Q2, updated Q3/Q5/Q6, cited exact verified `identityHashCode` | Standard compliance | Compiled & run |
| `16.5` | Missing | Added `16.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch16/Chapter16Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === SuperDemo ===
  1. Animal(String): Bruno
     Animal identityHashCode = 2061475679
  2. Dog(String)
     Dog identityHashCode    = 2061475679
  Bruno is eating
  Bruno (Lab) barks
  Animal sound
  Bruno vs Dog
  === Full Init Order ===
  Init 1. Base static block
  Init 2. Child static block
  Init 3. Base instance block
  Init 4. Base constructor
  Init 5. Child instance block
  Init 6. Child constructor
  === Parent Ctor Overridden Method Trap ===
  TrapChild.init(): role = null
  TrapChild ctor: role = Admin
  ```

## Snippets NOT Compiled

- None (JEP 513 Java 25 feature is prose-only and noted as not runnable on JDK 21).
