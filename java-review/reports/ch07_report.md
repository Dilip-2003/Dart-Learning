# Chapter 07 Review Report — `chapter_07_2d_jagged_3d_arrays_and_matrix_problems.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All Chapter 07 methods + shallow `clone()` + `Arrays.fill` traps compiled & executed via `Chapter07Verify.java`. Method blocks labeled `Method Fragment`. |
| 2 | Output | PASS | All outputs verified (`Row 0..2`, `Col 0..2`, `diag: 25`, `spiral: 1 2 3 6 9 8 7 4 5`, `rectT`, `sqT`, shallow `clone()` `[[99, 2], [3, 4]]`, `Arrays.fill` `[[0, 7, 0], [0, 7, 0]]`). |
| 3 | Claims | PASS | **Fixed spiral dry-run trace bug:** Ring 2 `right` became `0`, so `left <= right` is `1 <= 0` (false), not `1 <= 1`. Removed `Always` / `ultra-fast` / excess `!`. |
| 4 | Attribution | PASS | Tagged CPU cache-line note in Q6 as `Advanced / optional`. |
| 5 | Consistency | PASS | Consistent with Ch 12 (shallow copy / object headers) and Ch 26 (`Object.toString()`). |
| 6 | Forward references | PASS | Added `(see Ch 12)` and `(see Ch 26)`. |
| 7 | Hygiene | PASS | `<title>` matches Chapter 07; added **P1: Row & Column Sums** (matching plan); added shallow `clone()` & `Arrays.fill` traps; 2/2 SVGs with `viewBox`; 1/1 table wrapped in `.table-scroll`; 0 banned phrases; added `7.5 Quick Revision`. |
| 8 | Version | PASS | No version-specific JEP issues. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| Sec 7.2 | Missing shallow `clone()` & `Arrays.fill` shared-row traps | Added callout box with verified behaviors & forward links `(see Ch 12, Ch 26)` | Chapter 07 fix requirement | compiled & run |
| Sec 7.3 | Missing Row & Column Sums problem | Added **P1: Row-Wise & Column-Wise Sums** in 6-step format; renumbered P2–P4 | Match curriculum plan | compiled & run |
| Spiral dry run (M3) | `Left guard 1 <= 1 has r = 1 >= 2 false` | `Right loop skips and decrements right to 0 ... Left guard (1 <= 0) is false` | Fix real trace bug | reasoned + compiled |
| Code bars | Unlabeled method fragments | Labeled `Method Fragment` | Rule 1 | compiled & run |
| Q4, Q6 | `Always use...`, `ultra-fast L1 cache` | Calmed wording, tagged `Advanced / optional`, added `(see Ch 26)` | Rules 2, 6, 7, 10 | reasoned |
| Sec 7.5 (new) | Missing Quick Revision box | Added `7.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch07/Chapter07Verify.java` → exit `0`:
```text
Row 0 sum = 6
Row 1 sum = 15
Row 2 sum = 24
Col 0 sum = 12
Col 1 sum = 15
Col 2 sum = 18
diag: 25 / 25
spiral: 1 2 3 6 9 8 7 4 5 
rectT: [[1, 4], [2, 5], [3, 6]]
sqT: [[1, 4, 7], [2, 5, 8], [3, 6, 9]]
orig after shallow[0][0]=99: [[99, 2], [3, 4]]
shared-row fill: [[0, 7, 0], [0, 7, 0]]
```

## 4. Snippets NOT Compiled

- `JaggedAnd3DDemo.java` was not extracted separately in `ch07/` (verified visually: standard 2D/3D array syntax matching `Arrays.deepToString`).
