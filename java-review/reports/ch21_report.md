# Chapter 21 Review Report

- **File:** `java/chapter_21_object_relationships_association_aggregation_composition.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All classes (`College`, `Car`, `InstrumentedHashSet`, `InstrumentedSet`) verified in `java-review/snippets/ch21/Chapter21Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Verified outputs match page text (`college.size() = 2, roster.size() = 0`, `Engine started (150 hp)`, `InstrumentedHashSet count = 6`, `InstrumentedSet count = 3`). |
| 3 | Claims | PASS | Softened GC wording (`Engine DIES` → `Engine eligible for GC`), removed `!`, removed `"100% control"` and `"zero coupling"`. |
| 4 | Attribution | PASS | Correct GC reachability phrasing; `HashSet.addAll` self-use documented as JDK behavior verified on JDK 21. |
| 5 | Consistency | PASS | Resolved contradiction with Ch 14 by using `List.copyOf(students)` defensive copy inside `College`. |
| 6 | Forward references | PASS | Added `(see Ch 14)`, `(see Ch 24)`, `(see Ch 30)`, `(see Ch 31)`, `(see Ch 32)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), added Dependency (`USES-A`), kept 1 SVG (`viewBox`) and 1 `.table-scroll` table, standardized 6 Q&As to 4-part format, added `21.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | `List.copyOf` (Java 10+) and `List.of` (Java 9+) verified via compilation on JDK 21. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 21: Object Relationships — Association, Aggregation &amp; Composition` | Wrong copied title | HTML check |
| `21.1` | Only `IS-A` / `HAS-A` | Added **Dependency (`USES-A`)** as 4th relationship + forward refs | Review checklist | Reasoned |
| `21.2` | `this.students = students;`, `"Engine DIES (GC'd too)"` | `List.copyOf(students)` defensive copy + `"eligible for GC"` | Contradiction with Ch 14 + GC accuracy | Compiled & run |
| `21.3` | Prose-only fragile base class, `!`, `"100% control"` | Added `FragileBaseClassDemo` (`InstrumentedHashSet` → `6` vs `InstrumentedSet` → `3`) | Review checklist + runnable proof | Compiled & run |
| `21.4` (Q1–Q6) | Mixed labels, `!` | Standardized 4-part labels, updated Q2/Q4, forward refs | Standard compliance | Reasoned |
| `21.5` | Missing | Added `21.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch21/Chapter21Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === Aggregation Defensive Copy ===
  college.size() = 2, roster.size() = 0
  === Composition ===
  Engine started (150 hp)
  === Fragile Base Class ===
  InstrumentedHashSet count = 6
  InstrumentedSet count = 3
  ```

## Snippets NOT Compiled

- None.
