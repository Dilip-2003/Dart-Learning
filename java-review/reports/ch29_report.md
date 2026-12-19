# Chapter 29 Review Report

- **File:** `java/chapter_29_generics_type_erasure_and_wildcards.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Compiled and ran `Chapter29Verify.java` (`javac -Xlint:unchecked`), inspected `StringBox.class` bridge method via `javap -p`, and ran `UncheckedDemo.java` to confirm exact warning + `ClassCastException`. |
| 2 | Output | PASS | Verified stdout matches comments (`Same runtime class? true`, `StringBox.set: Hello`, `ArrayStoreException`, `sum=6.0`, `sum=4.0`, `[10, 20]`). |
| 3 | Claims | PASS | Separated compile-time erasure from runtime reified arrays; no unverified absolutes. |
| 4 | Attribution | PASS | Type erasure and synthetic bridge methods attributed to `javac` (proven via `javap -p`). |
| 5 | Consistency | PASS | Consistent with Ch 24 (wrappers), Ch 30–33 (`List`, `Comparable`), Ch 34 (`Supplier`). |
| 6 | Forward references | PASS | Added `(see Ch 24)`, `(see Ch 33)`, `(see Ch 34)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 6 4-part `.q-card`s matching plan, `29.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Standard Java 5+ generics verified on JDK 21. |

## Snippets Compiled & Run

- `java-review/snippets/ch29/Chapter29Verify.java` + `javap -p StringBox.class`:
  - Confirmed bridge method `void set(java.lang.Object);` alongside `void set(java.lang.String);`.
- `java-review/snippets/ch29/UncheckedDemo.java`:
  - `warning: [unchecked] unchecked cast`
  - Runtime: `ClassCastException: class [Ljava.lang.Object; cannot be cast to class [Ljava.lang.String;`
