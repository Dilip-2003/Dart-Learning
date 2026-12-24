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
| **24** | L18 | `chapter_24_wrapper_classes_and_autoboxing.html` | 8 Wrapper Classes, Autoboxing (`Integer.valueOf`) & Unboxing (`intValue`), **Integer Cache (`-128..127`) `==` vs `.equals()` Trap**, `NullPointerException` on unboxing `null`, `parseInt` vs `valueOf`, Overloading resolution order (exact → widening → boxing → varargs). **1 SVG + 6 TCS Q&As.** | [x] Researched & Rewritten (`2,458` words, JDK 21 + `javap -c` + `WidenThenBoxErr` verified) |
| **25** | L19 | `chapter_25_nested_and_inner_classes.html` | Static Nested Class (`new Outer.Inner()`), Member Inner Class (`outer.new Inner()` + implicit outer reference), Local Inner Class (effectively final capture rule), Anonymous Inner Class vs Lambda preview. **1 SVG + 5 Interview Q&As.** | [x] Researched & Rewritten (`2,228` words, JDK 21 + `LocalFinalErr` + `InnerNoOuterErr` + `JDK-8271623` verified) |
| **26** | L20 & L22 | `chapter_26_io_object_class_equals_hashcode_clone.html` | `System.out` vs `System.err` vs `System.in`, `Scanner` buffer pitfall (`nextInt()` + `nextLine()`), `java.lang.Object` methods (`toString`, `getClass`, **`equals` & `hashCode` contract**, `clone` & `Cloneable` shallow vs deep). **1 SVG + 6 TCS Q&As.** | [x] Researched & Rewritten (`2,279` words, JDK 21 + `BufferedReader` + `DeepCloneBox` + `EqualsOverloadErr` verified) |
| **27** | L21 & L23 | `chapter_27_immutable_classes_and_enums.html` | 5 Rules to build an **Immutable Class** (with **Defensive Copying** for mutable fields like `College` or `Date`), `enum` vs `public static final int` constants, Enum constructors (always `private`), fields, abstract methods per constant, `values()`, `ordinal()`, `EnumSet`/`EnumMap`. **1 SVG + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,943` words, JDK 21 + `SafeRecord` + `enum` vs `int` + `EnumPublicCtorErr` verified) |
| **28** | L25–26 | `chapter_28_strings_pool_immutability_and_builders.html` | String Literal vs `new String()`, **String Constant Pool (SCP)** in Heap, Compile-time constant folding (`"Ja" + "va"`), `.intern()`, Why `String` Is Immutable (Security, SCP sharing, Thread-Safety, Cached `hashCode`), JDK 9 Compact Strings (`byte[]`), `String` vs `StringBuilder` vs `StringBuffer` + **Solved TCS String Problems** (Reverse, Palindrome, Anagram, First Non-Repeating Char). **2 SVGs + 6 TCS Q&As.** | [x] Researched & Rewritten (`2,818` words, JDK 21 + `StringBuilder` cap + `strip()` + JEP 254 verified) |

### Module 5: Generics, Collections & Sorting (Chapters 29–33)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **29** | L27–28 | `chapter_29_generics_type_erasure_and_wildcards.html` | Why Generics (`ClassCastException` at compile time vs runtime), Generic Classes & Methods, **Type Erasure** (bridge methods & why `new T()` / `int` primitives fail), Bounded Types (`<T extends Comparable<T>>`), Array Covariance vs Generic Invariance, **Wildcards & PECS (`? extends` Producer, `? super` Consumer)**. **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,736` words, JDK 21 + `javap -p` + `-Xlint:unchecked` + `GenericLimitsErr` verified) |
| **30** | L29–31 | `chapter_30_collections_hierarchy_iterators_and_lists.html` | Collection Framework Hierarchy (`Iterable` → `Collection` → `List`/`Set`/`Queue` + separate `Map`), Custom `Iterable`/`Iterator`, **Fail-Fast (`ConcurrentModificationException`) vs Fail-Safe Iterators**, `ArrayList` (1.5× growth, `O(1)` get, `O(n)` mid-insert) vs `LinkedList` (`O(1)` ends, `O(n)` get) vs `Vector`/`Stack` (`ArrayDeque` preferred). **2 SVGs + 6 TCS Q&As.** | [x] Researched & Rewritten (`1,435` words, JDK 21 + `RangeIterable` + `removeIf` + CME verified) |
| **31** | L32–34 | `chapter_31_sets_maps_and_hashmap_internals.html` | **HashMap Deep Internals** (`hashCode()`, index `(n - 1) & hash`, `0.75` load factor, resizing `2×`, JDK 8 linked-list → Red-Black Tree conversion at threshold `8`), Why mutable keys break `HashMap`, `HashSet` vs `LinkedHashSet` vs `TreeSet`, `HashMap` vs `LinkedHashMap` (LRU Cache) vs `TreeMap` vs `ConcurrentHashMap`. **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,521` words, JDK 21 + LRU + JEP 431 verified) |
| **32** | L35 | `chapter_32_queues_arraydeque_and_priorityqueue.html` | FIFO Queue (`offer`/`poll`/`peek` vs throwing `add`/`remove`/`element`), `ArrayDeque` (Circular Array Buffer — faster than `Stack` and `LinkedList`), `PriorityQueue` (Binary Min-Heap / Max-Heap `Collections.reverseOrder()`, `O(log n)` offer/poll, `O(1)` peek, why iteration order is NOT sorted). **2 SVGs + 5 Interview Q&As.** | [x] Researched & Rewritten (`1,095` words, JDK 21 verified) |
| **33** | L36–37 | `chapter_33_comparable_vs_comparator_sorting.html` | `Comparable<T>` (`compareTo` — single natural order) vs `Comparator<T>` (`compare` — multiple custom orders, `Comparator.comparing(...).thenComparing(...)`), Subtraction overflow trap (`a - b` vs `Integer.compare(a, b)`), `TreeSet` / `TreeMap` equality consistency (`compareTo == 0` vs `equals`). **1 SVG + 5 TCS/Interview Q&As.** | [x] Researched & Rewritten (`1,802` words, JDK 21 verified) |

### Module 6: Functional Java, Exceptions, JVM GC & Concurrency (Chapters 34–41)
| Ch | Source | File Name (`java/...`) | Core Topics, Diagrams & Interview Focus | Status |
| :--- | :--- | :--- | :--- | :--- |
| **34** | L38 | `chapter_34_functional_interfaces_lambdas_method_references.html` | `@FunctionalInterface` (SAM rule), Anonymous Class vs Lambda, Effectively Final variable capture rule, Built-in `java.util.function` (`Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`), 4 Types of Method References (`::`). **1 SVG + 5 Interview Q&As.** | [x] Researched & Rewritten (`1,732` words, JDK 21 verified) |
| **35** | L39–42 | `chapter_35_stream_api_optional_and_parallel_streams.html` | Stream Pipeline (Source → Lazy Intermediate `filter`/`map`/`flatMap`/`sorted`/`distinct` → Terminal `collect`/`reduce`/`forEach`/`count`), **`map` vs `flatMap`**, `Collectors.groupingBy` / `partitioningBy` / `toMap`, `Optional<T>` (`ofNullable`, `orElse` vs `orElseGet` lazy trap!), Parallel Streams (`ForkJoinPool.commonPool`, stateful/blocking pitfalls). **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,775` words, JDK 21 verified) |
| **36** | L43–44 | `chapter_36_exception_handling_and_try_with_resources.html` | `Throwable` (`Error` vs `Exception`), **Checked (Compile-Time) vs Unchecked (`RuntimeException`)**, `try-catch-finally` (and `finally` return/override traps!), `throw` vs `throws`, Multi-catch, Custom Exceptions, **`try-with-resources` (`AutoCloseable` & suppressed exceptions)**. **2 SVGs + 6 TCS Q&As.** | [x] Researched & Rewritten (`1,524` words, JDK 21 verified) |
| **37** | L45–46 | `chapter_37_jvm_memory_architecture_and_garbage_collection.html` | Thread-Private (Stack, PC Register, Native Stack) vs Shared (Heap, Metaspace), Heap Generations (Eden, Survivor `S0`/`S1`, Old/Tenured), Minor vs Major/Full GC, Reachability & GC Roots, Strong vs Soft vs Weak vs Phantom References, Mark-Sweep-Compact & G1GC. **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,334` words, JDK 21 + JEP 248 verified) |
| **38** | L47–49 | `chapter_38_multithreading_foundations_and_lifecycle.html` | Process vs Thread, `extends Thread` vs `implements Runnable` (why `Runnable` / `Callable` is preferred), `start()` vs `run()` trap, 6 Thread States (`NEW`, `RUNNABLE`, `BLOCKED`, `WAITING`, `TIMED_WAITING`, `TERMINATED`), `sleep`, `join`, `yield`, Daemon threads. **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,248` words, JDK 21 verified) |
| **39** | L50–52 | `chapter_39_synchronization_volatile_jmm_and_wait_notify.html` | Race Condition (`count++` is Read-Modify-Write, NOT atomic), Java Memory Model (CPU cache vs Main Memory), **`volatile` (Visibility + Reordering, NOT Atomicity)**, `synchronized` block/method & Intrinsic Monitor Lock (instance vs class lock), Deadlock (4 Coffman conditions + lock ordering fix), **`wait()`/`notify()`/`notifyAll()` Producer-Consumer** (`while` loop vs `if` spurious wakeup guard!). **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,429` words, JDK 21 verified) |
| **40** | L53–55 | `chapter_40_locks_and_atomic_cas_concurrency.html` | `ReentrantLock` (`tryLock`, interruptible, fairness, `finally` unlock), `ReadWriteLock`, `StampedLock` (Optimistic Reads), **CAS (Compare-And-Swap)** hardware instruction, `AtomicInteger` / `LongAdder` vs `synchronized`, **ABA Problem & `AtomicStampedReference`**. **2 SVGs + 5 Interview Q&As.** | [x] Researched & Rewritten (`1,294` words, JDK 21 verified) |
| **41** | L56–57 | `chapter_41_executors_completablefuture_and_virtual_threads.html` | Why raw `new Thread()` breaks at scale, `ExecutorService` & `ThreadPoolExecutor` (corePoolSize, maxPoolSize, workQueue, RejectedExecutionHandler), `Callable<V>` & `Future<V>`, **`CompletableFuture`** async chaining (`supplyAsync`, `thenApply`, `thenCompose`, `allOf`), `ForkJoinPool` work-stealing, **Java 21 Virtual Threads (Project Loom)** platform vs carrier thread mounting & pinning. **2 SVGs + 6 Interview Q&As.** | [x] Researched & Rewritten (`1,632` words, JDK 21 + JEP 444/491 verified) |

---

## 4. Rewrite Execution Order

1. Cleanly replace the old 5 merged chapters in `java/` and update `subjects.js` as each module is built so the live **DevNotes Hub** always stays valid with zero broken links.
2. Build module-by-module starting with **Module 1 (Chapters 01–05)** and **Module 2 (Chapters 06–09)**, verifying every chapter against **Section 1 & Section 2** and running `verify_chapter.py` + `javac` checks.

---

## 5. Upcoming Modules (Ch 24–41): Chapter-Specific Accuracy Gates & Delivery Rule

> Treat every point below as **"verify before writing"** (via JLS/JDK docs + `javac`/`java` run), not as a fact to copy blindly.

- **Ch 24 (Wrappers & Autoboxing):** `Integer` cache default `-128..127` (`java.lang.Integer.IntegerCache.high` can raise upper bound); show `==` vs `.equals()` with `127` and `128` with real output; `NullPointerException` on unboxing `null`; overload resolution (`exact → widening → boxing → varargs`) + widen-then-box illegal case; attribute boxing/unboxing to `javac` (`valueOf`/`intValue`).
- **Ch 25 (Nested Classes):** `static` nested vs inner vs local vs anonymous; `outer.new Inner()`, hidden outer reference & memory-leak consequence; why local classes & lambdas capture effectively final variables; accurate differences between anonymous class and lambda (`this` meaning, class file generation).
- **Ch 26 (I/O, `Object`, `equals`/`hashCode`):** `Scanner.nextInt()` then `nextLine()` pitfall with real trace; `equals`/`hashCode` contract (reflexive, symmetric, transitive, consistent, non-null) and what breaks in `HashMap` if `hashCode` isn't overridden; overload-not-override trap `equals(Student)` vs `equals(Object)`; `clone()` shallow vs deep & why copy constructor is preferred; note that interfaces have no `Object` superclass yet expose `Object`'s public methods.
- **Ch 27 (Immutable Classes & Enums):** 5 rules with compiling defensive-copy example (constructor and getter both copy); `record` is shallowly immutable (verify); enum constructors implicitly `private`, enum singleton, `values()`, `ordinal()`, `valueOf` exceptions, `EnumSet`/`EnumMap`; never claim a class is immutable if it exposes a mutable field.
- **Ch 28 (Strings):** SCP location (heap since Java 7; verify); constant folding `"Ja" + "va"` vs runtime concatenation with exact `==` results; `intern()`; Compact Strings (JDK 9 Latin-1 `byte[]` vs UTF-16; verify flag); real immutability reasons (SCP sharing, cached `hashCode`, security, thread safety) without exaggeration; `String` vs `StringBuilder` vs `StringBuffer` with accurate thread-safety statement; solve Reverse, Palindrome, Anagram, First Non-Repeating Char in 6-step format with `null`/empty/Unicode edge cases.
- **Ch 29 (Generics):** Type erasure done by `javac` (not JVM); bridge methods; why `new T()`, primitives, and generic arrays fail; array covariance (`ArrayStoreException`) vs generic invariance; PECS with compiling `? extends` and `? super` examples; show unchecked warning case honestly.
- **Ch 30 (Lists & Iterators):** `ArrayList` growth (~1.5× in OpenJDK, not specified by API); fail-fast `ConcurrentModificationException` is best-effort, not guaranteed (show removing second-to-last element in `for-each` not throwing and explain); `LinkedList.get(i)` is `O(n)` and `ArrayList` often wins in practice; `Vector`/`Stack` legacy, `ArrayDeque` preferred.
- **Ch 31 (`HashMap`):** Index `(n - 1) & hash` with `h ^ (h >>> 16)` spreading; load factor `0.75`; resize doubles; treeify threshold `8` only when table capacity ≥ `64` (otherwise resizes), untreeify at `6` — state as OpenJDK implementation details, not spec guarantees; runnable mutable-key bug; compile-checked `LinkedHashMap` access-order LRU (`removeEldestEntry`); `ConcurrentHashMap` is CAS + per-bin synchronization (not "lock-free"; verify for version).
- **Ch 32 (Queues):** `offer`/`poll`/`peek` vs `add`/`remove`/`element` exceptions; `ArrayDeque` forbids `null`; `PriorityQueue` is a binary heap (iteration/`toString` NOT sorted; `offer`/`poll` `O(log n)`; `remove(Object)` `O(n)`); max-heap via `Collections.reverseOrder()`.
- **Ch 33 (`Comparable`/`Comparator`):** `a - b` overflow trap with failing example; `Integer.compare`; `Comparator.comparing().thenComparing()`; `TreeSet`/`TreeMap` use `compareTo` (not `equals`) so inconsistency changes behavior — show real output.
- **Ch 34 (Lambdas):** SAM rule; effectively final capture; `this` inside lambda vs anonymous class; all 4 method-reference kinds with compiling examples; `java.util.function` (`Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`, `UnaryOperator`).
- **Ch 35 (Streams & `Optional`):** Lazy evaluation via `peek`/print traces with real output; `map` vs `flatMap`; `Collectors.groupingBy`/`partitioningBy`/`toMap` (and `toMap` duplicate-key `IllegalStateException`); `orElse` always evaluates argument vs `orElseGet` (demonstrate with side-effect print); streams cannot be reused (`IllegalStateException`); don't call parallel streams "faster" — list pitfalls (shared mutable state, small data, blocking, common pool).
- **Ch 36 (Exceptions):** `Error` vs `Exception`; checked vs unchecked; `finally` runs after return value is computed and can override it (show output); `finally` doesn't run on `System.exit`; multi-catch; custom exceptions; `try-with-resources` closes in reverse order and records `getSuppressed()`; link overriding-method exception rules back to Ch 18.
- **Ch 37 (JVM Memory & GC):** Separate spec-defined runtime data areas from HotSpot implementation (generations, Eden/Survivor, G1); verify current default collector and conditions (G1 default since JDK 9 on server-class machines); don't claim `System.gc()` forces collection; Strong/Soft/Weak/Phantom references with runnable `WeakReference` example without over-promising output.
- **Ch 38 (Threads):** `start()` vs `run()` with printed thread name; 6 `Thread.State` values; `join`, `sleep`, `yield` semantics (`sleep` does not release locks); daemon threads; don't claim `Runnable` is "faster" (give real reasons: single inheritance, separation of task & execution).
- **Ch 39 (Synchronization):** `count++` is read-modify-write (demo result described as "usually less than N", never an exact number); `volatile` gives visibility + ordering (happens-before), not atomicity; `synchronized` instance vs static lock; deadlock with 4 Coffman conditions + lock-ordering fix; `wait`/`notify` inside `synchronized` and `while` loop (spurious wakeups), `IllegalMonitorStateException` otherwise.
- **Ch 40 (Locks & Atomics):** `ReentrantLock` with `unlock` in `finally`, `tryLock`, fairness trade-offs; `ReadWriteLock`; `StampedLock` optimistic read pattern (not reentrant — state it); CAS & ABA problem with `AtomicStampedReference`; `LongAdder` vs `AtomicLong` under contention.
- **Ch 41 (Executors & Virtual Threads):** `ThreadPoolExecutor` rule (threads beyond `corePoolSize` created only after work queue is full); `Callable`/`Future`; `CompletableFuture` (`supplyAsync`, `thenApply`, `thenCompose`, `allOf`, `exceptionally`/`handle`); Virtual Threads final in Java 21 (JEP 444), don't pool them, and give version-qualified pinning statement for `synchronized` (changed in JEP 491, Java 24 — verify exact version).
- **Module 4, 5, 6 Interview Banks:** Up to 10 questions each (theory + coding), every coding answer in the 6-step format, every code block compile-checked and output-verified.

### Delivery Rule
- Do **not** mark any chapter `[x] Done` until an **8-point self-review** is shown with `PASS` or `FAIL` for each item and every `FAIL` is fixed.
- If code cannot be compiled or run, state so explicitly instead of implying it was tested.

---

## 6. Zero-Compromise Depth & Quality Standard (Permanent Rule)

> Never deliver compressed cheatsheets or one-liner bullet summaries. Every chapter must be a **complete, self-contained, textbook-grade mastery guide** combining the strengths of top references:
> - **Oracle Java Tutorials / JLS:** Exact spec rules, terminology, and JEP version boundaries.
> - **Baeldung:** Complete, standalone, realistic Java examples (Banking, E-commerce, Spring Boot, Android — not just `Dog barks`) with "when to use vs. when NOT to use."
> - **Refactoring.Guru:** Show the painful **"Before"** naive design first, diagram the flaw, then show the clean **"After"** refactored design.
> - **GeeksforGeeks / Interview Guides:** 100% complete subtype checklists (never leave a subtype unnamed or uncoded), paper-ready examples, and exact output-prediction traps.

### Mandatory Checklist for Every Chapter (No Exceptions)
1. **Why & Real-Life Context First:** Start every chapter with *what breaks without this concept* and real-world software domains using it.
2. **100% Complete Taxonomy Checklist:** Every textbook type/subtype appears in a **master comparison table** AND has its own **dedicated runnable Java example** (e.g., all 9+ constructor types in Ch 11, all 5 inheritance types incl. Hybrid in Ch 16, all 6 Singleton variants in Ch 23, all 5 ways to create objects in Ch 10).
3. **Positive + Negative `javac` Verified Code:** Compile & execute every runnable snippet on the installed JDK (`21.0.13.1`) and paste **real printed output**. For classic illegal syntax mistakes (e.g., constructor overriding, weaker-access override, sibling `null` ambiguity, recursive constructor cycle), capture and show the **exact raw `javac` error message**. Use `BigDecimal` for money (`double` only if explicitly marked simplified).
4. **Line-by-Line Explanations:** Beneath every non-trivial code block, explain *why* key lines exist and attribute compile-time (`javac`) vs. runtime (JVM/JIT/GC) behavior correctly.
5. **Multiple Custom Inline `<svg>` Diagrams (2–4 per chapter):** Memory/Stack/Heap frames, LIFO call stacks, `vtable`/dispatch routes, UML/relationship spectra, and before/after refactors (`viewBox`, `max-width: 100%; height: auto;`).
6. **Human-Voice Interview Q&As + Follow-Ups (see Section 7 — supersedes the older 5-part box format):** Natural spoken explanation + inline JDK-21-verified code / paper sketch when helpful + realistic interviewer follow-up Q&As.
7. **Interactive UX Standard:** Every interview bank and chapter Q&A section must include **single-open accordion behavior**, **active card highlight** (`.is-open` + `:has`, orange `#ea580c` for Java, blue `#1d4ed8` for SQL), and **smooth scroll-to-start** (`scroll-margin-top: 18px`).

### OOP Deep Rebuild Tracker (Ch 10–23 & Ch 42)
| Chapter | Status | Notes |
| :--- | :--- | :--- |
| Ch 10 (OOP Foundations & 4 Pillars) | [x] Rebuilt &amp; Reordered | Fundamentals FIRST: POP vs OOP (`BigDecimal`), **What Is a Class?** (anatomy, 3 var scopes, `.java` rules, Blueprint SVG), **What Is an Object?** (Identity/State/Behavior, 3 phases, Class vs Object table, POJO/DTO/Entity/VO), Stack/Heap/GC SVG, 3 init styles + 5 creation ways, **4 Pillars map (10.6)**, 7-point Pure OOP, 6 deep 5-part Q&amp;As (`10.8`). |
| Ch 11 (Constructors & `this`) | [x] Rebuilt &amp; Lecture-verified | L13 checked; defaults vs local error, 9+ ctor types, 5-level telescoping, direct call error + Reflection, all 6 `this` uses, all 4 chaining patterns, 3 SVGs, JEP 513, 7 deep 5-part Q&amp;As (6,700+ words). |
| Ch 17 (Overloading & Method Hiding) | [x] Researched &amp; Rewritten | JLS &sect;15.12.2/Baeldung/GFG/`L17 Demo3` checked; 3-phase algorithm, **box-then-widen verified**, **widen-then-box + promo + varargs + null ambiguity** (`4` exact `javac 21` errors), `static`/`private`/`final`/field hiding, 2 SVGs, 6 deep 5-part Q&amp;As. |
| Ch 19 (Abstraction & Abstract Classes) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/`L17 Demo` checked; Before/After + full `BigDecimal` Template Method + `Animal/Mammal/Dog` + zero-abstract `BaseConfig`, 2 SVGs, 4 tables, dark `.box.danger pre` errors (`WeakAbsErr`, `InstantiateAbstractErr`, `IllegalAbstractCombosErr`), 6 deep 5-part Q&amp;As. |
| Ch 21 (Relationships & Composition) | [x] Researched & Rewritten | Baeldung/GFG/*Effective Java* Item 18/L21 `Demo/Demo2` checked; 6-row UML notation + Realization + subset note, multiplicity table (`1`/`0..1`/`*`/`1..*`/`m..n`), 1:N & bidirectional M:N w/ sync guard, 3 SVGs, `LeakyStudent` vs `SafeStudent`, Fragile Base Class (`6` vs `3`), full `ForwardingSet<E>` + SELF-problem/when-inheritance-fits box, `Stack` flaw, 6 deep 5-part Q&As (4,042 words). |
| Ch 23 (Design Patterns) | [x] Researched & Rewritten | Refactoring.Guru/Baeldung/*Effective Java* checked; all 6 Singleton variants (incl. `EnumSingleton.nextId()` thread-safety caveat) + **7-column matrix incl. Clone-Safe (`Enum.clone()` final)** + **all 3 live attack proofs** (Reflection, Serialization/`readResolve`, **Cloning attack/defense**), Simple Factory vs **true GoF Factory Method** (`NotificationCreator`) vs Abstract Factory + JDK examples, Builder w/ telescoping contrast, `BigDecimal` Strategy, 3 SVGs, 6 deep 5-part Q&As (3,376 words). |
| Ch 12 (Memory Layout & Copy) | [x] Researched &amp; Rewritten | Baeldung/GFG/L14 checked; standalone Alias/Shallow/Deep defs, 3-panel Heap SVG, 8-row matrix, Copy Ctor vs `clone()` vs Serialization table, 4 array copy ways + 2D trap, `CompressedOops` table in 12.3, JEP 450/519 (`2,780` words). |
| Ch 13 (`static` & `final`) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/L15 checked; all 4 `static` constructs coded, `static` on Heap in `Class`, 10-step init order, blank `final` + **constant folding**, 4 exact `javac 21` errors, `static` vs `final` table, `String[] args`, JEP 512 (`2,613` words). |
| Ch 14 (Encapsulation & Invariants) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/L16 checked; **Data Hiding vs Encapsulation vs Abstraction** table, 3 protection levels, `BigDecimal` `BankAccount`, `Date` leak vs `SafeEvent`, `unmodifiableList` leak vs `List.copyOf`, mutable `int[]` record trap, 3 SVGs, 6 deep 5-part Q&amp;As. |
| Ch 15 (Packages & Access Modifiers) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/L16 checked; Packages &amp; Classpath, folder SVG, 5 import forms, `AmbiguousImportErr`, `college.Teacher` + `college/school.Student` + `app.CrossPkgDemo` multi-pkg build, 4&times;5 matrix, `ProtTrapErr`, JPMS (`requires`/`exports`/`opens`), 6 deep 5-part Q&amp;As. |
| Ch 16 (Inheritance & `super`) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/L16 checked; **all 5 types incl. Hybrid** (`ElectricCar`), Diamond SVG + 2 exact `javac 21` errors, **What Is NOT Inherited** table, Field Hiding vs Overriding table, 3 `super` uses, `TrapChild.role=null`, 3 SVGs, 6 deep 5-part Q&amp;As. |
| Ch 18 (Runtime Polymorphism) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/`L17 Demo3` checked; overriding rules matrix + `BroadCheckedExcErr`, **Compile-Time vs Runtime table**, `vtable` SVG + **4 invoke opcodes**, `equals(Student)` overload trap, **Upcast/Downcast SVG** + Java 16+ pattern matching `instanceof`, dark `.box.danger pre` contrast, 6 deep 5-part Q&amp;As. |
| Ch 20 (Interfaces & Contracts) | [x] Researched &amp; Rewritten | Oracle/Baeldung/GFG/all 7 `L24` demos checked; **4-type method conflict matrix**, Constant Interface Before/After, `default`/`static`/`private`, Diamond `B.super.fun()` + `DiamondDefaultErr`, class-wins rule, Java 1.0&ndash;17 table, Marker/`@FunctionalInterface`/Sealed/**Nested interfaces**, 2 SVGs, 6 deep 5-part Q&amp;As. |
| Ch 22 (SOLID Principles) | [x] Researched & Rewritten | Baeldung/GFG/SOLID vs KISS-YAGNI checked; 5-principle smell/fix map, Before/After runnable JDK 21 code for **all 5** (3-way SRP + `InvoiceRepository`, OCP 2 classes + lambda 5%, LSP `50 vs 100` + `Bird`/`Ostrich` note, ISP `FatWorker` exception vs split, DIP `TightOrderAlert` vs injection), **Figure 22.3 DIP arrow-inversion SVG**, DIP vs DI vs IoC table, Rule of Three / `ServiceImpl` trade-offs, 3 SVGs, 3 tables, 6 deep 5-part Q&As (2,573 words). |
| Ch 42 Parts 1–3 (TCS Java Bank) | [x] Upgraded | Added 40 JDK-21-verified runnable code blocks (`11` in P1, `14` in P2, `15` in P3) &rarr; **60/60 cards across P1&ndash;P4** now have code blocks! |

---

## 7. Human-Voice Q&A & Follow-Up Rewrite Plan (Active Mandate)

> **Goal:** Rewrite every Q&A and interview question answer from **Chapter 01 through the end** (51 active HTML files, **396 active Q&A cards**; skipping legacy duplicate `chapter_05_oop_classes_constructors_this_pass_by_value.html` unless requested) so every answer reads like a real, well-prepared candidate explaining the concept naturally to an interviewer — **no rigid `1. / 2. / 3. / 4.` step boxes**, **no theatrical fluff**, and **no AI-sounding prose**.

### 7.1 Format Inside Every `.sol-body`
1. **Direct human opening (as detailed as the concept needs — no line cap):** Plain-English explanation the way you would actually speak right after the interviewer asks, taking as much space as it genuinely needs so nothing important is rushed or skipped.
2. **Code example or paper-style trace (whenever theory alone is hard to explain):**
   - Short (5–20 line), **JDK 21–verified** Java snippet inside `<div class="code-wrap">...` with `Copy Code` and real stdout comments — or a compact ASCII/paper sketch (`Stack -> Heap`) when memory/flow is easier to picture.
   - Walk through those lines naturally right below the code.
   - For purely conceptual questions where code would feel forced, stick to clear, thorough reasoning with a simple everyday analogy.
3. **Natural caveat / trade-off woven in:** Mention what trips people up or what breaks inside the flow (*"The catch people forget is..."*, *"Where this bites you is..."*) rather than a rigid `Common Mistake` box.
4. **Realistic Interviewer Follow-Ups (1–3 per question):**
   - Placed at the bottom of `.sol-body` inside `<div class="followups">` with `<span class="followups-label">Follow-ups an interviewer might ask next</span>` and `.fu-item` pairs (`.fu-q` + `.fu-a`, plus a tiny snippet when helpful).
   - Tied directly to what an interviewer actually pokes at next based on the answer you just gave.

### 7.2 Human-Tone Rules (Mandatory Checklist)
- **Target persona:** Sharp fresher/student preparing for TCS NQT/Ninja/Digital/Prime, Infosys, Wipro, Cognizant, Capgemini, etc.
- **No fake job war-stories:** Never invent *"last month in our microservice at work..."*. Anchor in real code, small examples, and verified JDK 21 behavior.
- **Banned AI buzzwords/transitions:** `delve`, `leverage`, `seamless`, `robust`, `tapestry`, `paramount`, `holistic`, `landscape`, `moreover`, `furthermore`, `game-changer`, `blazing`, `ingenious`, `mind-blowing`.
- **Use plain everyday phrasing:** `use`, `build`, `fix`, `breaks`, `catch`, `trade-off`, `actually`, `in short`.
- **Accuracy & HTML gates preserved:** Compile/run every new snippet on JDK `21.0.13.1` before editing HTML (or explicitly mark `not runtime-verified`); keep single-open accordion highlighting (`.q-card.is-open`), dark-terminal `<pre>` contrast, `Copy Code`, `table-scroll`, responsive SVGs, and pass `verify_oop_html.py`.

### 7.3 Lightweight CSS Styles (Added as Each Chapter Is Updated)
```css
.human-ans { font-size: 14.5px; line-height: 1.72; color: #1e293b; }
.human-ans p { margin: 0 0 12px; }
.human-ans .code-wrap { margin: 12px 0 14px; }
.paper-sketch {
  background: #f8fafc; border: 1px dashed #94a3b8; border-radius: 8px;
  padding: 12px 14px; font-family: 'JetBrains Mono', monospace; font-size: 12px;
  line-height: 1.55; color: #0f172a; overflow-x: auto; margin: 12px 0;
}
.followups {
  margin-top: 16px; padding-top: 14px; border-top: 1px dashed #cbd5e1;
}
.followups-label {
  font-size: 11.5px; font-weight: 800; text-transform: uppercase;
  letter-spacing: 0.05em; color: #475569; margin-bottom: 10px; display: block;
}
.fu-item {
  background: #f8fafc; border-left: 3px solid #64748b; border-radius: 0 8px 8px 0;
  padding: 10px 13px; margin-bottom: 9px;
}
.fu-q { font-weight: 700; color: #0f172a; font-size: 13.5px; margin-bottom: 4px; }
.fu-a { font-size: 13.5px; color: #334155; line-height: 1.62; margin: 0; }
```

### 7.4 Reference Sample (`==` vs. `.equals()`)
- **Main answer:** Plain-English comparison of addresses vs. content, tiny JDK-21-verified `new String("Java")` snippet (`false` / `true`), natural walkthrough, and custom `Student` caveat.
- **Follow-ups:**
  - *What happens with string literals (`"Java"` vs `"Java"`)?* &rarr; String Constant Pool reuse (`true`), plus why not to rely on `==` for content.
  - *Why do interviewers ask about `hashCode()` right after `equals()`?* &rarr; `HashMap`/`HashSet` bucket lookup contract.
  - *What if you write `equals(Student s)` instead of `equals(Object o)`?* &rarr; Overload vs override trap caught by `@Override`.

### 7.5 Phase-by-Phase Execution Tracker (`51` Active Files, `396` Q&As)
| Phase | Files | Q&As | Status |
| :- | :--- | :-: | :--- |
| **Phase 1** | Ch 01–05 *(skip legacy duplicate `chapter_05_oop_classes_constructors_this_pass_by_value.html`)* | 30 | `[x] ALL PASS (30/30)` |
| **Phase 2** | Ch 06–09 (1D Arrays, 2D Arrays, Methods, Recursion) | 24 *(+14 coding cards untouched)* | `[x] ALL PASS (24/24)` |
| **Phase 3** | Ch 10–16 (OOP Foundations &rarr; Inheritance & `super`) | 43 | `[x] ALL PASS (43/43)` |
| **Phase 4** | Ch 17–23 (Polymorphism &rarr; Design Patterns) | 42 | `[x] ALL PASS (42/42)` |
| **Phase 5** | Ch 24–33 (Wrappers &rarr; `Comparable`/`Comparator`) | 57 | `[x] ALL PASS (57/57)` |
| **Phase 6** | Ch 34–41 (Lambdas &rarr; Virtual Threads) | 46 | `[x] ALL PASS (46/46)` |
| **Phase 7** | Ch 42 Parts 1–4 (TCS Java Interview Bank) | 60 | `[x] ALL PASS (60/60)` |
| **Phase 8** | Module 01–06 Interview Banks | 70 *(+10 M1/M2 coding cards w/o `sol-part`)* | `[x] ALL PASS (70/70)` |
| **Total** | **51 active files** *(+1 skipped legacy duplicate)* | **372 upgraded `.sol-body` Q&amp;As** | `[x] ALL PASS (51/51 files)` |
