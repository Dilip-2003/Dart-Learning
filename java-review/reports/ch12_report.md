# Chapter 12 Review Report — `chapter_12_object_memory_layout_and_pass_by_value_copy.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `Chapter12Verify.java` (`swapRefs`, `rename`, deep copy constructor) compiled cleanly with `javac 21.0.13.1`. Fragment blocks labeled explicitly. |
| 2 | Output | PASS | Verified `after swapRefs: s1=Aarav, s2=Diya`, `after rename: s1=Riya`, `deep city=Delhi, marks[0]=90, tags=[Java]`. |
| 3 | Claims | PASS | Tagged HotSpot layout as `Advanced / optional` (implementation detail, not spec guarantee); softened `100% isolated!`, `100% safe`, `always`, `never affects`, `zero safety benefit`. |
| 4 | Attribution | PASS | Classic 12B HotSpot header vs Compact Object Headers attributed accurately to HotSpot. |
| 5 | Consistency | PASS | Consistent with Ch 06, Ch 10, Ch 11 (copy constructor), Ch 26 (`Cloneable`), Ch 28 (`String`), Ch 30 (`ArrayList`). |
| 6 | Forward references | PASS | Added `(see Ch 26)`, `(see Ch 28)`, `(see Ch 30)`, `(see Ch 37)`. |
| 7 | Hygiene | PASS | **Fixed wrong `<title>`** (was Chapter 06!); formatted item `3. Why 8-Byte Alignment...` cleanly as a matching `.mini-card` heading; 2/2 SVGs with `viewBox` (matches plan); 1/1 table in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s; added `12.5 Quick Revision`. |
| 8 | Version | PASS | **JEP 450** (experimental in Java 24, `https://openjdk.org/jeps/450`) and **JEP 519** (product feature in Java 25, `https://openjdk.org/jeps/519`) cited via `search_web`; noted *not runtime-verified on JDK 21*. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 06: 1D Arrays & Linear RAM Internals` | `Chapter 12: Object Memory Layout & Pass-by-Value Copy` | Fix wrong title | reasoned |
| Sec 12.1 | Un-tagged HotSpot layout; `"3. Why 8-Byte..."` in `.box.how` | Tagged `Advanced / optional`; matched `.mini-card` `<h4>`; added **JEP 450 / JEP 519** Compact Object Headers box | Rules 2, 7, 8, 10 | `search_web` (`openjdk.org/jeps/450,519`) |
| Sec 12.2–12.3 | Unlabeled fragments; missing forward refs; hype words | Labeled `Method/Constructor Fragment`; added `(see Ch 26/28/30/37)`; calmed wording | Rules 1, 5, 6, 7 | compiled & run |
| Sec 12.5 (new) | Missing Quick Revision box | Added `12.5 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch12/Chapter12Verify.java` → exit `0`:
```text
after swapRefs: s1=Aarav, s2=Diya
after rename: s1=Riya
deep city=Delhi, marks[0]=90, tags=[Java]
```

## 4. Snippets NOT Compiled

- Java 24/25 `-XX:+UseCompactObjectHeaders` (JEP 450 / JEP 519) — not supported on installed JDK `21.0.13.1`.
