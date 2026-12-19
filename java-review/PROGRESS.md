# Java Notes Review & Extension Progress

- **Branch:** `java-notes-review`
- **Source of Truth:** `JAVA_CURRICULUM_PLAN.md` (41 chapters, 6 modules)
- **Installed JDK:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)`
- **`verify_chapter.py`:** Not present in repository (`Test-Path verify_chapter.py` = `False`). Structural HTML/link checks run via script/manual audit instead.
- **Unrelated pre-existing file note:** `java/chapter_05_oop_classes_constructors_this_pass_by_value.html` exists on disk but is unreferenced in `subjects.js` and `JAVA_CURRICULUM_PLAN.md` (not deleted per rules).

| Chapter | Status | Q&A count | Snippets compiled | Snippets not compiled | Notes |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Ch 01 | DONE | 6 | 2 | 0 (1 CLI fragment executed; JDK 25 JEP 512 not runtime-verified) | Fixed Applet removal claim, `Demo.java` title, 4-part Q&As, JEP links, Quick Revision box, tone & absolutes. Report: `java-review/reports/ch01_report.md` |
| Ch 02 | DONE | 6 | 2 | 0 | Fixed `<title>`, `2-Step`→`3-Step`, real `printf("%.20f")` output, JEP 443/456, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch02_report.md` |
| Ch 03 | DONE | 6 | 6 | 0 | Fixed `<title>`, renumbered `2.8`/`2.10`→`3.3`/`3.5`, added Fig 3.2, `char` math, constant narrowing, wrapped fragments, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch03_report.md` |
| Ch 04 | DONE | 6 | 3 | 0 | Fixed heading 4.3 (`javac`), removed `Lecture07`/`Practice PDF`, wrapped `PatternMatchingSwitch21`, cited JEP 441, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch04_report.md` |
| Ch 05 | DONE | 6 | 4 | 0 | Added Fig 5.2, Palindrome & Count Digits (6-step), Constraints, renamed code bars, wrapped LoopsOverview, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch05_report.md` |
| Ch 06 | DONE | 6 | 1 (suite covering all methods) | 0 | Fixed `secondLargest` `[MIN,5]` bug (`hasFirst`), `2x` writes, Heap/escape-analysis caveat, header note, Dual-Pivot worst case, Quick Revision. Report: `java-review/reports/ch06_report.md` |
| Ch 07 | DONE | 6 | 1 (suite covering matrix problems & traps) | 0 (`JaggedAnd3DDemo` not run separately) | Fixed spiral Ring 2 dry run (`1 <= 0`), added Row/Col Sum, shallow `clone()` & `Arrays.fill` traps, Quick Revision. Report: `java-review/reports/ch07_report.md` |
| Ch 08 | DONE | 6 | 1 (suite covering math methods & varargs) | 0 (`MethodOverloadingDemo` not run separately) | Removed 3 duplicate Fig 8.1s, fixed `gcd` `MIN_VALUE` overflow, fixed `fastPow` final square + added `modPow`, Quick Revision. Report: `java-review/reports/ch08_report.md` |
| Ch 09 | DONE | 6 | 1 (suite covering all recursion methods) | 0 | Renamed to Fundamentals, unified `fib*` to `long`, added `fibMemo` (`99` calls for `n=50`) & `powerRec`, fixed `sumDigits(MIN_VALUE)`, Quick Revision. Report: `java-review/reports/ch09_report.md` |
| Ch 10 | DONE | 6 | 3 | 0 (1 fragment labeled) | Fixed `<title>`, Q1 `static` Heap vs Metaspace bug, JEP 358 (14 opt-in/15 default), wrapped `IslandOfIsolation`, added `BankAccount` side-by-side, Quick Revision. Report: `java-review/reports/ch10_report.md` |
| Ch 11 | DONE | 6 | 1 (suite covering chaining, copy & trap) | 0 (JEP 513 not runnable on JDK 21) | Fixed `<title>`, init-order bug (`this(...)`), moved OOM/SOF to Appendix 11.5, cited JEP 513 (Java 25), added copy-ctor & overridable trap, Quick Revision. Report: `java-review/reports/ch11_report.md` |
| Ch 12 | DONE | 6 | 1 (suite covering swap, mutate & deep copy) | 0 (JEP 450/519 not runnable on JDK 21) | Fixed `<title>`, item 3 formatting, tagged `Advanced / optional`, added JEP 450/519 note, forward refs, Quick Revision. Report: `java-review/reports/ch12_report.md` |
| Ch 13 | DONE | 6 | 1 (suite covering folding, init order & final) | 0 (JEP 512 not runnable on JDK 21) | Fixed `<title>`, Q1 JEP 512, added static nested/effectively-final/inheritance init order, Quick Revision. Report: `java-review/reports/ch13_report.md` |
| Ch 14 | DONE | 6 | 1 (suite covering Temperature, List.copyOf, ScoreCard) | 0 (teaching fragments labeled) | Fixed `<title>`, added `BigDecimal` note, error-handling note, `List.copyOf`, 5-step immutable & shallow `record`, Quick Revision. Report: `java-review/reports/ch14_report.md` |
| Ch 15 | DONE | 6 | 2 (+1 neg. test) | 1 (`module-info.java` fragment) | Fixed `<title>`, added runnable 2-pkg example + exact `protected` error, JPMS intro (JEP 261), JEP 409, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch15_report.md` |
| Ch 16 | DONE | 6 | 1 (suite covering all demos & traps) | 0 (JEP 513 prose-only) | Fixed `<title>`, fixed `super(...)` private-field claim, field-hiding warning, added full init order & parent-ctor-override trap, JEP 513, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch16_report.md` |
| Ch 17 | DONE | 6 | 1 (suite covering all demos) | 0 | Fixed `<title>`, **real bug:** Q1 `"String: null"`→`"String"`, wrapped fragments, added `char`/`int`/`long` overload demo, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch17_report.md` |
| Ch 18 | DONE | 6 | 1 (suite covering all demos & traps) | 0 | Fixed `<title>`, added `equals` overload trap, ctor dispatch puzzle (`null` vs `CONST_READY`), JIT devirtualization, `Advanced / optional`, JEP 394/441, Quick Revision. Report: `java-review/reports/ch18_report.md` |
| Ch 19 | DONE | 6 | 1 (+1 neg. test) | 0 | Fixed `<title>`, **confirmed compile bug:** Q1 `void pay()`→`protected void pay()`, added `main` + `BigDecimal` note, 4-part Q&As, Quick Revision. Report: `java-review/reports/ch19_report.md` |
| Ch 20 | DONE | 6 | 1 (suite covering all demos) | 0 | Fixed `<title>`, added constant-interface anti-pattern, `@FunctionalInterface` lambda & `sealed interface` (JEP 409/441), 4-part Q&As, Quick Revision. Report: `java-review/reports/ch20_report.md` |
| Ch 21 | DONE | 6 | 1 (suite covering copy, comp & fragile base class) | 0 | Fixed `<title>`, added Dependency (`USES-A`), `List.copyOf` in `College` (Ch 14 consistency), runnable `InstrumentedHashSet`/`InstrumentedSet` (`6` vs `3`), Quick Revision. Report: `java-review/reports/ch21_report.md` |
| Ch 22 | DONE | 6 | 1 (suite covering S/O/L/I/D) | 0 | Fixed `<title>`, added `FestiveDiscount` (OCP), violating+refactored LSP & ISP code, `When not to apply` per principle, `BigDecimal` note, Quick Revision. Report: `java-review/reports/ch22_report.md` |
| Ch 23 | DONE | 6 | 1 (suite + reflection tests) | 0 | Fixed `<title>`, added Fig 23.1 (2 SVGs), Bill Pugh & Enum reflection tests, `null`-safe Factory, validated Builder, runnable Strategy, Quick Revision. Report: `java-review/reports/ch23_report.md` |
| Module 1 Bank | DONE | 10 | 0 (text/claim audit; excerpts match Ch 01–05) | 0 | Softened Q3 `Always`→`Prefer`, checked Q5 `javac` attribution, 0 banned/LaTeX. Report: `java-review/reports/m1_bank_report.md` |
| Module 2 Bank | DONE | 10 | 0 (text/claim audit) | 0 | Fixed Q1 Heap/escape-analysis caveat (Ch 06 consistency), removed `!` in Q7/Q8, 0 banned/LaTeX. Report: `java-review/reports/m2_bank_report.md` |
| Module 3 Bank | DONE | 30 | 1 (suite covering key tricky snippets) | 0 | Fixed `<title>`, `College` `List.copyOf`, JEP 394/513/519, `BigDecimal` note, `Advanced / optional` tags, verified `Child x=0` trap. Report: `java-review/reports/m3_bank_report.md` |
| Ch 24 | DONE | 6 | 1 (+1 neg. test + javap + cache flag) | 0 | New chapter built, compiled/run with default & `IntegerCache.high=200`, registered in `subjects.js`, 1 SVG, 4 output checks, 6 Q&As, Quick Revision. Report: `java-review/reports/ch24_report.md` |
| Ch 25 | DONE | 5 | 1 (+ javap -p + .class check) | 0 | New chapter built, verified `this$0` & anonymous vs lambda `.class` files, registered in `subjects.js`, 1 SVG, 5 Q&As, Quick Revision. Report: `java-review/reports/ch25_report.md` |
| Ch 26 | DONE | 6 | 1 (suite covering Scanner, HashMap, overload, clone) | 0 | New chapter built, verified Scanner pitfall, `Object`/interfaces JLS §9.2, `equals`/`hashCode`, copy ctor, registered in `subjects.js`. Report: `java-review/reports/ch26_report.md` |
| Ch 27 | DONE | 6 | 1 (suite covering immutable, record, enum) | 0 | New chapter built, verified bidirectional defensive copies, shallow `record`, enum abstract methods & `EnumSet`/`EnumMap`, registered in `subjects.js`. Report: `java-review/reports/ch27_report.md` |
| Ch 28 | DONE | 6 | 1 (suite covering SCP + 4 6-step problems) | 0 | New chapter built, 2 SVGs, JEP 254, Heap SCP (Java 7+), 4 Unicode-safe 6-step String problems, registered in `subjects.js`. Report: `java-review/reports/ch28_report.md` |
| Module 4 Bank | DONE | 10 | 1 (5 6-step coding answers) | 0 | New bank built (5 theory + 5 verified 6-step String problems), registered in `subjects.js`. Report: `java-review/reports/m4_bank_report.md` |
| Ch 29 | DONE | 6 | 1 (+ unchecked demo + javap bridge) | 0 | New chapter built, 2 SVGs, verified bridge method & unchecked `ClassCastException`, PECS, registered in `subjects.js`. Report: `java-review/reports/ch29_report.md` |
| Ch 30 | DONE | 6 | 1 (suite covering CME & CopyOnWriteArrayList) | 0 | New chapter built, 2 SVGs, verified 2nd-to-last no-CME trap, ~1.5x OpenJDK caveat, registered in `subjects.js`. Report: `java-review/reports/ch30_report.md` |
| Ch 31 | DONE | 6 | 1 (suite covering mutable key, spread, LRU) | 0 | New chapter built, 2 SVGs, OpenJDK HashMap caveats, accurate `ConcurrentHashMap` (CAS + per-bin sync), registered in `subjects.js`. Report: `java-review/reports/ch31_report.md` |
| Ch 32 | DONE | 5 | 1 (suite covering ArrayDeque & PriorityQueue) | 0 | New chapter built, 2 SVGs, verified unsorted `toString()` & `offer(null)` NPE, registered in `subjects.js`. Report: `java-review/reports/ch32_report.md` |
| Ch 33 | DONE | 5 | 1 (suite covering overflow, chaining, TreeSet) | 0 | New chapter built, 1 SVG, verified `a - b` overflow & `TreeSet` size 1 vs `HashSet` size 2, registered in `subjects.js`. Report: `java-review/reports/ch33_report.md` |
| Module 5 Bank | DONE | 10 | 1 (5 6-step coding answers) | 0 | New bank built (5 theory + 5 verified 6-step Collections/Heap/Sort problems), registered in `subjects.js`. Report: `java-review/reports/m5_bank_report.md` |
| Ch 34 | DONE | 5 | 1 (suite covering 4 method refs & 6 interfaces) | 0 | New chapter built, 1 SVG, verified all 4 `::` kinds, registered in `subjects.js`. Report: `java-review/reports/ch34_report.md` |
| Ch 35 | DONE | 6 | 1 (suite covering laziness, collectors, Optional) | 0 | New chapter built, 2 SVGs, verified lazy trace & `orElse` vs `orElseGet`, parallel stream pitfalls, registered in `subjects.js`. Report: `java-review/reports/ch35_report.md` |
| Ch 36 | TODO | — | — | — | New (`chapter_36_exception_handling_and_try_with_resources.html`) |
| Ch 37 | TODO | — | — | — | New (`chapter_37_jvm_memory_architecture_and_garbage_collection.html`) |
| Ch 38 | TODO | — | — | — | New (`chapter_38_multithreading_foundations_and_lifecycle.html`) |
| Ch 39 | TODO | — | — | — | New (`chapter_39_synchronization_volatile_jmm_and_wait_notify.html`) |
| Ch 40 | TODO | — | — | — | New (`chapter_40_locks_and_atomic_cas_concurrency.html`) |
| Ch 41 | TODO | — | — | — | New (`chapter_41_executors_completablefuture_and_virtual_threads.html`) |
| Module 6 Bank | TODO | — | — | — | New (`module_06_interview_bank.html`) |
