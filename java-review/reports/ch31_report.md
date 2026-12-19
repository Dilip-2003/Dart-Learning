# Chapter 31 Review Report

- **File:** `java/chapter_31_sets_maps_and_hashmap_internals.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Verified `MutableKey`, spreading formula, and `LruCache` (`LinkedHashMap`) in `java-review/snippets/ch31/Chapter31Verify.java`. |
| 2 | Output | PASS | Stdout matches comments (`Record-1`, `null`, `null`, `2301506`/`2301537`/`1`, `[A, C]`). |
| 3 | Claims | PASS | Labeled `HashMap` thresholds (`0.75`, `2x`, treeify `8` with cap `>= 64`, untreeify `6`) as OpenJDK implementation details; accurately stated `ConcurrentHashMap` is CAS + per-bin `synchronized` (not lock-free). |
| 4 | Attribution | PASS | API contract vs OpenJDK internals separated clearly. |
| 5 | Consistency | PASS | Consistent with Ch 26 (`equals`/`hashCode`), Ch 27 (immutable keys), Ch 28 (`String`). |
| 6 | Forward references | PASS | Added `(see Ch 27)`, `(see Ch 28)`, `(see Ch 33)`, `(see Ch 40)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 1 `.table-scroll` table, 6 4-part `.q-card`s matching plan, `31.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | JDK 8–21 `ConcurrentHashMap` and `HashMap` treeification stated accurately. |
