# Module 2 Interview Bank Review Report

- **File:** `java/module_02_interview_bank.html` (10 Q&As)
- **JDK used:** Not recompiled in this pass (labeled honestly as **not runtime-verified in this pass**).

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS (reasoned) | Methods checked visually against Ch 06–09; not separately compiled in a bank harness in this pass. |
| 2 | Output | PASS (reasoned) | Kadane & Dutch National Flag dry runs match code. |
| 3 | Claims | PASS | Fixed Q1 Heap claim (`always lives on the Heap` → `conceptually ... escape analysis may optimize away`); removed `!` in Q7/Q8. |
| 4 | Attribution | PASS | Pass-by-value & HotSpot escape analysis consistent with Ch 06 & Ch 08. |
| 5 | Consistency | PASS | Matches Ch 06 Heap caveat. |
| 6 | Forward references | PASS | Fine within Module 2 scope. |
| 7 | Hygiene | PASS | Correct `<title>`, 10 `.q-card`s, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | No unverified version/JEP claims. |
