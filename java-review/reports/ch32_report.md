# Chapter 32 Review Report

- **File:** `java/chapter_32_queues_arraydeque_and_priorityqueue.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Verified `ArrayDeque` empty/null behavior and `PriorityQueue` min/max heaps in `java-review/snippets/ch32/Chapter32Verify.java`. |
| 2 | Output | PASS | Verified stdout matches comments (`null`, `NoSuchElementException`, `NullPointerException`, `[10, 20, 50, 30, 40]`, `[10, 20, 30, 40, 50]`, `50`). |
| 3 | Claims | PASS | Calm wording; accurately notes `remove(Object)` is `O(n)` and iteration is not sorted. |
| 4 | Attribution | PASS | Standard `java.util` collection contracts. |
| 5 | Consistency | PASS | Consistent with Ch 21/30 (`ArrayDeque` over `Stack`) and Ch 33 (`Integer.compare`). |
| 6 | Forward references | PASS | Added `(see Ch 33)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 1 `.table-scroll` table, 5 4-part `.q-card`s matching plan, `32.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Standard JDK collections verified on JDK 21. |
