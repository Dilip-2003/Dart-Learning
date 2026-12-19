# Chapter 09 Review Report — `chapter_09_call_stack_and_recursion_mastery.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All Chapter 09 methods (`printDesc`, `printAsc`, `fibRec`, `fibMemo`, `fibIter`, `factRec`, `sumDigits`, `powerRec`, `isPal`) compiled & ran via `Chapter09Verify.java`. Method blocks labeled `Method Fragment`. |
| 2 | Output | PASS | Verified exact outputs including `fibMemo(50) = 12586269025` in **99 calls**, `fib(46) = 1836311903`, `fib(47) = 2971215073`, `fib(92) = 7540113804746346429`, `sumDigits(Integer.MIN_VALUE) = 47`, `powerRec(2, 10) = 1024`, `powerRec(3, 5) = 243`. |
| 3 | Claims | PASS | Removed `"Instant"`, fixed memoized call count (`50` → `99`, i.e., `2n - 1`), calmed Q1/Q6 wording, qualified `"Mastery"` → `"Fundamentals"`. |
| 4 | Attribution | PASS | HotSpot lack of general Tail-Call Optimization noted accurately in Q4. |
| 5 | Consistency | PASS | Made `fibRec`, `fibMemo`, and `fibIter` all return `long`; noted `int` overflow at `n = 47` and `long` limit at `n = 92`. |
| 6 | Forward references | PASS | Added `(see Ch 36)` for `Error` / `Exception`. |
| 7 | Hygiene | PASS | Updated `<title>` and H1 to `Recursion Fundamentals`; added `fibMemo` code & **P3: Recursive Power `a^b`**; 2/2 SVGs with `viewBox` (plan asks for 2); 1/1 table wrapped in `.table-scroll`; 0 banned phrases; added `9.5 Quick Revision`. |
| 8 | Version | PASS | No version-specific JEP issues. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` & Hero | `Call Stack & Recursion Mastery` | `Call Stack & Recursion Fundamentals` (explicit note on backtracking scope) | Match actual scope | reasoned |
| Sec 9.2 | `fibRec` returned `int` vs `fibIter` `long`; missing `fibMemo` code; `"Instant (50 calls)"` | Unified `long` return type; added `fibMemo` code; fixed to `99 calls (2n - 1)`; overflow note at `n = 47` / `n = 92`; removed `"Instant"` | Accuracy & banned word | compiled & run |
| P1 (`sumDigits`) | `Math.abs(n)` overflows on `Integer.MIN_VALUE` | Widened to `long` via `sumDigitsPos(Math.abs((long) n))` | Edge-case fix | compiled & run |
| P3 (new) | Missing recursive Power `a^b` | Added **P3: Recursive Power `a^b` (`O(log b)`)** in 6-step format | Match curriculum plan | compiled & run |
| Code bars | Unlabeled method fragments | Labeled `Method Fragment` | Rule 1 | compiled & run |
| Q1, Q6 | Excess `!`, `"Always"` | Calmed wording, added `(see Ch 36)` | Rules 2, 6, 7 | reasoned |
| Sec 9.5 (new) | Missing Quick Revision box | Added `9.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch09/Chapter09Verify.java` → exit `0`:
```text
desc: 5 4 3 2 1 
asc: 1 2 3 4 5 
fibRec(4)=3, fibRec(46)=1836311903, fibIter(47)=2971215073
fibMemo(50)=12586269025, calls=99
fibIter(50)=12586269025, fibIter(92)=7540113804746346429
factRec(5)=120, sumDigits(452)=11, sumDigits(MIN)=47
powerRec(2,10)=1024, powerRec(3,5)=243
isPal: madam=true, race=false, empty=true
```

## 4. Snippets NOT Compiled

- None (all methods verified via `Chapter09Verify.java`).
