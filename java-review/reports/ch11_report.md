# Chapter 11 Review Report — `chapter_11_constructors_this_keyword_and_chaining.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2`
- **`verify_chapter.py`:** Not present in repository; equivalent regex/HTML checks run via PowerShell.
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `Chapter11Verify.java` (constructor chaining + instance initializer + copy constructor + overridable-in-constructor trap) compiled cleanly with `javac 21.0.13.1`. |
| 2 | Output | PASS | Verified `instance-init` runs **once** (not during `this(...)`), reverse print order `1. 2-arg finished` → `2. No-arg finished`, copy constructor output, and `Child msg = null` trap. |
| 3 | Claims | PASS | **Real init-order bug fixed:** field initializers and instance blocks run only in constructors invoking `super(...)`, NOT in constructors delegating via `this(...)`. |
| 4 | Attribution | PASS | `javac` synthesis & chaining rules separated clearly from JVM runtime dispatch. |
| 5 | Consistency | PASS | Consistent with Ch 12 (copy constructor), Ch 16 (`super(...)`), Ch 18 (overriding), Ch 36 (`Error`/`Exception`). |
| 6 | Forward references | PASS | Added `(see Ch 12)`, `(see Ch 16)`, `(see Ch 18)`, `(see Ch 30)`, `(see Ch 36)`, `(see Ch 37)`. |
| 7 | Hygiene | PASS | **Fixed wrong `<title>`** (was Chapter 06!); moved `11.4 OOM vs StackOverflow` to Appendix `11.5`; added copy-constructor intro & overridable-in-constructor trap; 1/1 SVG with `viewBox`; 1/1 table in `.table-scroll`; 0 banned phrases; 6/6 `.q-card`s; added `11.6 Quick Revision`. |
| 8 | Version | PASS | **JEP 513** (Flexible Constructor Bodies, final in **Java 25**, `https://openjdk.org/jeps/513`) cited via `search_web`; noted *not runtime-verified on installed JDK 21*. |

## 2. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` (L6) | `Chapter 06: 1D Arrays & Linear RAM Internals` | `Chapter 11: Constructors, this Keyword & Chaining` | Fix wrong title | reasoned |
| Sec 11.1 | Init order claimed field/instance initializers run after `this(...)` too | Split clearly: only after `super(...)`, NOT in delegating `this(...)` constructors | Real technical bug fix | compiled & run |
| Sec 11.3 | Missing copy-constructor & overridable-in-constructor trap | Added callout box with both patterns/traps & forward links | Chapter 11 fix requirement | compiled & run |
| Sec 11.4 | Misplaced before Q&As | Moved to `11.5 Appendix: OOM vs StackOverflow` after Q&As (anchor ID preserved) | Better chapter flow | reasoned |
| Q4 | Vague `"Java 22+ Note"` | Cited **JEP 513** (Java 25 final) + accurate `this(...)`-first rationale + *not runtime-verified* note | Rule 8 & accuracy | `search_web` (`openjdk.org/jeps/513`) |
| Sec 11.6 (new) | Missing Quick Revision box | Added `11.6 Quick Revision` + sidebar link | Rule 10 | reasoned |

## 3. Snippets Compiled & Run

- `java-review/snippets/ch11/Chapter11Verify.java` → exit `0`:
```text
instance-init
1. 2-arg finished
2. No-arg finished
--- copy ---
instance-init
1. 2-arg finished
Unnamed #0
--- overridable-in-ctor trap ---
Child msg = null
```

## 4. Snippets NOT Compiled

- Java 25 Flexible Constructor Bodies (**JEP 513**) — cannot be compiled/run on installed JDK `21.0.13.1`.
