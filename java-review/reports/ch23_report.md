# Chapter 23 Review Report

- **File:** `java/chapter_23_design_patterns_singleton_factory_builder_strategy.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets (`AppConfig`, `BillPughSingleton`, `Registry`, reflection tests, `NotificationFactory`, `HttpRequest.Builder`, `StrategyDemo`) verified in `java-review/snippets/ch23/Chapter23Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Verified stdout matches every comment/description (`Cannot reflectively create enum objects`, `Holder defeated by reflection: true`, `SMS: OTP 4821`, `Email: Welcome`, `req=https://example.com, timeout=5000`, `BubbleSort`/`QuickSort`). |
| 3 | Claims | PASS | Removed `!`, `"100%"`, `"impossible"`, `"automatically"`; qualified Bill Pugh as JLS §12.4.2 lazy init (still vulnerable to Reflection/Serialization); clarified `enum` loads lazily on first initialization (not JVM startup). |
| 4 | Attribution | PASS | JMM `volatile` reordering/happens-before, JVM class-initialization lock, and Reflection behavior stated accurately. |
| 5 | Consistency | PASS | Consistent with Ch 11 (`return this;`), Ch 20–22 (interfaces, composition, OCP/DIP). |
| 6 | Forward references | PASS | Added `(see Ch 11)`, `(see Ch 20)`, `(see Ch 21)`, `(see Ch 22)`, `(see Ch 24)`, `(see Ch 27)`, `(see Ch 28)`, `(see Ch 30)`, `(see Ch 33)`, `(see Ch 39)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), added Figure 23.1 (now 2 SVGs matching plan!), renamed code bars to match class names, standardized 6 Q&As to 4-part format, added `23.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | `List.of` (Java 9+), switch expression (Java 14+), verified by compilation on JDK 21. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 23: Design Patterns — Singleton, Factory, Builder &amp; Strategy` | Wrong copied title | HTML check |
| `23.1` | Only 1 SVG in chapter; no Bill Pugh/Enum code; `!`, `"100%"`, `"automatically"` | Added **Figure 23.1** (DCL flow), `BillPughSingleton`, `enum Registry`, Reflection attack findings | Match plan (2 SVGs) + accuracy | Compiled & run |
| `23.2` | Referenced undefined `Notification` classes; no `null` guard | Added complete interface + classes + `null` check + `Locale.ROOT` | Runnable, defensive | Compiled & run |
| `23.3` | No validation in `HttpRequest.Builder`; no Strategy code | Added `private final`, getters, validation in `Builder`/`timeout`, and runnable `StrategyDemo` | Review checklist + consistency with Q3 | Compiled & run |
| `23.4` (Q1–Q6) | Mixed labels, `!`, `"impossible"`, `"eagerly when enum loads"` clarified | Standardized 4-part labels, forward refs, calm wording | Standard compliance | Reasoned + compiled |
| `23.5` | Missing | Added `23.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch23/Chapter23Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === Singletons ===
  DCL same instance: true
  Holder same instance: true
  Enum status: ACTIVE
  Enum reflection blocked: Cannot reflectively create enum objects
  Holder defeated by reflection: true
  === Factory ===
  SMS: OTP 4821
  Email: Welcome
  === Builder ===
  req=https://example.com, timeout=5000
  === Strategy ===
  Sorting with BubbleSort (3 items)
  Sorting with QuickSort (3 items)
  ```

## Snippets NOT Compiled

- Serialization `readResolve()` trap is prose-only (no snippet in chapter).
