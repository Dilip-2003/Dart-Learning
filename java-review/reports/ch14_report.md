# Chapter 14 Review Report — `chapter_14_encapsulation_data_hiding_and_invariants.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `Chapter14Verify.java` (`Temperature`, `StudentReport` with `List.copyOf`, `record ScoreCard` with compact ctor) compiled cleanly with `javac 21.0.13.1`. Fragment blocks labeled explicitly. |
| 2 | Output | PASS | Verified `kelvin=300.0`, `scores=[90, 95], tags=[Java]`, `record scores=[80, 85]`. |
| 3 | Claims | PASS | Removed `zero protection`, `never`, `always`, excess `!`; clarified `List.copyOf` rejects `null` elements. |
| 4 | Attribution | PASS | Compile-time `private` checks attributed properly; `record` shallow immutability explained accurately. |
| 5 | Consistency | PASS | Added explicit `"double is simplified for teaching — use BigDecimal for real money (see Ch 02)"` note; explained `deposit()` throw vs `withdraw()` `false` convention. |
| 6 | Forward references | PASS | Added `(see Ch 02)`, `(see Ch 27)`, `(see Ch 30)`. |
| 7 | Hygiene | PASS | **Fixed wrong `<title>`** (was Chapter 06!); added `List.copyOf`, 5-step immutable class preview, & shallow `record` + compact ctor; 1/1 SVG with `viewBox`; 1/1 table in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s; added `14.6 Quick Revision`. |
| 8 | Version | PASS | `List.copyOf` (Java 10+) and `record` (Java 16+) noted cleanly. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 06: 1D Arrays & Linear RAM Internals` | `Chapter 14: Encapsulation, Data Hiding & Invariants` | Fix wrong title | reasoned |
| Sec 14.1 | `double` balance without note; unexplained `throw` vs `return false` | Added `BigDecimal` teaching note + error-handling convention note | Consistency with Ch 02 | reasoned |
| Sec 14.3 | Missing `List.copyOf`, immutable preview, & shallow `record` compact ctor | Added `List.copyOf`, 5-step immutable preview `(see Ch 27)`, `ScoreCard` record compact ctor | Chapter 14 fix requirement | compiled & run |
| Sec 14.6 (new) | Missing Quick Revision box | Added `14.6 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch14/Chapter14Verify.java` → exit `0`:
```text
kelvin=300.0
scores=[90, 95], tags=[Java]
record scores=[80, 85]
```

## 4. Snippets NOT Compiled

- `BrokenAccount`, `NaiveAccount`, `EncapsulatedBankAccount` fragments (standard Java syntax; `BigDecimal` version already verified in Ch 10).
