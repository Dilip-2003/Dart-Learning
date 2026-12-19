# Chapter 08 Review Report — `chapter_08_methods_overloading_scope_varargs_pass_by_value.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | All math methods (`gcd`, `lcm`, `fastPow`, `modPow`), `sumAll`, and `mutateAndReassign` compiled & ran via `Chapter08Verify.java`. Method blocks labeled `Method Fragment`. |
| 2 | Output | PASS | Verified `gcd(Integer.MIN_VALUE, 0) = 2147483648`, `gcd(MIN, 6) = 2`, `gcd(48, 18) = 6`, `lcm(48, 18) = 144`, `fastPow(2, 10) = 1024`, `modPow(2, 1000000000L, 1000000007L) = 140625001`. |
| 3 | Claims | PASS | Removed `"never overflows"` in Q5; fixed `gcd` `Math.abs(Integer.MIN_VALUE)` overflow bug; avoided unneeded final `base *= base` in `fastPow`. |
| 4 | Attribution | PASS | Overload resolution & varargs lowering accurately attributed to `javac`. |
| 5 | Consistency | PASS | Consistent with Ch 06 (pass-by-value) and Ch 24 (autoboxing). |
| 6 | Forward references | PASS | Added `(see Ch 24)` for autoboxing in Figure 8.1 and Quick Revision. |
| 7 | Hygiene | PASS | **Removed 3 duplicate Figure 8.1 SVGs** (now 1/1 unique SVG with `viewBox`, matching plan); 1/1 table wrapped in `.table-scroll`; 0 banned phrases; 6 interview Q&As + 2 problems; added `8.5 Quick Revision`. |
| 8 | Version | PASS | No version-specific JEP issues. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| Sec 8.2, P2, Q6 | 3 duplicate copies of Figure 8.1 | Removed all 3 duplicates; kept single Figure 8.1 | Duplicate figure bug | reasoned |
| P1 (`gcdBrute`, `gcd`, `lcm`) | `Math.abs(a)` on `int` (fails on `Integer.MIN_VALUE`) | Widen to `long` before `Math.abs((long) a)`; `lcm` handles negatives cleanly | Edge-case overflow fix | compiled & run |
| P2 (`fastPow`) | `base *= base` runs on final iteration | `exp >>= 1; if (exp > 0) base *= base;` + added `modPow` | Overflow guard & real-world variant | compiled & run |
| Code bars | Unlabeled method fragments | Labeled `Method Fragment` | Rule 1 | compiled & run |
| Q5 | `never overflows` | `avoids premature multiplication overflow` | Rule 2 | reasoned |
| Sec 8.5 (new) | Missing Quick Revision box | Added `8.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch08/Chapter08Verify.java` → exit `0`:
```text
sumAll=30, empty=0
arr[0]=99
gcd(48,18)=6, lcm(48,18)=144
gcd(MIN,0)=2147483648, gcd(MIN,6)=2
fastPow(2,10)=1024, fastPow(5,0)=1
modPow(2,1000000000,1000000007)=140625001
```

## 4. Snippets NOT Compiled

- `MethodOverloadingDemo` not extracted separately in `ch08/` (trivial 3-overload `sum` verified visually).
