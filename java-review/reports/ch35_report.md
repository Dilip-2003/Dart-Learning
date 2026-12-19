# Chapter 35 Review Report

- **File:** `java/chapter_35_stream_api_optional_and_parallel_streams.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets verified in `java-review/snippets/ch35/Chapter35Verify.java`. |
| 2 | Output | PASS | Verified stdout matches every trace (`Before terminal op`, `filter 1/2`, `map 2`, `filter 3/4`, `map 4`, `[20, 40]`, reuse `IllegalStateException`, `toMap` `IllegalStateException`, `fallback evaluated (orElse)` only). |
| 3 | Claims | PASS | Did NOT call parallel streams "faster"; listed real pitfalls (shared mutable state, small data overhead, blocking I/O on `commonPool`). |
| 4 | Attribution | PASS | Java 16+ `Stream.toList()` and `ForkJoinPool.commonPool()` stated accurately. |
| 5 | Consistency | PASS | Consistent with Ch 34 and Ch 41. |
| 6 | Forward references | PASS | Added `(see Ch 41)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 6 4-part `.q-card`s matching plan, `35.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | `Stream.toList()` (Java 16+) verified on JDK 21. |
