# Chapter 33 Review Report

- **File:** `java/chapter_33_comparable_vs_comparator_sorting.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Verified `a - b` overflow, `comparing().thenComparing()`, and `TreeSet` vs `HashSet` in `java-review/snippets/ch33/Chapter33Verify.java`. |
| 2 | Output | PASS | Verified stdout matches comments (`2147483647`, `-1`, `[2:Eng:110, 3:Eng:90, 1:HR:70]`, `HashSet size=2`, `TreeSet size=1`). |
| 3 | Claims | PASS | Calm wording; accurately notes `compareTo == 0` governs `TreeSet`/`TreeMap`. |
| 4 | Attribution | PASS | Standard `java.lang` / `java.util` contracts. |
| 5 | Consistency | PASS | Consistent with Ch 24 (boxing), Ch 26 (`equals`/`hashCode`), Ch 32 (`PriorityQueue`). |
| 6 | Forward references | PASS | Added `(see Ch 24)`, `(see Ch 34)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 1 SVG (`viewBox`) matching plan, 1 `.table-scroll` table, 5 4-part `.q-card`s matching plan, `33.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Java 8+ `Comparator.comparing` verified on JDK 21. |
