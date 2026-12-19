# Chapter 30 Review Report

- **File:** `java/chapter_30_collections_hierarchy_iterators_and_lists.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets verified in `java-review/snippets/ch30/Chapter30Verify.java`. |
| 2 | Output | PASS | Verified stdout matches comments (CME on removing `"A"`, NO CME on removing `"B"`, safe `Iterator.remove()`, `CopyOnWriteArrayList` snapshot `[A, B, C]` vs `[A, B, C, D]`). |
| 3 | Claims | PASS | Clearly stated `ArrayList` ~1.5x growth is an OpenJDK detail and CME fail-fast is best-effort, not guaranteed. |
| 4 | Attribution | PASS | API contract vs OpenJDK implementation cleanly separated. |
| 5 | Consistency | PASS | Consistent with Ch 21 (`Stack extends Vector`) and Ch 32 (`ArrayDeque`). |
| 6 | Forward references | PASS | Added `(see Ch 31)`, `(see Ch 32)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 6 4-part `.q-card`s matching plan, `30.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | `List.of` (Java 9+) verified on JDK 21. |
