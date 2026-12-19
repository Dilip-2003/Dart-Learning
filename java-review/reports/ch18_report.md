# Chapter 18 Review Report

- **File:** `java/chapter_18_runtime_polymorphism_dynamic_dispatch_and_casting.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All classes/methods verified in `java-review/snippets/ch18/Chapter18Verify.java` (`javac` exit `0`). `EqualsOverloadTrap` and `CtorDispatchPuzzle` excerpts correspond directly to `StudentBad` and `BaseCtor`/`SubCtor`. |
| 2 | Output | PASS | All output comments match real `java Chapter18Verify` stdout (`Dog barks`, `Dog fetches ball`, `Caught: ClassCastException`, `false`, `true`, `SubCtor tag = null, constTag = CONST_READY`). |
| 3 | Claims | PASS | Tagged HotSpot `vtable` details as `Advanced / optional` (implementation detail, not JVM spec), removed `!` and `"constant time"` absolutes, kept JLS-guaranteed non-null pattern binding. |
| 4 | Attribution | PASS | `javac` checks compile-time reference type, emits `invokevirtual`, and inlines compile-time constants (`constTag`); JVM handles runtime dispatch and JIT devirtualization. |
| 5 | Consistency | PASS | Consistent with Ch 01 (JIT), Ch 16 (parent-ctor-calls-override trap), and Ch 17 (overload vs override). |
| 6 | Forward references | PASS | Added `(see Ch 01)`, `(see Ch 19)`, `(see Ch 26)`, `(see Ch 28)`, `(see Ch 30)`, `(see Ch 36)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), wrapped `CovariantOverride` & `CastingAndPatternMatch` with `main`, kept 1 SVG (`viewBox`) and 1 `.table-scroll` table, standardized 6 Q&As to 4-part format, added `18.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | Cited JEP 394 (Java 16 final, `https://openjdk.org/jeps/394`) and JEP 441 (Java 21 final, `https://openjdk.org/jeps/441`), verified via `search_web` scoped to `openjdk.org/jeps/` (not raw HTML fetch). |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 18: Runtime Polymorphism, Dynamic Dispatch &amp; Casting` | Wrong copied title | HTML check |
| `18.1` | Fragment `CovariantOverride`, no `equals` trap | Added `main`, forward refs, and `EqualsOverloadTrap` box (`false` vs `true`) | Review checklist + runnable code | Compiled & run |
| `18.2` | `vtable` presented as universal JVM spec without JIT devirtualization | Tagged `Advanced / optional`, added JIT devirtualization link to Ch 01, added `CtorDispatchPuzzle` (`null` vs `CONST_READY`) | Accuracy & review checklist | Compiled & run |
| `18.3` | Fragment missing `Cat`/`Dog.fetch()`, `!` | Made self-contained runnable `CastingAndPatternMatch`, cited JEP 394 | Runnable code + JEP link | Compiled & run |
| `18.4` (Q1–Q6) | Mixed labels, `!`, missing JEPs | Standardized 4-part labels, added JEP 394/441 & forward refs | Standard compliance | Reasoned + `search_web` |
| `18.5` | Missing | Added `18.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch18/Chapter18Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === Covariant & Dynamic Dispatch ===
  Dog barks
  Dog barks
  === Pattern instanceof & ClassCastException ===
  Dog fetches ball
  Caught: ClassCastException
  === equals Overload Trap ===
  s1.equals(s2) [Object ref]: false
  s2.equals(s2) [StudentBad ref]: true
  === Constructor Overridden Method Puzzle ===
  SubCtor tag = null, constTag = CONST_READY
  ```

## Snippets NOT Compiled

- None (the `if (a instanceof Dog d && d.age > 2)` illustrative reference in Q6 is prose only; `Dog` in `CastingAndPatternMatch` omits `age`).
