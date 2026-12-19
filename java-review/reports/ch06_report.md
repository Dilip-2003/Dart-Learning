# Chapter 06 Review Report — `chapter_06_1d_arrays_ram_internals_and_interview_problems.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All Chapter 06 algorithms compiled & executed via `Chapter06Verify.java` (`javac 21.0.13.1`). All standalone method blocks explicitly labeled `Method Fragment`. |
| 2 | Output | PASS | **Real bug reproduced & fixed:** Old `secondLargest` threw `No distinct 2nd max` on `[Integer.MIN_VALUE, 5]`. Fixed with `hasFirst` + `hasSecond`; verified on `[MIN,5]`, `[5,MIN]`, `[10,10,5,8]`, `[-5,-2,-9]`, `[MIN,MIN]`. All other outputs verified. |
| 3 | Claims | PASS | Fixed `"4x fewer writes"` → `"about 2x fewer array writes (<= n vs. 2n)"`; softened `"always live on the Heap"` → `"conceptually on the Heap (escape analysis may avoid allocation)"`; removed `"guaranteed TLE"`, `"Never write"`, `"eliminates this bug completely"`. |
| 4 | Attribution | PASS | Dual-Pivot Quicksort worst-case `O(n²)` caveat added to `Arrays.sort(int[])`; `boolean[]` size & cache-line details tagged `Advanced / optional` (HotSpot vs JVM spec). |
| 5 | Consistency | PASS | Consistent with Ch 12 (array header / compressed oops), Ch 37 (GC). |
| 6 | Forward references | PASS | Added `(see Ch 12)` and `(see Ch 37)`. |
| 7 | Hygiene | PASS | `<title>` matches Chapter 06; 2/2 SVGs with `viewBox` (matches plan); 1/1 table wrapped in `.table-scroll`; 0 banned phrases; 6 interview Q&As + 5 problems; added `6.5 Quick Revision`. |
| 8 | Version | PASS | No version-specific JEP issues. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| Sec 6.2 (L730–768) | `"only local ... lives on Heap"`, `Base + Size * i` without header note | Escape-analysis caveat, simplified address formula note, `Advanced / optional` tag, `(see Ch 12)` | Spec vs HotSpot accuracy | reasoned |
| P1 (L825) | `"4x fewer writes"` | `"about 2x fewer array writes (<= n vs. 2n)"` | Arithmetic accuracy | reasoned |
| P2 (L867–899) | Buggy `secondLargest` fails on `[MIN, 5]`; missing `O(n²)` worst-case caveat | Fixed using `hasFirst` + `hasSecond`; updated dry run; added Dual-Pivot Quicksort worst-case caveat | Real algorithm bug reproduced & fixed | compiled & run |
| P1–P5 code bars | Unlabeled method fragments | Labeled `Method Fragment` | Rule 1 | compiled & run |
| Q1, Q2 | Missing header caveat, `"Heap!"` | Simplified address model caveat, escape-analysis caveat, `(see Ch 12)` / `(see Ch 37)` | Rules 2 & 6 | reasoned |
| Sec 6.5 (new) | Missing Quick Revision box | Added `6.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch06/Chapter06Verify.java` → exit `0`:
```text
passByValue: [99, 2]
rev: [5, 4, 3, 2, 1] / [5, 4, 3, 2, 1]
buggy threw: No distinct 2nd max
fixed [MIN,5]: -2147483648
fixed [5,MIN]: -2147483648
fixed [10,10,5,8]: 8
fixed [-5,-2,-9]: -5
fixed [MIN,MIN]: threw: No distinct 2nd max
rot: [3, 4, 5, 1, 2] / [3, 4, 5, 1, 2]
range [1..3]=18, [0..2]=12
bs 21=3, 10=-1
overflow (low+high)/2=-397483648, safe=1750000000
```

## 4. Snippets NOT Compiled

- None (all methods verified via `Chapter06Verify.java`).
