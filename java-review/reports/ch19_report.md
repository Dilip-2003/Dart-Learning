# Chapter 19 Review Report

- **File:** `java/chapter_19_abstraction_and_abstract_classes.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Compiled and ran `PaymentTemplate.java` (both `UpiPayment` and anonymous `new Payment(750) { @Override protected void pay() ... }`). Compiled `PaymentErrDemo.java` to confirm exact original Q1 compile failure. |
| 2 | Output | PASS | `Paid INR 750.0 via UPI`, `Receipt generated for INR 750.0`, `Anonymous payment of INR 750.0`, `Receipt generated for INR 750.0` match real stdout. |
| 3 | Claims | PASS | Removed `!`, softened `"guaranteeing"` → `"ensuring"`, added `BigDecimal` teaching note for `double amount`. |
| 4 | Attribution | PASS | Compile-time checks attributed to `javac`; runtime override dispatch to JVM. |
| 5 | Consistency | PASS | Consistent with Ch 02 (`BigDecimal`), Ch 13 (`static main` vs JEP 512), Ch 18 (overriding visibility). |
| 6 | Forward references | PASS | Added `(see Ch 02)`, `(see Ch 13)`, `(see Ch 20)`, `(see Ch 25)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), renamed code bar `PaymentTemplate.java` → `Payment.java` with `main`, kept 1 SVG (`viewBox`) and 2 `.table-scroll` tables, standardized 6 Q&As to 4-part format, added `19.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | Linked to Ch 13 for Java 25 JEP 512 nuance on instance `main`. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 19: Abstraction &amp; Abstract Classes` | Wrong copied title | HTML check |
| `19.2` | `PaymentTemplate.java` (no `main`), no `BigDecimal` note, `!` | Renamed `Payment.java`, added `main`, `BigDecimal` note, calm wording | Code bar match, runnable, consistency | Compiled & run |
| `19.4` Q1 | `new Payment(750) { void pay() {} }` | `new Payment(750) { @Override protected void pay() {} }` + exact error note | **Confirmed compile bug** | Compiled (`PaymentErrDemo.java` fails; `PaymentTemplate.java` passes) |
| `19.4` Q1–Q6 | Mixed labels, `!`, unqualified Q6 `main` | Standardized 4-part labels, calm tone, Ch 13/JEP 512 note | Standard compliance | Reasoned |
| `19.5` | Missing | Added `19.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

1. `java-review/snippets/ch19/PaymentTemplate.java` (`javac` exit `0`, `java Payment` stdout):
   ```
   Paid INR 750.0 via UPI
   Receipt generated for INR 750.0
   Anonymous payment of INR 750.0
   Receipt generated for INR 750.0
   ```
2. `java-review/snippets/ch19/PaymentErrDemo.java` (negative test verifying original Q1 bug):
   ```
   PaymentErrDemo.java:7: error: pay() in <anonymous PaymentErrDemo$1> cannot override pay() in PaymentErr
           PaymentErr p = new PaymentErr() { void pay() {} };
                                                  ^
     attempting to assign weaker access privileges; was protected
   1 error
   ```

## Snippets NOT Compiled

- None.
