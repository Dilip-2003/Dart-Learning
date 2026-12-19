# Chapter 22 Review Report

- **File:** `java/chapter_22_solid_principles_in_java.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All SRP, OCP, LSP, ISP, and DIP snippets verified in `java-review/snippets/ch22/Chapter22Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Every output comment matches real `java Chapter22Verify` stdout (`850.0`, `800.0`, `SquareBad` → `16`, `RectGood=20`, `SquareGood=16`, `RobotGood`, `HumanWorker`, `UnsupportedOperationException`, `Email`, `SMS`). |
| 3 | Claims | PASS | Removed `!`, softened `"NEVER"` / `"never"`, added pragmatic `"When not to apply"` note for each of the 5 principles. |
| 4 | Attribution | PASS | Design-level rules; no misattributed `javac`/JVM behavior. |
| 5 | Consistency | PASS | Consistent with Ch 02 (`BigDecimal` teaching note for `double`), Ch 18 (substitutability), Ch 23 (Strategy/Factory). |
| 6 | Forward references | PASS | Added `(see Ch 02)`, `(see Ch 28)`, `(see Ch 30)`, `(see Ch 33)`, `(see Ch 36)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), kept 1 SVG (`viewBox`), standardized 6 Q&As to 4-part format, added `22.6 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | No version-specific/JEP claims. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 22: SOLID Principles in Java` | Wrong copied title | HTML check |
| `22.1` | No `BigDecimal` note, no "when not to apply" | Added `BigDecimal` teaching note + `"When not to apply SRP"` | Review checklist & Ch 02 consistency | Compiled & run |
| `22.2` | Only 1 `DiscountPolicy`, `!`, `NEVER`, no `BigDecimal` note | Added `FestiveDiscount`, `BigDecimal` note, `"When not to apply OCP"`, calm wording | Review checklist | Compiled & run |
| `22.3` | Prose-only LSP, `!` | Added `LSP_BadVsGood` (`RectBad`/`SquareBad` → `16` vs `Shape`/`RectGood`/`SquareGood`) + `"When not to apply"` | Review checklist | Compiled & run |
| `22.4` | Prose-only ISP, single `EmailSender`, `!`, `"never"` | Added `ISP_BadVsGood`, `SmsSender`, `"When not to apply"` for ISP & DIP, calm wording | Review checklist | Compiled & run |
| `22.5` (Q1–Q6) | Mixed labels, `!` | Standardized 4-part labels, forward refs | Standard compliance | Reasoned |
| `22.6` | Missing | Added `22.6 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch22/Chapter22Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === SRP ===
  Saved invoice: 100.0
  PDF total: 100.0
  === OCP ===
  Student: 850.0
  Festive: 800.0
  === LSP ===
  SquareBad area (expected 20): 16
  RectGood=20, SquareGood=16
  === ISP ===
  Robot working
  Human eating
  Caught: UnsupportedOperationException
  === DIP ===
  Email: Order placed
  SMS: OTP 1234
  ```

## Snippets NOT Compiled

- None.
