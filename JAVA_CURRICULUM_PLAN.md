# Java & OOP Mastery — 41-Chapter Master Curriculum & Writing Standard

> **Source Course:** [Aditya Tandon — Java Full Course (57 Lectures)](https://github.com/adityatandon15/Java-Full-Course/)  
> **Target Hub:** `DevNotes Hub` (`index.html` + `subjects.js` + `java/*.html`)  
> **Total Chapters:** **41 Dedicated Chapters** across **6 Modules** (1–2 lectures max per chapter; core topics like Arrays, 2D/Jagged Arrays, Functions, Recursion, and every OOP Pillar get their own dedicated chapters).

---

## 1. Non-Negotiable Pedagogy & Problem-Solving Standard

Every single chapter must read like an unhurried, crystal-clear **university professor** teaching from first principles — never like a code dump or slide summary.

### A. Mandatory 6-Step Format for Every Coding / Interview Problem
Never write code without explaining why it is needed and how to derive it:
1. **Exact Problem Statement:** State the question clearly with **Sample Input**, **Sample Output**, and **Constraints**.
2. **How to Think From Scratch (Mandatory Brute Force → Optimal + Multiple Approaches):**
   - Always show the **Brute Force approach first** (with a short code snippet or clear steps) and derive its time/space complexity.
   - Explain the key observation that unlocks the **Optimal approach** (and mention alternative valid ways where helpful).
   - **Derive Time & Space Complexity:** Explicitly explain *why* the complexity is `O(√n)`, `O(log n)`, `O(n)`, `O(n²)`, or `O(1)` (count the loop iterations/operations in terms of input `n`).
3. **Edge Cases Checklist:** Explicitly check `null`, empty input (`length == 0`), `0`, negative numbers, duplicates, and 32-bit `int` overflow (`Integer.MAX_VALUE`).
4. **Step-by-Step Visual Dry Run:** Trace variables iteration-by-iteration on a concrete small input *before* showing the full solution.
5. **Clean, Runnable Java Solution:** Proper naming, defensive guards, and accurate comments/outputs.
6. **Line-by-Line "Why This Line Exists" Breakdown:** Explain *why* each non-trivial condition, loop bound, or cast is written that way.

### B. Required Diagram & Visual Standard
- Every chapter must include **custom inline `<svg>` diagrams** for all core mental models (RAM layout, Stack vs. Heap, pointer hops, recursion trees, object headers, state transitions, OOP dispatch tables).
- Diagrams must be self-contained, mobile-readable (`viewBox` + `max-width: 100%; height: auto;`), and match the exact formulas/outputs in the text.

### C. TCS & Technical Interview Focus (Per Chapter + Per Module)
- **Per Chapter:** Every chapter ends with **5–6 collapsible Q&As (`.q-card`)** tailored to TCS NQT / Ninja / Digital / Prime & technical interviews, using structured multi-part solutions (**1. Direct Answer**, **2. Step-by-Step Trace / Why**, **3. Common Mistake**, **4. Interview Takeaway**).
- **Per Module Capstone (Up to 10 Real-Time Interview Questions):** At the end of **every Module (Modules 1–6)**, include a dedicated **Module Interview Bank** (`module_0X_interview_bank.html`) containing **up to 10 real-time interview questions** asked in **TCS (NQT / Ninja / Digital / Prime)** and major tech companies — covering both **deep theory** and **full coding implementations** (using the 6-step Problem → Thinking → Edge Cases → Dry Run → Code → Line-by-Line format).

---

## 2. Technical Accuracy & Editorial Rules (Must Check Before Delivering Any Chapter)

1. **Verify Every Technical Claim:** Avoid absolute words like *"always"*, *"never"*, or *"guaranteed"* unless the **Java Language Specification (JLS)** or **JVM Specification** guarantees it. Clearly separate what the specification promises from what a specific JVM (e.g., HotSpot) does.
2. **State Clearly Who Does What (`javac` vs. JVM):** Never attribute compile-time decisions (such as `tableswitch` vs `lookupswitch`, type erasure, autoboxing, or `String` switch lowering) to the JVM, or runtime behavior (such as JIT compilation, GC, dynamic dispatch) to `javac`.
3. **Edge-Case & Output Verification:** Check every code block for integer overflow (use `i <= p / i`, `low + (high - low) / 2`, `long` where needed), `null`, `0`, and negative inputs. Verify that every printed output comment matches the code's actual output.
4. **Standard Definitions:** Use standard CS definitions (e.g., Fibonacci `fib(0) = 0, fib(1) = 1` with `if (n <= 1) return n;`, mentioning `O(2^n)` exponential time). If a lecture variant differs, state the standard definition explicitly.
5. **No Unexplained Topics:** Never name-drop a concept or feature (e.g., `for-each`, Java 21 pattern matching, varargs) without a concrete example and step-by-step explanation.
6. **Zero Draft Text:** Never leave self-corrections (`"wait:"`, `"actually..."`) or placeholder notes on the page.
7. **External References:** Link [Aditya Tandon's Java Full Course](https://github.com/adityatandon15/Java-Full-Course/) cleanly; never refer to unseen `"Lecture XX"`, `"your teacher"`, `"whiteboard"`, or `"Demo2.java"` files without context.
8. **Calm, Authoritative Tone:** Minimal exclamation marks, no hype words (`"blazing"`, `"instant"`, `"mind-blowing"`).
9. **HTML/Hub/Verification Gate:**
   - Include `<meta name="viewport" content="width=device-width, initial-scale=1.0">`, `overflow-x: hidden`, and wrap every `<table>` inside `<div class="table-scroll">`.
   - Include both standalone dark-slate sidebar (`../index.html?subject=java`) and `initPortalMode()` jump bar.
   - Use plain HTML/Unicode (`&rarr;`, `&times;`, `&le;`, `<sup>`) — **zero** raw `$...$` LaTeX.
   - Register in `subjects.js`, compile-test Java snippets with `javac` when available (or note anything not runtime-verified), and pass `verify_chapter.py` + `node --check subjects.js`.

---

## 3. Complete 41-Chapter Master Curriculum

### Module 1: Java Foundations & Control Flow (Chapters 01–05)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **01** | L01–02 | `chapter_01_java_foundations_jvm_jre_jdk_jit.html` | Platform = `CPU + OS`, C/C++ portability vs Bytecode (WORA), Compiler vs Interpreter (instruction-by-instruction) vs JIT HotSpot, `JDK ⊃ JRE ⊃ JVM`, Java 11+ `jlink` & single-file launch, Android ART vs JVM. **3 SVGs + 6 TCS/Interview Q&As.** | [x] Done |
| **02** | L03–04 | `chapter_02_primitives_number_systems_2s_complement_ieee754.html` | Variables/Identifiers/Literals, **51 Keywords vs 3 Literals (`true`/`false`/`null`) vs Contextual Keywords**, all 8 Primitives, Binary/Octal/Hex + underscores, 2's Complement (`-128..+127`), IEEE 754 `float`/`double` precision & `BigDecimal(String)`. **2 SVGs + 6 TCS/Interview Q&As.** | [x] Done |
| **03** | L05–06 | `chapter_03_casting_type_promotion_operators_bitwise.html` | Widening vs Narrowing casting (`(byte) 300`), 4 Type Promotion rules, Compound assignment (`b += 2`) implicit cast, Pre/Post `++/--`, Short-circuit `&&`/`||` vs `&`/`|`, Bitwise `& | ^ ~ << >> >>>` + shift modulo (`k % 32`), Precedence. **2 SVGs + 6 TCS/Interview Q&As.** | [x] Done |
| **04** | L07 | `chapter_04_control_flow_selection_switch_pattern_matching.html` | `if`, `if-else`, `if-else-if` ladder (independent-`if` bug), dangling `else`, `switch` rules, `javac` `tableswitch` vs `lookupswitch` (no spec guarantee on `O(log n)`), `String` switch compilation & NPE, Java 14–21 Arrow `switch`, `yield`, `case null`, Type Patterns & `when` dominance. **1 SVG + 6 TCS/Interview Q&As.** | [x] Done |
| **05** | L08 | `chapter_05_loops_patterns_and_tcs_number_logic.html` | Entry (`for`, `while`) vs Exit (`do-while`), Enhanced `for-each` desugaring, `break`/`continue`/labeled `break outer;`, `while` + `continue` infinite trap. **Pattern Blueprint (Pyramid, Floyd's, Pascal's, Binary Triangle)** + **TCS NQT Math Loops** (Overflow-safe Prime `i <= p / i`, Reverse Number, Palindrome, Armstrong, Digits Count — each with Problem → Thinking → Dry Run → Code). **2 SVGs + 6 TCS Q&As.** | [x] Done |

### Module 2: Arrays, Memory & Functions (Chapters 06–09)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **06** | L09–10 (P1) | `chapter_06_1d_arrays_ram_internals_and_interview_problems.html` | 3 Phases (Declare, `new` Heap Alloc, Init), Default values, `.length` vs `.length()`, Edge cases (`new int[0]`, negative size, `null`). **Stack (local primitives/refs) vs Heap (array elements)**, `Base + Size × i`, `boolean[]` 1-byte HotSpot layout & CPU Cache Lines. **Full Solved TCS/Interview Array Problems** (Reverse In-Place, Second Largest with duplicates/negatives, Rotate by `k`, Prefix Sum `[L..R]`, Overflow-Safe Binary Search — each with Problem → Thinking → Dry Run → Code → Line-by-Line). **2 SVGs + 6 TCS Q&As.** | [x] Done |
| **07** | L09–10 (P2) | `chapter_07_2d_jagged_3d_arrays_and_matrix_problems.html` | **Why Physical Hardware RAM Is Strictly 1D Linear (No Table in RAM)**, C/C++ Row-Major vs Column-Major vs **Java Array-of-References**, Pointer-Hop Addressing, **Jagged Arrays**, **3D Arrays**, `Arrays.toString` vs `deepToString`. **Full Solved Matrix Problems** (Row/Col Sum, Diagonal Sum, Square In-Place & Rectangular Transpose, Spiral Traversal — each with Problem → Thinking → Dry Run → Code). **2 SVGs + 6 TCS Q&As.** | [x] Done |
| **08** | L11 (P1) | `chapter_08_methods_overloading_scope_varargs_pass_by_value.html` | Why Methods, Parameters vs Arguments, 4 I/O Signatures, Method Overloading (count, type, order) & Return-Type Compile Trap, Scope (Global `static` / Local / Block), **Varargs (`int...` → `int[]`)**, **Java Always Pass-by-Value** (primitives & array references). **Solved Math Methods** (Euclidean GCD, Overflow-Safe LCM, Binary Exponentiation `O(log n)`). **1 SVG + 6 TCS Q&As.** | [x] Done |
| **09** | L11 (P2) | `chapter_09_call_stack_and_recursion_mastery.html` | **LIFO Call Stack** & Method Chaining, Anatomy of Recursion (Base Case + Recursive Step + Progress), `StackOverflowError`, Forward vs Unwinding Execution (`printNum(5)`), Standard Fibonacci (`fib(0)=0, fib(1)=1`), **`fib(4)` Recursion Tree (`O(2^n)`) vs Iterative/Memoized (`O(n)`)**. **Solved Recursion Problems** (Factorial, Sum of Digits, Power `a^b`, Recursive Palindrome). **2 SVGs + 6 TCS Q&As.** | [x] Done |

### Module 3: Object-Oriented Programming Mastery (Chapters 10–23)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **10** | L12 | `chapter_10_oop_foundations_classes_objects_and_references.html` | Procedural vs OOP `BankAccount` side-by-side, Identity/State/Behavior, `Student s1 = new Student()` 4-step JVM lifecycle, Anonymous Objects, Island of Isolation & Tracing GC, Java 14+ Helpful NPE, Why Java is "almost" pure OOP. **1 SVG + 6 TCS/Interview Q&As.** | [x] Done |
| **11** | L13 | `chapter_11_constructors_this_keyword_and_chaining.html` | 5 Strict Constructor Rules (no return type — not even `void`), `javac` constructor synthesis & disappearing default constructor, Shadowing & `this.field`, `this(...)` chaining & reverse print order, Fluent `return this;` method chaining, `private` constructors, Heap `OutOfMemoryError` vs `StackOverflowError`. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **12** | L14 | `chapter_12_object_memory_layout_and_pass_by_value_copy.html` | HotSpot 64-bit Object Layout (`12B Header [8B Mark Word + 4B Compressed Klass Ptr] + Fields + 8B Alignment Padding`), Array header `16B`, Inheritance packing, Field Reordering & `-XX:-UseCompressedOops`, Java Pass-by-Value Proof (`swap(s1, s2)` fails), Shallow Alias vs Copy Constructor vs Nested Mutable Deep Copy. **2 SVGs + 6 TCS Q&As.** | [x] Done |
| **13** | L15 | `chapter_13_static_and_final_keywords.html` | `static` variables (shared class memory), `static` methods (no `this`), `static` vs instance initializer order, Compile-time Constant Folding (`static final`), `final` primitive vs `final` reference trap, Blank `final`, `final` method & `final` class. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **14** | L16 (P1) | `chapter_14_encapsulation_data_hiding_and_invariants.html` | True Encapsulation vs naive getters/setters, Invariant enforcement (`BankAccount`, `Temperature`, `Order`), Defensive Copying on mutable getters/setters, Immutable DTOs vs Mutable Entities. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **15** | L16 (P2) | `chapter_15_packages_imports_and_access_modifiers.html` | Package hierarchy, `import` collisions & `import static`, Default package trap, Full **4×5 Access Modifier Visibility Matrix** (`private`, package-private, `protected`, `public` across same class, same package, subclass, other package — including cross-package `protected` reference trap). **1 SVG + 6 TCS Q&As.** | [x] Done |
| **16** | L17 (P1) | `chapter_16_inheritance_and_super_keyword.html` | `IS-A` relationship (`extends`), Single, Multilevel & Hierarchical Inheritance, Why Multiple Class Inheritance Is Disallowed (Diamond Ambiguity), `super.field`, `super.method()`, `super(...)` constructor chaining & Top-Down Constructor Execution Order (`Object` → Parent → Child). **2 SVGs + 6 TCS Q&As.** | [x] Done |
| **17** | L17 (P2) | `chapter_17_compile_time_polymorphism_and_method_hiding.html` | Compile-Time Polymorphism (Method Overloading 4-tier resolution, widening vs boxing vs varargs traps), **Method Hiding (`static` methods) vs Private Methods**, Why instance fields are resolved by reference type at compile time (not overridden!). **1 SVG + 6 Interview Q&As.** | [x] Done |
| **18** | L17 (P3) | `chapter_18_runtime_polymorphism_dynamic_dispatch_and_casting.html` | Runtime Polymorphism (Method Overriding rules, `@Override`, Covariant return types, Exception narrowing), **Dynamic Method Dispatch (`vtable` / `invokevirtual`)**, Upcasting, Downcasting, `ClassCastException` & Java 16+ `instanceof` pattern matching. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **19** | L17 & L24 (P1) | `chapter_19_abstraction_and_abstract_classes.html` | What is Abstraction (hiding implementation, exposing contract), `abstract` classes & `abstract` methods, Why `abstract` classes CAN have constructors & concrete/static/final methods, Illegal combinations (`abstract final`, `abstract private`, `abstract static`), Template Method pattern. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **20** | L24 (P2) | `chapter_20_interfaces_and_modern_java_contracts.html` | `interface` contracts (`implements`), Implicit `public static final` constants & `public abstract` methods, Multiple Interface Implementation, Java 8 `default` & `static` methods, Java 9 `private` interface helpers, Diamond Conflict Resolution (`InterfaceA.super.m()`), Marker & Functional Interfaces, **Abstract Class vs. Interface** decision guide. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **21** | L21 + Bonus | `chapter_21_object_relationships_association_aggregation_composition.html` | `IS-A` vs `HAS-A`, Association (1-to-1, 1-to-Many), **Aggregation** (weak ownership — `College` & `Student` exist independently) vs **Composition** (strong lifecycle ownership — `Car` & `Engine`), **Composition over Inheritance** & Fragile Base Class problem. **1 SVG + 6 TCS Q&As.** | [x] Done |
| **22** | Bonus (P1) | `chapter_22_solid_principles_in_java.html` | **SOLID Principles** (SRP, OCP, LSP, ISP, DIP) — each with real violating code, why it breaks in production, and clean refactored Java code. **1 SVG + 6 Interview Q&As.** | [x] Done |
| **23** | Bonus (P2) | `chapter_23_design_patterns_singleton_factory_builder_strategy.html` | **Singleton** (Eager, Lazy, Double-Checked Locking with `volatile`, Bill Pugh Holder, Enum Singleton), **Factory Method**, **Builder Pattern**, and **Strategy Pattern** — with thread-safety & reflection traps. **2 SVGs + 6 Interview Q&As.** | [x] Done |

### Module 4: Core Java Classes, Memory & Strings (Chapters 24–28)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **24** | L18 | `chapter_24_wrapper_classes_and_autoboxing.html` | 8 Wrapper Classes, Autoboxing (`Integer.valueOf`) & Unboxing (`intValue`), **Integer Cache (`-128..127`) `==` vs `.equals()` Trap**, `NullPointerException` on unboxing `null`, `parseInt` vs `valueOf`, Overloading resolution order (exact → widening → boxing → varargs). **1 SVG + 6 TCS Q&As.** | [ ] New |
| **25** | L19 | `chapter_25_nested_and_inner_classes.html` | Static Nested Class (`new Outer.Inner()`), Member Inner Class (`outer.new Inner()` + implicit outer reference), Local Inner Class (effectively final capture rule), Anonymous Inner Class vs Lambda preview. **1 SVG + 5 Interview Q&As.** | [ ] New |
| **26** | L20 & L22 | `chapter_26_io_object_class_equals_hashcode_clone.html` | `System.out` vs `System.err` vs `System.in`, `Scanner` buffer pitfall (`nextInt()` + `nextLine()`), `java.lang.Object` methods (`toString`, `getClass`, **`equals` & `hashCode` contract**, `clone` & `Cloneable` shallow vs deep). **1 SVG + 6 TCS Q&As.** | [ ] New |
| **27** | L21 & L23 | `chapter_27_immutable_classes_and_enums.html` | 5 Rules to build an **Immutable Class** (with **Defensive Copying** for mutable fields like `College` or `Date`), `enum` vs `public static final int` constants, Enum constructors (always `private`), fields, abstract methods per constant, `values()`, `ordinal()`, `EnumSet`/`EnumMap`. **1 SVG + 6 Interview Q&As.** | [ ] New |
| **28** | L25–26 | `chapter_28_strings_pool_immutability_and_builders.html` | String Literal vs `new String()`, **String Constant Pool (SCP)** in Heap, Compile-time constant folding (`"Ja" + "va"`), `.intern()`, Why `String` Is Immutable (Security, SCP sharing, Thread-Safety, Cached `hashCode`), JDK 9 Compact Strings (`byte[]`), `String` vs `StringBuilder` vs `StringBuffer` + **Solved TCS String Problems** (Reverse, Palindrome, Anagram, First Non-Repeating Char). **2 SVGs + 6 TCS Q&As.** | [ ] New |

### Module 5: Generics, Collections & Sorting (Chapters 29–33)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **29** | L27–28 | `chapter_29_generics_type_erasure_and_wildcards.html` | Why Generics (`ClassCastException` at compile time vs runtime), Generic Classes & Methods, **Type Erasure** (bridge methods & why `new T()` / `int` primitives fail), Bounded Types (`<T extends Comparable<T>>`), Array Covariance vs Generic Invariance, **Wildcards & PECS (`? extends` Producer, `? super` Consumer)**. **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **30** | L29–31 | `chapter_30_collections_hierarchy_iterators_and_lists.html` | Collection Framework Hierarchy (`Iterable` → `Collection` → `List`/`Set`/`Queue` + separate `Map`), Custom `Iterable`/`Iterator`, **Fail-Fast (`ConcurrentModificationException`) vs Fail-Safe Iterators**, `ArrayList` (1.5× growth, `O(1)` get, `O(n)` mid-insert) vs `LinkedList` (`O(1)` ends, `O(n)` get) vs `Vector`/`Stack` (`ArrayDeque` preferred). **2 SVGs + 6 TCS Q&As.** | [ ] New |
| **31** | L32–34 | `chapter_31_sets_maps_and_hashmap_internals.html` | **HashMap Deep Internals** (`hashCode()`, index `(n - 1) & hash`, `0.75` load factor, resizing `2×`, JDK 8 linked-list → Red-Black Tree conversion at threshold `8`), Why mutable keys break `HashMap`, `HashSet` vs `LinkedHashSet` vs `TreeSet`, `HashMap` vs `LinkedHashMap` (LRU Cache) vs `TreeMap` vs `ConcurrentHashMap`. **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **32** | L35 | `chapter_32_queues_arraydeque_and_priorityqueue.html` | FIFO Queue (`offer`/`poll`/`peek` vs throwing `add`/`remove`/`element`), `ArrayDeque` (Circular Array Buffer — faster than `Stack` and `LinkedList`), `PriorityQueue` (Binary Min-Heap / Max-Heap `Collections.reverseOrder()`, `O(log n)` offer/poll, `O(1)` peek, why iteration order is NOT sorted). **2 SVGs + 5 Interview Q&As.** | [ ] New |
| **33** | L36–37 | `chapter_33_comparable_vs_comparator_sorting.html` | `Comparable<T>` (`compareTo` — single natural order) vs `Comparator<T>` (`compare` — multiple custom orders, `Comparator.comparing(...).thenComparing(...)`), Subtraction overflow trap (`a - b` vs `Integer.compare(a, b)`), `TreeSet` / `TreeMap` equality consistency (`compareTo == 0` vs `equals`). **1 SVG + 5 TCS/Interview Q&As.** | [ ] New |

### Module 6: Functional Java, Exceptions, JVM GC & Concurrency (Chapters 34–41)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **34** | L38 | `chapter_34_functional_interfaces_lambdas_method_references.html` | `@FunctionalInterface` (SAM rule), Anonymous Class vs Lambda, Effectively Final variable capture rule, Built-in `java.util.function` (`Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`), 4 Types of Method References (`::`). **1 SVG + 5 Interview Q&As.** | [ ] New |
| **35** | L39–42 | `chapter_35_stream_api_optional_and_parallel_streams.html` | Stream Pipeline (Source → Lazy Intermediate `filter`/`map`/`flatMap`/`sorted`/`distinct` → Terminal `collect`/`reduce`/`forEach`/`count`), **`map` vs `flatMap`**, `Collectors.groupingBy` / `partitioningBy` / `toMap`, `Optional<T>` (`ofNullable`, `orElse` vs `orElseGet` lazy trap!), Parallel Streams (`ForkJoinPool.commonPool`, stateful/blocking pitfalls). **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **36** | L43–44 | `chapter_36_exception_handling_and_try_with_resources.html` | `Throwable` (`Error` vs `Exception`), **Checked (Compile-Time) vs Unchecked (`RuntimeException`)**, `try-catch-finally` (and `finally` return/override traps!), `throw` vs `throws`, Multi-catch, Custom Exceptions, **`try-with-resources` (`AutoCloseable` & suppressed exceptions)**. **2 SVGs + 6 TCS Q&As.** | [ ] New |
| **37** | L45–46 | `chapter_37_jvm_memory_architecture_and_garbage_collection.html` | Thread-Private (Stack, PC Register, Native Stack) vs Shared (Heap, Metaspace), Heap Generations (Eden, Survivor `S0`/`S1`, Old/Tenured), Minor vs Major/Full GC, Reachability & GC Roots, Strong vs Soft vs Weak vs Phantom References, Mark-Sweep-Compact & G1GC. **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **38** | L47–49 | `chapter_38_multithreading_foundations_and_lifecycle.html` | Process vs Thread, `extends Thread` vs `implements Runnable` (why `Runnable` / `Callable` is preferred), `start()` vs `run()` trap, 6 Thread States (`NEW`, `RUNNABLE`, `BLOCKED`, `WAITING`, `TIMED_WAITING`, `TERMINATED`), `sleep`, `join`, `yield`, Daemon threads. **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **39** | L50–52 | `chapter_39_synchronization_volatile_jmm_and_wait_notify.html` | Race Condition (`count++` is Read-Modify-Write, NOT atomic), Java Memory Model (CPU cache vs Main Memory), **`volatile` (Visibility + Reordering, NOT Atomicity)**, `synchronized` block/method & Intrinsic Monitor Lock (instance vs class lock), Deadlock (4 Coffman conditions + lock ordering fix), **`wait()`/`notify()`/`notifyAll()` Producer-Consumer** (`while` loop vs `if` spurious wakeup guard!). **2 SVGs + 6 Interview Q&As.** | [ ] New |
| **40** | L53–55 | `chapter_40_locks_and_atomic_cas_concurrency.html` | `ReentrantLock` (`tryLock`, interruptible, fairness, `finally` unlock), `ReadWriteLock`, `StampedLock` (Optimistic Reads), **CAS (Compare-And-Swap)** hardware instruction, `AtomicInteger` / `LongAdder` vs `synchronized`, **ABA Problem & `AtomicStampedReference`**. **2 SVGs + 5 Interview Q&As.** | [ ] New |
| **41** | L56–57 | `chapter_41_executors_completablefuture_and_virtual_threads.html` | Why raw `new Thread()` breaks at scale, `ExecutorService` & `ThreadPoolExecutor` (corePoolSize, maxPoolSize, workQueue, RejectedExecutionHandler), `Callable<V>` & `Future<V>`, **`CompletableFuture`** async chaining (`supplyAsync`, `thenApply`, `thenCompose`, `allOf`), `ForkJoinPool` work-stealing, **Java 21 Virtual Threads (Project Loom)** platform vs carrier thread mounting & pinning. **2 SVGs + 6 Interview Q&As.** | [ ] New |

---

## 4. Rewrite Execution Order

1. Cleanly replace the old 5 merged chapters in `java/` and update `subjects.js` as each module is built so the live **DevNotes Hub** always stays valid with zero broken links.
2. Build module-by-module starting with **Module 1 (Chapters 01–05)** and **Module 2 (Chapters 06–09)**, verifying every chapter against **Section 1 & Section 2** and running `verify_chapter.py` + `javac` checks.
