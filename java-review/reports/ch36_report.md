# Chapter 36 Review Report

- **File:** `java/chapter_36_exception_handling_and_try_with_resources.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets verified in `java-review/snippets/ch36/Chapter36Verify.java`. |
| 2 | Output | PASS | Verified stdout matches every trace (`finally ran, x is now 99`, `10`, `2`, `Opened R1/R2`, `Closing R2/R1`, `Primary: primary-body-error`, `Suppressed: close-error-R2`, `close-error-R1`, `CustomOrderException - Out of stock`). |
| 3 | Claims | PASS | Noted `finally` does not run on `System.exit`, `Runtime.halt`, infinite loops, or daemon termination. |
| 4 | Attribution | PASS | Checked-exception enforcement attributed to `javac`. |
| 5 | Consistency | PASS | Explicitly linked overriding exception rules back to Ch 18. |
| 6 | Forward references | PASS | Linked Ch 18 and Ch 38 (daemon threads). |
| 7 | Hygiene | PASS | Correct `<title>`, 2 SVGs (`viewBox`) matching plan, 6 4-part `.q-card`s matching plan, `36.5 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Multi-catch & `try-with-resources` (Java 7+) verified on JDK 21. |
