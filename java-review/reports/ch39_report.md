# Chapter 39 Review Report

- **File:** `java/chapter_39_synchronization_volatile_jmm_and_wait_notify.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Verified race demo, `synchronized`, `IllegalMonitorStateException`, and `SingleSlot` in `java-review/snippets/ch39/Chapter39Verify.java`. |
| 2 | Output | PASS | Race result described honestly as "usually less than 100,000" (`74668` in our run); `syncCount: 100000`; `IllegalMonitorStateException`; `Consumed: 10, 20`. |
| 3 | Claims | PASS | Separated `volatile` visibility/ordering from atomicity; explained 4 Coffman conditions and spurious wakeups. |
| 4 | Attribution | PASS | JMM happens-before rules cited accurately (JLS §17.4). |
| 5 | Consistency | PASS | Consistent with Ch 23 (DCL `volatile`) and Ch 38 (`sleep` vs `wait`). |
| 6 | Forward references | PASS | Added `(see Ch 40)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 6 4-part `.q-card`s matching plan, `39.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Core JMM concurrency verified on JDK 21. |
