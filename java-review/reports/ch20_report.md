# Chapter 20 Review Report

- **File:** `java/chapter_20_interfaces_and_modern_java_contracts.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets (`Flyable`/`Drone`, `LoggerA`/`LoggerB`/`ConsoleLogger`, `@FunctionalInterface MathOp`, `sealed interface Shape` + exhaustive `switch`) verified in `java-review/snippets/ch20/Chapter20Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Every output comment matches real `java Chapter20Verify` stdout (`Drone flying up to 40000`, `LoggerA static info`, `Write: started`, `[A] ready`, `add(3, 4) = 7`, `Circle area = 12.57`, `Rect area = 15.00`). |
| 3 | Claims | PASS | Removed `!`, softened phrasing while keeping JLS-guaranteed rules (`public static final` fields, `static` methods not inherited, class-wins rule JLS §9.4.1). |
| 4 | Attribution | PASS | Implicit modifiers & `@FunctionalInterface`/exhaustiveness checks attributed to `javac`. |
| 5 | Consistency | PASS | Consistent with Ch 04 (`switch` pattern matching JEP 441), Ch 15 (JEP 409), and Ch 19 (`protected` abstract vs `public` interface method). |
| 6 | Forward references | PASS | Added `(see Ch 19)`, `(see Ch 26)`, `(see Ch 27)`, `(see Ch 30)`, `(see Ch 33)`, `(see Ch 34)`, `(see Ch 35)`, `(see Ch 38)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), matched code bar titles to class names, added `main` methods, kept 1 SVG (`viewBox`) and 1 `.table-scroll` table, standardized 6 Q&As to 4-part format, added `20.6 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | Cited JEP 409 (Java 17 final, Sealed Classes) and JEP 441 (Java 21 final, Pattern Matching for `switch`), verified via `search_web` scoped to `openjdk.org/jeps/` (not raw HTML fetch). |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 20: Interfaces &amp; Modern Java Contracts` | Wrong copied title | HTML check |
| `20.1` | Missing `main`, no constant-interface anti-pattern, `!` | Added `main`, constant-interface anti-pattern box, forward refs, calm wording | Review checklist & runnable code | Compiled & run |
| `20.2` | `ModernInterface.java` title, `!` | Renamed `LoggerA.java`, forward refs, calm wording | Code bar match & tone | Compiled & run |
| `20.3` | Missing `LoggerB`, no `main`, no `@FunctionalInterface` lambda or `sealed` interface | Added `LoggerB`, `ConsoleLogger.main`, `FunctionalAndSealedDemo` (`MathOp` lambda + `sealed interface Shape` + exhaustive `switch`) | Review checklist | Compiled & run |
| `20.5` (Q1–Q6) | Mixed labels, `!` | Standardized 4-part labels, JLS §9.4.1, forward refs | Standard compliance | Reasoned |
| `20.6` | Missing | Added `20.6 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch20/Chapter20Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === BasicInterface ===
  Drone flying up to 40000
  === ModernInterface & Diamond ===
  LoggerA static info
  Write: started
  [A] ready
  === FunctionalInterface ===
  add(3, 4) = 7
  === Sealed Interface ===
  Circle area = 12.57
  Rect area = 15.00
  ```

## Snippets NOT Compiled

- None.
