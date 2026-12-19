# Module 3 Interview Bank Review Report

- **File:** `java/module_03_interview_bank.html` (30 Q&As)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Core runnable/tricky snippets (`BoxM3`, `InitOrder`, `ConfigM3`, `C_M3` diamond, `SafeStack`, `ChildTrap`) verified in `java-review/snippets/m3_bank/M3BankVerify.java` (`javac` exit `0`). Fragment snippets in other cards are illustrative excerpts matching verified Ch 10–23 classes. |
| 2 | Output | PASS | Verified outputs match page text (`1. 1-arg: 10`, `2. No-arg`, `1..6`, `MAX=100`, `Config loaded`, `A`, `B.info`, `pop = 20`, `Child x=0`). |
| 3 | Claims | PASS | Removed `"100%"`, `!` marks, softened GC wording (`dies with parent` → `eligible for GC`), tagged HotSpot layout/vtable details as `Advanced / optional`. |
| 4 | Attribution | PASS | `javac` vs JVM/HotSpot attributions align with Ch 10–23. |
| 5 | Consistency | PASS | Fixed `College` defensive copy (`List.copyOf`), `Q4` JEP 519, `Q10` `List.of()` shallow caveat, `Q14` JEP 513, `Q18` JEP 394 + devirtualization, `Q19` `BigDecimal` note. |
| 6 | Forward references | PASS | Added forward refs to Ch 14, Ch 21, Ch 30, Ch 02, Ch 01, Ch 12. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), 30 `.q-card`s, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Linked JEP 394 (Java 16), JEP 513 (Java 25), JEP 519 (Java 25). |

## Snippets Compiled & Run

- `java-review/snippets/m3_bank/M3BankVerify.java` (`javac` exit `0`, actual stdout):
  ```
  === Q3 Box ===
  1. 1-arg: 10
  2. No-arg
  b.w = 25
  === Q8 Init Order ===
  1. Parent static
  2. Child static
  3. Parent instance
  4. Parent ctor
  5. Child instance
  6. Child ctor
  === Q9 Constant Folding ===
  MAX=100
  Config loaded
  SEED=92
  === Q21 Interface Diamond ===
  A
  B.info
  === Q24 SafeStack ===
  pop = 20
  === Q30 Ctor Override Trap ===
  Child x=0
  ```
