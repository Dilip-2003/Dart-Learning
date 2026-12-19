# Chapter 37 Review Report

- **File:** `java/chapter_37_jvm_memory_architecture_and_garbage_collection.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Verified `WeakRefDemo` in `java-review/snippets/ch37/Chapter37Verify.java`. |
| 2 | Output | PASS | Explicitly warned that `WeakReference.get()` after `System.gc()` is NOT guaranteed (printed `false` in our run). |
| 3 | Claims | PASS | Separated JVM spec areas from HotSpot generations/Metaspace; stated `System.gc()` is only a hint; qualified G1 default to server-class ergonomics (`>= 2` CPUs, `>= 1792 MB` RAM). |
| 4 | Attribution | PASS | Spec vs HotSpot cleanly separated. |
| 5 | Consistency | PASS | Consistent with Ch 10 & Ch 13 (`static` fields on Heap, metadata in Metaspace) and Ch 28 (SCP on Heap). |
| 6 | Forward references | PASS | Linked Ch 10, Ch 13, Ch 25, Ch 28, Ch 39. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 1 `.table-scroll` table, 6 4-part `.q-card`s matching plan, `37.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Cited JEP 248 (Java 9 G1 default: `https://openjdk.org/jeps/248`) and HotSpot server-class thresholds (verified via `search_web`, not raw HTML fetch). |
