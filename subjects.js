// Central registry of all subjects & chapters for your Personal Learning Hub.
// To add a new subject (e.g. Python, DSA, Git), add a new entry to SUBJECTS below
// and place its HTML chapter files inside its own folder.

window.LEARNING_HUB_SUBJECTS = [
  {
    id: "dart",
    name: "Dart & Flutter",
    shortName: "Dart",
    icon: "🎯",
    badge: "Dart 3.x",
    accent: "#2563eb",
    accentSoft: "#eff6ff",
    tagline: "Language Fundamentals, OOP Architecture, Concurrency, Isolates & Testing",
    megabookUrl: "dart/all_in_one_master_textbook.html",
    groups: [
      {
        title: "Course 0: Language Fundamentals",
        chapters: [
          {
            id: "c0",
            badge: "Language Core",
            badgeColor: "#2563eb",
            title: "Course 0: Dart Language Fundamentals",
            shortTitle: "Course 0: Fundamentals",
            subtitle: "Tooling, JIT/AOT, Type Soundness, Null Safety, Collections, Functions, Patterns & Exceptions",
            lessons: "Modules 1–7",
            file: "dart/course0_language_fundamentals_chapter.html"
          }
        ]
      },
      {
        title: "Course 1: Object-Oriented Programming",
        chapters: [
          {
            id: "c1_p1",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 1: Classes, Objects & Members",
            shortTitle: "Part 1: Classes & Objects",
            subtitle: "Classes, Object State, Identity, Instance vs Static, Dot & Cascade Operators",
            lessons: "Lessons 1–8",
            file: "dart/part1_classes_objects_members.html"
          },
          {
            id: "c1_p2_ch",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 2: Constructors & Object Initialization",
            shortTitle: "Part 2: Constructors",
            subtitle: "Default, Parameterized, Named, Factory, const, Chaining & Initializer Lists",
            lessons: "Lessons 9–19",
            file: "dart/part2_constructors_chapter.html"
          },
          {
            id: "c1_p2_rev",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 2 Revision: Constructors & Traps",
            shortTitle: "Part 2: Revision & Traps",
            subtitle: "Deep Dive, Edge Cases, Late Fields & Initialization Traps",
            lessons: "Revision & Traps",
            file: "dart/part2_constructors_revision.html"
          },
          {
            id: "c1_p3",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 3: Fields, Getters, Setters & Methods",
            shortTitle: "Part 3: Fields & Getters",
            subtitle: "Encapsulation, Computed Properties, Library Privacy, == and hashCode",
            lessons: "Lessons 20–28",
            file: "dart/part3_fields_methods_revision.html"
          },
          {
            id: "c1_p4",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 4: Operators & Advanced Features",
            shortTitle: "Part 4: Operators & Generics",
            subtitle: "Operator Overloading, Generics, Class Modifiers & Immutability",
            lessons: "Lessons 29–34",
            file: "dart/part4_advanced_features_revision.html"
          },
          {
            id: "c1_p5",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 5: Inheritance & Polymorphism",
            shortTitle: "Part 5: Inheritance",
            subtitle: "extends, super, Dynamic Dispatch, Object Hierarchy & covariant",
            lessons: "Lessons 35–42",
            file: "dart/part5_inheritance_polymorphism_revision.html"
          },
          {
            id: "c1_p6",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 6: Abstraction & Interfaces",
            shortTitle: "Part 6: Abstraction",
            subtitle: "Abstract Classes, Implicit Interfaces, Multiple Interfaces & Clean Architecture",
            lessons: "Lessons 43–50",
            file: "dart/part6_abstraction_interfaces_revision.html"
          },
          {
            id: "c1_p7",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 7: Mixins, Extensions & Diamond Problem",
            shortTitle: "Part 7: Mixins & Extensions",
            subtitle: "with, on Constraints, Extension Methods & Diamond Resolution Order",
            lessons: "Lessons 51–59",
            file: "dart/part7_mixins_extensions_diamond_revision.html"
          },
          {
            id: "c1_p8",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 8: Singletons, Patterns & Architecture",
            shortTitle: "Part 8: Architecture & Patterns",
            subtitle: "Singletons, GetIt DI, Composition vs Inheritance, 4 Pillars & Real Flutter Layers",
            lessons: "Lessons 60–67",
            file: "dart/part8_singleton_patterns_architecture_revision.html"
          }
        ]
      },
      {
        title: "Course 2: Async, Iterables & Concurrency",
        chapters: [
          {
            id: "c2_p1",
            badge: "Concurrency",
            badgeColor: "#059669",
            title: "Course 2 · Part 1: Concurrency, Event Loop & Isolates",
            shortTitle: "Part 1: Event Loop & Isolates",
            subtitle: "Single-Threaded Model, Microtask Queue, Isolate Handshakes, Isolate.run & Background Workers",
            lessons: "Lessons 68–74",
            file: "dart/course2_part1_concurrency_isolates_chapter.html"
          },
          {
            id: "c2_p2",
            badge: "Concurrency",
            badgeColor: "#059669",
            title: "Course 2 · Part 2: Synchronous Iterables & Generators",
            shortTitle: "Part 2: Iterables & Generators",
            subtitle: "Iterable vs Iterator, Collection Pipelines, Custom Sequences, sync* & yield*",
            lessons: "Lessons 75–79",
            file: "dart/course2_part2_iterables_generators_chapter.html"
          },
          {
            id: "c2_p3",
            badge: "Concurrency",
            badgeColor: "#059669",
            title: "Course 2 · Part 3: Futures, Streams & Async Generators",
            shortTitle: "Part 3: Futures & Streams",
            subtitle: "Future Scheduling, async/await Desugaring, Streams, Controllers, Subscriptions, async* & yield*",
            lessons: "Lessons 80–87",
            file: "dart/course2_part3_futures_streams_chapter.html"
          }
        ]
      },
      {
        title: "Course 3: Professional Testing in Dart & Flutter",
        chapters: [
          {
            id: "c3_p1",
            badge: "Testing",
            badgeColor: "#db2777",
            title: "Course 3 · Part 1: Testing Fundamentals, Unit & Mocks",
            shortTitle: "Part 1: Unit Testing & Mocks",
            subtitle: "Testing Pyramid, test(), expect(), Matchers, async testing, mocktail & Test Doubles",
            lessons: "Lessons 88–90",
            file: "dart/course3_part1_testing_fundamentals_chapter.html"
          },
          {
            id: "c3_p2",
            badge: "Testing",
            badgeColor: "#db2777",
            title: "Course 3 · Part 2: State Management & Widget Testing",
            shortTitle: "Part 2: BLoC & Widget Testing",
            subtitle: "bloc_test, Pure State Transitions, testWidgets, Finders, pump vs pumpAndSettle, Mock DI",
            lessons: "Lessons 91–93",
            file: "dart/course3_part2_bloc_widget_testing_chapter.html"
          },
          {
            id: "c3_p3",
            badge: "Testing",
            badgeColor: "#db2777",
            title: "Course 3 · Part 3: Integration, E2E & Code Coverage",
            shortTitle: "Part 3: Integration & Coverage",
            subtitle: "Multi-Screen Integration, E2E Workflows, LCOV Coverage, Line vs Branch Gates & CI/CD",
            lessons: "Lessons 94–96",
            file: "dart/course3_part3_integration_e2e_coverage_chapter.html"
          }
        ]
      }
    ]
  },
  {
    id: "sql",
    name: "MySQL 8.4 SQL",
    shortName: "SQL",
    icon: "🗄️",
    badge: "MySQL 8.4 LTS",
    accent: "#0d9488",
    accentSoft: "#f0fdfa",
    tagline: "Execution Lifecycle, Joins, CTEs, Window Functions, Tuning & 75-Q Interview Mastery",
    megabookUrl: null,
    groups: [
      {
        title: "Module 1: Foundations & Schema Design",
        chapters: [
          {
            id: "sql_01",
            badge: "Foundations",
            badgeColor: "#1d4ed8",
            title: "Chapter 01: Foundations, Execution Lifecycle, NULL (3VL) & CASE",
            shortTitle: "Ch 01: Foundations & NULL",
            subtitle: "10-Step Execution Order, Three-Valued Logic (3VL), Operators, Filtering, Sorting & CASE",
            lessons: "Chapter 01",
            file: "sql/chapter_01_mysql_8_4_lts_foundations_execution_lifecycle_null_3vl_case.html"
          },
          {
            id: "sql_02",
            badge: "Schema",
            badgeColor: "#1d4ed8",
            title: "Chapter 02: Relational Schema Design, Constraints & Normalization",
            shortTitle: "Ch 02: Schema & Normalization",
            subtitle: "Keys, Foreign Key Actions, CHECK Constraints, 1NF–BCNF Normalization & Data Types",
            lessons: "Chapter 02",
            file: "sql/chapter_02_relational_schema_design_constraints_normalization_mysql_8_4_lts_mastery_guide.html"
          }
        ]
      },
      {
        title: "Module 2: Joins, Subqueries, CTEs & Analytics",
        chapters: [
          {
            id: "sql_03",
            badge: "Querying",
            badgeColor: "#0d9488",
            title: "Chapter 03: SQL Joins, LATERAL Joins & Set Operators",
            shortTitle: "Ch 03: Joins & Set Ops",
            subtitle: "INNER, LEFT/RIGHT, CROSS, Self-Joins, LATERAL Derived Tables, UNION & INTERSECT/EXCEPT",
            lessons: "Chapter 03",
            file: "sql/chapter_03_sql_joins_lateral_joins_set_operators_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_04",
            badge: "Querying",
            badgeColor: "#0d9488",
            title: "Chapter 04: SQL Subqueries — Types, Clauses & DML Operations",
            shortTitle: "Ch 04: Subqueries & DML",
            subtitle: "Scalar, Row, Table, Correlated Subqueries, EXISTS vs IN, Derived Tables & DML",
            lessons: "Chapter 04",
            file: "sql/chapter_04_sql_subqueries_types_clauses_dml_operations_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_05",
            badge: "Analytics",
            badgeColor: "#0d9488",
            title: "Chapter 05: Common Table Expressions (WITH) & Recursive SQL",
            shortTitle: "Ch 05: CTEs & Recursive SQL",
            subtitle: "Non-Recursive CTEs, Chaining, Hierarchical Trees, Graph Traversal & Cycle Detection",
            lessons: "Chapter 05",
            file: "sql/chapter_05_common_table_expressions_with_recursive_sql_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_06",
            badge: "Analytics",
            badgeColor: "#0d9488",
            title: "Chapter 06: Window Functions & Frame Clauses",
            shortTitle: "Ch 06: Window Functions",
            subtitle: "OVER, PARTITION BY, ROW_NUMBER/RANK/DENSE_RANK, LAG/LEAD, ROWS vs RANGE Frames",
            lessons: "Chapter 06",
            file: "sql/chapter_06_window_functions_frame_clauses_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_07",
            badge: "Reporting",
            badgeColor: "#0d9488",
            title: "Chapter 07: Data Pivoting (Rows ↔ Columns) & WITH ROLLUP Reporting",
            shortTitle: "Ch 07: Pivoting & ROLLUP",
            subtitle: "Conditional Aggregation Pivots, Unpivoting, GROUPING(), Subtotals & Grand Totals",
            lessons: "Chapter 07",
            file: "sql/chapter_07_data_pivoting_rows_columns_with_rollup_reporting_mysql_8_4_lts_mastery_guide.html"
          }
        ]
      },
      {
        title: "Module 3: Programmability, Tuning & Mastery",
        chapters: [
          {
            id: "sql_08",
            badge: "Architecture",
            badgeColor: "#6d28d9",
            title: "Chapter 08: SQL Views, Security Rules & Materialized View Patterns",
            shortTitle: "Ch 08: Views & Security",
            subtitle: "Updatable Views, WITH CHECK OPTION, Row/Column Security & Summary Table Refresh",
            lessons: "Chapter 08",
            file: "sql/chapter_08_sql_views_security_rules_materialized_view_patterns_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_09",
            badge: "Automation",
            badgeColor: "#6d28d9",
            title: "Chapter 09: Stored Procedures, User-Defined Functions & Triggers",
            shortTitle: "Ch 09: Procedures & Triggers",
            subtitle: "IN/OUT/INOUT Parameters, Cursors, Deterministic UDFs, BEFORE/AFTER Triggers & Traps",
            lessons: "Chapter 09",
            file: "sql/chapter_09_stored_procedures_user_defined_functions_triggers_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_10",
            badge: "Performance",
            badgeColor: "#be123c",
            title: "Chapter 10: Query Performance, Indexes, EXPLAIN & Transactions",
            shortTitle: "Ch 10: Indexes & Transactions",
            subtitle: "B+Tree Indexes, Covering & Composite Indexes, EXPLAIN ANALYZE, ACID, MVCC & Isolation Levels",
            lessons: "Chapter 10",
            file: "sql/chapter_10_query_performance_indexes_explain_transactions_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_11",
            badge: "Interview",
            badgeColor: "#b45309",
            title: "Chapter 11: Top 10 Classic SQL Interview Patterns",
            shortTitle: "Ch 11: Top 10 Patterns",
            subtitle: "Top-N Per Group, Gaps & Islands, Retention/Cohorts, Running Totals, Deduplication & Streaks",
            lessons: "Chapter 11",
            file: "sql/chapter_11_top_10_classic_sql_interview_patterns_mysql_8_4_lts_mastery_guide.html"
          },
          {
            id: "sql_12",
            badge: "Lab & Revision",
            badgeColor: "#15803d",
            title: "Chapter 12: Unified Master Lab Setup Script & Grand Revision Sheet",
            shortTitle: "Ch 12: Master Lab & Revision",
            subtitle: "Complete Unified MySQL 8.4 Lab Dataset & End-to-End Grand Cheatsheet",
            lessons: "Chapter 12",
            file: "sql/chapter_12_unified_master_lab_setup_script_grand_revision_sheet_mysql_8_4_lts_mastery_guide.html"
          }
        ]
      },
      {
        title: "Module 4: 75-Q SQL Interview Pack (Chapter 13)",
        chapters: [
          {
            id: "sql_13_p1",
            badge: "Interview Pack",
            badgeColor: "#b45309",
            title: "Chapter 13 · Part 1: LeetCode + TCS / Infosys SQL Questions (Q01–Q10)",
            shortTitle: "Ch 13 P1: LeetCode & TCS (Q01–Q10)",
            subtitle: "Core LeetCode, TCS & Infosys SQL interview questions Q01–Q10 in MySQL 8.4 LTS",
            lessons: "Q01–Q10",
            file: "sql/chapter_13_part_1_of_5_leetcode_tcs_infosys_sql_interview_questions_q01_q10.html"
          },
          {
            id: "sql_13_p2",
            badge: "Interview Pack",
            badgeColor: "#b45309",
            title: "Chapter 13 · Part 2: TCS Prime, Infosys DSE & Citibank SQL Pack (Q11–Q20)",
            shortTitle: "Ch 13 P2: TCS Prime & Citi (Q11–Q20)",
            subtitle: "LeetCode, TCS Prime, Infosys DSE & Citibank SQL interview pack Q11–Q20",
            lessons: "Q11–Q20",
            file: "sql/chapter_13_part_2_of_8_leetcode_tcs_prime_infosys_dse_citibank_sql_pack_q11_q20.html"
          },
          {
            id: "sql_13_p3",
            badge: "Window Pack",
            badgeColor: "#b45309",
            title: "Chapter 13 · Part 3: Window Functions — Amazon, Meta, Flipkart, Zomato & Citi (Q21–Q30)",
            shortTitle: "Ch 13 P3: Window Functions (Q21–Q30)",
            subtitle: "Window functions mastery pack across Amazon, Meta, Flipkart, Zomato & Citibank",
            lessons: "Q21–Q30",
            file: "sql/chapter_13_part_3_of_8_window_functions_mastery_amazon_meta_flipkart_zomato_citibank_sql_pack_q21_q30_mysql_8_4_lts.html"
          },
          {
            id: "sql_13_p4",
            badge: "Analytics Pack",
            badgeColor: "#b45309",
            title: "Chapter 13 · Part 4: CTEs, Retention Cohorts, Active Users & Multi-Join Analytics (Q31–Q40)",
            shortTitle: "Ch 13 P4: CTEs & Cohorts (Q31–Q40)",
            subtitle: "CTEs, retention cohorts, DAU/MAU active users & multi-join analytics questions",
            lessons: "Q31–Q40",
            file: "sql/chapter_13_part_4_of_8_ctes_retention_cohorts_active_users_multi_join_analytics_q31_q40_mysql_8_4_lts.html"
          },
          {
            id: "sql_13_p5",
            badge: "FAANG Hard",
            badgeColor: "#be123c",
            title: "Chapter 13 · Part 5: FAANG Hard SQL Interview Guide (Q41–Q50)",
            shortTitle: "Ch 13 P5: FAANG Hard (Q41–Q50)",
            subtitle: "Hard-tier FAANG SQL interview questions with step-by-step MySQL 8.4 solutions",
            lessons: "Q41–Q50",
            file: "sql/chapter_13_part_5_of_8_faang_hard_sql_interview_guide_q41_q50_mysql_8_4_lts.html"
          },
          {
            id: "sql_13_p6",
            badge: "Company Pack",
            badgeColor: "#6d28d9",
            title: "Chapter 13 · Part 6: Original 25 Company Pack Upgraded — Set 1 (Q51–Q60)",
            shortTitle: "Ch 13 P6: Company Set 1 (Q51–Q60)",
            subtitle: "Original 25 company interview pack upgraded to LeetCode format — Q51–Q60",
            lessons: "Q51–Q60",
            file: "sql/chapter_13_part_6_of_8_original_25_company_pack_upgraded_q51_q60_mysql_8_4_lts.html"
          },
          {
            id: "sql_13_p7",
            badge: "Company Pack",
            badgeColor: "#6d28d9",
            title: "Chapter 13 · Part 7: Original 25 Company Pack Upgraded — Set 2 (Q61–Q70)",
            shortTitle: "Ch 13 P7: Company Set 2 (Q61–Q70)",
            subtitle: "Original 25 company interview pack upgraded to LeetCode format — Q61–Q70",
            lessons: "Q61–Q70",
            file: "sql/chapter_13_part_7_of_8_original_25_company_pack_upgraded_q61_q70_mysql_8_4_lts.html"
          },
          {
            id: "sql_13_p8",
            badge: "Grand Finale",
            badgeColor: "#15803d",
            title: "Chapter 13 · Part 8: Company Classics (Q71–Q75) & Grand 75-Q Master Pattern Index",
            shortTitle: "Ch 13 P8: Finale & 75-Q Index (Q71–Q75)",
            subtitle: "Final company classics Q71–Q75 plus the Grand 75-Question Master Pattern Index",
            lessons: "Q71–Q75 + Index",
            file: "sql/chapter_13_part_8_of_8_grand_finale_company_classics_q71_q75_grand_75_q_master_index.html"
          }
        ]
      }
    ]
  },
  {
    id: "java",
    name: "Java & OOP",
    shortName: "Java",
    icon: "☕",
    badge: "Java 21 LTS",
    accent: "#ea580c",
    accentSoft: "#fff7ed",
    tagline: "Core Java Internals, Complete OOP Mastery, Relationships, SOLID & Design Patterns",
    megabookUrl: null,
    groups: [
      {
        title: "Module 1: Java Foundations & Control Flow",
        chapters: [
          {
            id: "java_01",
            badge: "Ch 01 · L01–02",
            badgeColor: "#ea580c",
            title: "Chapter 01: Why Java, Bytecode (WORA), JVM, JRE, JDK & JIT",
            shortTitle: "Ch 01: JVM, JRE, JDK & JIT",
            subtitle: "Platform = CPU + OS, C/C++ vs Java Bytecode, Interpreter + JIT, javap -c & Java 21 Updates",
            lessons: "Lectures 01–02",
            file: "java/chapter_01_java_foundations_jvm_jre_jdk_jit.html"
          },
          {
            id: "java_02",
            badge: "Ch 02 · L03–04",
            badgeColor: "#0d9488",
            title: "Chapter 02: Primitives, Keywords vs. Literals, 2's Complement & IEEE 754",
            shortTitle: "Ch 02: Primitives & IEEE 754",
            subtitle: "51 Keywords vs 3 Literals, Binary/Octal/Hex, 8 Primitives, 2's Complement (-128..+127) & BigDecimal",
            lessons: "Lectures 03–04",
            file: "java/chapter_02_primitives_number_systems_2s_complement_ieee754.html"
          },
          {
            id: "java_03",
            badge: "Ch 03 · L05–06",
            badgeColor: "#1d4ed8",
            title: "Chapter 03: Type Casting, Promotion Rules, Operators & Bitwise Shifts",
            shortTitle: "Ch 03: Casting & Operators",
            subtitle: "Widening/Narrowing, 4 Promotion Rules, Compound +=, Short-Circuit &&/||, Bitwise Shifts & XOR Swap",
            lessons: "Lectures 05–06",
            file: "java/chapter_03_casting_type_promotion_operators_bitwise.html"
          },
          {
            id: "java_04",
            badge: "Ch 04 · L07",
            badgeColor: "#6d28d9",
            title: "Chapter 04: Control Flow Part 1 — Conditionals, Switch & Pattern Matching",
            shortTitle: "Ch 04: Conditionals & Switch",
            subtitle: "if-else-if Ladders, Dangling else, javac tableswitch vs lookupswitch & Java 21 Pattern Matching",
            lessons: "Lecture 07",
            file: "java/chapter_04_control_flow_selection_switch_pattern_matching.html"
          },
          {
            id: "java_05",
            badge: "Ch 05 · L08",
            badgeColor: "#b45309",
            title: "Chapter 05: Control Flow Part 2 — Loops, Patterns & TCS Number Logic",
            shortTitle: "Ch 05: Loops & TCS Math",
            subtitle: "while/do-while/for/for-each, Labeled Jumps, Pattern Blueprint & Overflow-Safe TCS Math Loops",
            lessons: "Lecture 08",
            file: "java/chapter_05_loops_patterns_and_tcs_number_logic.html"
          },
          {
            id: "java_m1_bank",
            badge: "Module 1 · 10 Q&As",
            badgeColor: "#be123c",
            title: "Module 1 Interview Bank: 10 Real-Time TCS & Big-Tech Questions",
            shortTitle: "M1 Interview Bank (10 Q&As)",
            subtitle: "5 Theory Deep-Dives + 5 Verified 6-Step Coding Solutions (Prime, Palindrome, Set Bits, XOR, Strong)",
            lessons: "TCS & Product Prep",
            file: "java/module_01_interview_bank.html"
          }
        ]
      },
      {
        title: "Module 2: Arrays, Memory & Functions",
        chapters: [
          {
            id: "java_06",
            badge: "Ch 06 · L09–10 P1",
            badgeColor: "#0d9488",
            title: "Chapter 06: 1D Arrays, Linear RAM Internals & Interview Patterns",
            shortTitle: "Ch 06: 1D Arrays & Memory",
            subtitle: "Heap Allocation, Base + Size × i, CPU Cache, Pass-by-Value & 5 Solved Array Problems (Brute Force → Optimal)",
            lessons: "Lectures 09–10 (P1)",
            file: "java/chapter_06_1d_arrays_ram_internals_and_interview_problems.html"
          },
          {
            id: "java_07",
            badge: "Ch 07 · L09–10 P2",
            badgeColor: "#1d4ed8",
            title: "Chapter 07: 2D, Jagged & 3D Arrays — Linear RAM & Matrix Problems",
            shortTitle: "Ch 07: 2D, Jagged & 3D Arrays",
            subtitle: "Why RAM Is 1D Linear, Row-Major vs Java Array of References, Jagged/3D & Solved Matrix Problems",
            lessons: "Lectures 09–10 (P2)",
            file: "java/chapter_07_2d_jagged_3d_arrays_and_matrix_problems.html"
          },
          {
            id: "java_08",
            badge: "Ch 08 · L11 P1",
            badgeColor: "#6d28d9",
            title: "Chapter 08: Functions (Methods), Overloading, Varargs & Pass-by-Value",
            shortTitle: "Ch 08: Methods & Pass-by-Value",
            subtitle: "4 Signatures, Overloading Rules, Scope, Varargs (int...) & Solved Math Methods (GCD/LCM, Fast Power)",
            lessons: "Lecture 11 (P1)",
            file: "java/chapter_08_methods_overloading_scope_varargs_pass_by_value.html"
          },
          {
            id: "java_09",
            badge: "Ch 09 · L11 P2",
            badgeColor: "#ea580c",
            title: "Chapter 09: Call Stack & Recursion Mastery",
            shortTitle: "Ch 09: Call Stack & Recursion",
            subtitle: "LIFO Stack Frames, Base Case vs StackOverflowError, fib(0)=0 O(2^n) Tree vs O(n) Iter & Solved Problems",
            lessons: "Lecture 11 (P2)",
            file: "java/chapter_09_call_stack_and_recursion_mastery.html"
          },
          {
            id: "java_m2_bank",
            badge: "Module 2 · 10 Q&As",
            badgeColor: "#be123c",
            title: "Module 2 Interview Bank: 10 Real-Time TCS & Big-Tech Questions",
            shortTitle: "M2 Interview Bank (10 Q&As)",
            subtitle: "5 Theory Deep-Dives + 5 Verified Coding Solutions (Move Zeroes, Kadane, Dutch Flag, Two Sum, Missing XOR)",
            lessons: "TCS & Product Prep",
            file: "java/module_02_interview_bank.html"
          }
        ]
      }
    ]
  }
];
