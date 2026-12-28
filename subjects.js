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
    tagline:
      "Language Fundamentals, OOP Architecture, Concurrency, Isolates & Testing",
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
            subtitle:
              "Tooling, JIT/AOT, Type Soundness, Null Safety, Collections, Functions, Patterns & Exceptions",
            lessons: "Modules 1–7",
            file: "dart/course0_language_fundamentals_chapter.html",
          },
        ],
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
            subtitle:
              "Classes, Object State, Identity, Instance vs Static, Dot & Cascade Operators",
            lessons: "Lessons 1–8",
            file: "dart/part1_classes_objects_members.html",
          },
          {
            id: "c1_p2_ch",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 2: Constructors & Object Initialization",
            shortTitle: "Part 2: Constructors",
            subtitle:
              "Default, Parameterized, Named, Factory, const, Chaining & Initializer Lists",
            lessons: "Lessons 9–19",
            file: "dart/part2_constructors_chapter.html",
          },
          {
            id: "c1_p2_rev",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 2 Revision: Constructors & Traps",
            shortTitle: "Part 2: Revision & Traps",
            subtitle:
              "Deep Dive, Edge Cases, Late Fields & Initialization Traps",
            lessons: "Revision & Traps",
            file: "dart/part2_constructors_revision.html",
          },
          {
            id: "c1_p3",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 3: Fields, Getters, Setters & Methods",
            shortTitle: "Part 3: Fields & Getters",
            subtitle:
              "Encapsulation, Computed Properties, Library Privacy, == and hashCode",
            lessons: "Lessons 20–28",
            file: "dart/part3_fields_methods_revision.html",
          },
          {
            id: "c1_p4",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 4: Operators & Advanced Features",
            shortTitle: "Part 4: Operators & Generics",
            subtitle:
              "Operator Overloading, Generics, Class Modifiers & Immutability",
            lessons: "Lessons 29–34",
            file: "dart/part4_advanced_features_revision.html",
          },
          {
            id: "c1_p5",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 5: Inheritance & Polymorphism",
            shortTitle: "Part 5: Inheritance",
            subtitle:
              "extends, super, Dynamic Dispatch, Object Hierarchy & covariant",
            lessons: "Lessons 35–42",
            file: "dart/part5_inheritance_polymorphism_revision.html",
          },
          {
            id: "c1_p6",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 6: Abstraction & Interfaces",
            shortTitle: "Part 6: Abstraction",
            subtitle:
              "Abstract Classes, Implicit Interfaces, Multiple Interfaces & Clean Architecture",
            lessons: "Lessons 43–50",
            file: "dart/part6_abstraction_interfaces_revision.html",
          },
          {
            id: "c1_p7",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 7: Mixins, Extensions & Diamond Problem",
            shortTitle: "Part 7: Mixins & Extensions",
            subtitle:
              "with, on Constraints, Extension Methods & Diamond Resolution Order",
            lessons: "Lessons 51–59",
            file: "dart/part7_mixins_extensions_diamond_revision.html",
          },
          {
            id: "c1_p8",
            badge: "OOP Core",
            badgeColor: "#7c3aed",
            title: "Course 1 · Part 8: Singletons, Patterns & Architecture",
            shortTitle: "Part 8: Architecture & Patterns",
            subtitle:
              "Singletons, GetIt DI, Composition vs Inheritance, 4 Pillars & Real Flutter Layers",
            lessons: "Lessons 60–67",
            file: "dart/part8_singleton_patterns_architecture_revision.html",
          },
        ],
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
            subtitle:
              "Single-Threaded Model, Microtask Queue, Isolate Handshakes, Isolate.run & Background Workers",
            lessons: "Lessons 68–74",
            file: "dart/course2_part1_concurrency_isolates_chapter.html",
          },
          {
            id: "c2_p2",
            badge: "Concurrency",
            badgeColor: "#059669",
            title: "Course 2 · Part 2: Synchronous Iterables & Generators",
            shortTitle: "Part 2: Iterables & Generators",
            subtitle:
              "Iterable vs Iterator, Collection Pipelines, Custom Sequences, sync* & yield*",
            lessons: "Lessons 75–79",
            file: "dart/course2_part2_iterables_generators_chapter.html",
          },
          {
            id: "c2_p3",
            badge: "Concurrency",
            badgeColor: "#059669",
            title: "Course 2 · Part 3: Futures, Streams & Async Generators",
            shortTitle: "Part 3: Futures & Streams",
            subtitle:
              "Future Scheduling, async/await Desugaring, Streams, Controllers, Subscriptions, async* & yield*",
            lessons: "Lessons 80–87",
            file: "dart/course2_part3_futures_streams_chapter.html",
          },
        ],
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
            subtitle:
              "Testing Pyramid, test(), expect(), Matchers, async testing, mocktail & Test Doubles",
            lessons: "Lessons 88–90",
            file: "dart/course3_part1_testing_fundamentals_chapter.html",
          },
          {
            id: "c3_p2",
            badge: "Testing",
            badgeColor: "#db2777",
            title: "Course 3 · Part 2: State Management & Widget Testing",
            shortTitle: "Part 2: BLoC & Widget Testing",
            subtitle:
              "bloc_test, Pure State Transitions, testWidgets, Finders, pump vs pumpAndSettle, Mock DI",
            lessons: "Lessons 91–93",
            file: "dart/course3_part2_bloc_widget_testing_chapter.html",
          },
          {
            id: "c3_p3",
            badge: "Testing",
            badgeColor: "#db2777",
            title: "Course 3 · Part 3: Integration, E2E & Code Coverage",
            shortTitle: "Part 3: Integration & Coverage",
            subtitle:
              "Multi-Screen Integration, E2E Workflows, LCOV Coverage, Line vs Branch Gates & CI/CD",
            lessons: "Lessons 94–96",
            file: "dart/course3_part3_integration_e2e_coverage_chapter.html",
          },
        ],
      },
    ],
  },
  {
    id: "sql",
    name: "MySQL 8.4 SQL",
    shortName: "SQL",
    icon: "🗄️",
    badge: "MySQL 8.4 LTS",
    accent: "#0d9488",
    accentSoft: "#f0fdfa",
    tagline:
      "Execution Lifecycle, Joins, CTEs, Window Functions, Tuning & 75-Q Interview Mastery",
    megabookUrl: null,
    groups: [
      {
        title: "Module 1: Foundations & Schema Design",
        chapters: [
          {
            id: "sql_01",
            badge: "Foundations",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 01: Foundations, Execution Lifecycle, NULL (3VL) & CASE",
            shortTitle: "Ch 01: Foundations & NULL",
            subtitle:
              "10-Step Execution Order, Three-Valued Logic (3VL), Operators, Filtering, Sorting & CASE",
            lessons: "Chapter 01",
            file: "sql/chapter_01_mysql_8_4_lts_foundations_execution_lifecycle_null_3vl_case.html",
          },
          {
            id: "sql_02",
            badge: "Schema",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 02: Relational Schema Design, Constraints & Normalization",
            shortTitle: "Ch 02: Schema & Normalization",
            subtitle:
              "Keys, Foreign Key Actions, CHECK Constraints, 1NF–BCNF Normalization & Data Types",
            lessons: "Chapter 02",
            file: "sql/chapter_02_relational_schema_design_constraints_normalization_mysql_8_4_lts_mastery_guide.html",
          },
        ],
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
            subtitle:
              "INNER, LEFT/RIGHT, CROSS, Self-Joins, LATERAL Derived Tables, UNION & INTERSECT/EXCEPT",
            lessons: "Chapter 03",
            file: "sql/chapter_03_sql_joins_lateral_joins_set_operators_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_04",
            badge: "Querying",
            badgeColor: "#0d9488",
            title:
              "Chapter 04: SQL Subqueries — Types, Clauses & DML Operations",
            shortTitle: "Ch 04: Subqueries & DML",
            subtitle:
              "Scalar, Row, Table, Correlated Subqueries, EXISTS vs IN, Derived Tables & DML",
            lessons: "Chapter 04",
            file: "sql/chapter_04_sql_subqueries_types_clauses_dml_operations_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_05",
            badge: "Analytics",
            badgeColor: "#0d9488",
            title:
              "Chapter 05: Common Table Expressions (WITH) & Recursive SQL",
            shortTitle: "Ch 05: CTEs & Recursive SQL",
            subtitle:
              "Non-Recursive CTEs, Chaining, Hierarchical Trees, Graph Traversal & Cycle Detection",
            lessons: "Chapter 05",
            file: "sql/chapter_05_common_table_expressions_with_recursive_sql_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_06",
            badge: "Analytics",
            badgeColor: "#0d9488",
            title: "Chapter 06: Window Functions & Frame Clauses",
            shortTitle: "Ch 06: Window Functions",
            subtitle:
              "OVER, PARTITION BY, ROW_NUMBER/RANK/DENSE_RANK, LAG/LEAD, ROWS vs RANGE Frames",
            lessons: "Chapter 06",
            file: "sql/chapter_06_window_functions_frame_clauses_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_07",
            badge: "Reporting",
            badgeColor: "#0d9488",
            title:
              "Chapter 07: Data Pivoting (Rows ↔ Columns) & WITH ROLLUP Reporting",
            shortTitle: "Ch 07: Pivoting & ROLLUP",
            subtitle:
              "Conditional Aggregation Pivots, Unpivoting, GROUPING(), Subtotals & Grand Totals",
            lessons: "Chapter 07",
            file: "sql/chapter_07_data_pivoting_rows_columns_with_rollup_reporting_mysql_8_4_lts_mastery_guide.html",
          },
        ],
      },
      {
        title: "Module 3: Programmability, Tuning & Mastery",
        chapters: [
          {
            id: "sql_08",
            badge: "Architecture",
            badgeColor: "#6d28d9",
            title:
              "Chapter 08: SQL Views, Security Rules & Materialized View Patterns",
            shortTitle: "Ch 08: Views & Security",
            subtitle:
              "Updatable Views, WITH CHECK OPTION, Row/Column Security & Summary Table Refresh",
            lessons: "Chapter 08",
            file: "sql/chapter_08_sql_views_security_rules_materialized_view_patterns_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_09",
            badge: "Automation",
            badgeColor: "#6d28d9",
            title:
              "Chapter 09: Stored Procedures, User-Defined Functions & Triggers",
            shortTitle: "Ch 09: Procedures & Triggers",
            subtitle:
              "IN/OUT/INOUT Parameters, Cursors, Deterministic UDFs, BEFORE/AFTER Triggers & Traps",
            lessons: "Chapter 09",
            file: "sql/chapter_09_stored_procedures_user_defined_functions_triggers_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_10",
            badge: "Performance",
            badgeColor: "#be123c",
            title:
              "Chapter 10: Query Performance, Indexes, EXPLAIN & Transactions",
            shortTitle: "Ch 10: Indexes & Transactions",
            subtitle:
              "B+Tree Indexes, Covering & Composite Indexes, EXPLAIN ANALYZE, ACID, MVCC & Isolation Levels",
            lessons: "Chapter 10",
            file: "sql/chapter_10_query_performance_indexes_explain_transactions_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_11",
            badge: "Interview",
            badgeColor: "#b45309",
            title: "Chapter 11: Top 10 Classic SQL Interview Patterns",
            shortTitle: "Ch 11: Top 10 Patterns",
            subtitle:
              "Top-N Per Group, Gaps & Islands, Retention/Cohorts, Running Totals, Deduplication & Streaks",
            lessons: "Chapter 11",
            file: "sql/chapter_11_top_10_classic_sql_interview_patterns_mysql_8_4_lts_mastery_guide.html",
          },
          {
            id: "sql_12",
            badge: "Lab & Revision",
            badgeColor: "#15803d",
            title:
              "Chapter 12: Unified Master Lab Setup Script & Grand Revision Sheet",
            shortTitle: "Ch 12: Master Lab & Revision",
            subtitle:
              "Complete Unified MySQL 8.4 Lab Dataset & End-to-End Grand Cheatsheet",
            lessons: "Chapter 12",
            file: "sql/chapter_12_unified_master_lab_setup_script_grand_revision_sheet_mysql_8_4_lts_mastery_guide.html",
          },
        ],
      },
      {
        title: "Module 4: 75-Q SQL Interview Pack (Chapter 13)",
        chapters: [
          {
            id: "sql_13_p1",
            badge: "Interview Pack",
            badgeColor: "#b45309",
            title:
              "Chapter 13 · Part 1: LeetCode + TCS / Infosys SQL Questions (Q01–Q10)",
            shortTitle: "Ch 13 P1: LeetCode & TCS (Q01–Q10)",
            subtitle:
              "Core LeetCode, TCS & Infosys SQL interview questions Q01–Q10 in MySQL 8.4 LTS",
            lessons: "Q01–Q10",
            file: "sql/chapter_13_part_1_of_5_leetcode_tcs_infosys_sql_interview_questions_q01_q10.html",
          },
          {
            id: "sql_13_p2",
            badge: "Interview Pack",
            badgeColor: "#b45309",
            title:
              "Chapter 13 · Part 2: TCS Prime, Infosys DSE & Citibank SQL Pack (Q11–Q20)",
            shortTitle: "Ch 13 P2: TCS Prime & Citi (Q11–Q20)",
            subtitle:
              "LeetCode, TCS Prime, Infosys DSE & Citibank SQL interview pack Q11–Q20",
            lessons: "Q11–Q20",
            file: "sql/chapter_13_part_2_of_8_leetcode_tcs_prime_infosys_dse_citibank_sql_pack_q11_q20.html",
          },
          {
            id: "sql_13_p3",
            badge: "Window Pack",
            badgeColor: "#b45309",
            title:
              "Chapter 13 · Part 3: Window Functions — Amazon, Meta, Flipkart, Zomato & Citi (Q21–Q30)",
            shortTitle: "Ch 13 P3: Window Functions (Q21–Q30)",
            subtitle:
              "Window functions mastery pack across Amazon, Meta, Flipkart, Zomato & Citibank",
            lessons: "Q21–Q30",
            file: "sql/chapter_13_part_3_of_8_window_functions_mastery_amazon_meta_flipkart_zomato_citibank_sql_pack_q21_q30_mysql_8_4_lts.html",
          },
          {
            id: "sql_13_p4",
            badge: "Analytics Pack",
            badgeColor: "#b45309",
            title:
              "Chapter 13 · Part 4: CTEs, Retention Cohorts, Active Users & Multi-Join Analytics (Q31–Q40)",
            shortTitle: "Ch 13 P4: CTEs & Cohorts (Q31–Q40)",
            subtitle:
              "CTEs, retention cohorts, DAU/MAU active users & multi-join analytics questions",
            lessons: "Q31–Q40",
            file: "sql/chapter_13_part_4_of_8_ctes_retention_cohorts_active_users_multi_join_analytics_q31_q40_mysql_8_4_lts.html",
          },
          {
            id: "sql_13_p5",
            badge: "FAANG Hard",
            badgeColor: "#be123c",
            title:
              "Chapter 13 · Part 5: FAANG Hard SQL Interview Guide (Q41–Q50)",
            shortTitle: "Ch 13 P5: FAANG Hard (Q41–Q50)",
            subtitle:
              "Hard-tier FAANG SQL interview questions with step-by-step MySQL 8.4 solutions",
            lessons: "Q41–Q50",
            file: "sql/chapter_13_part_5_of_8_faang_hard_sql_interview_guide_q41_q50_mysql_8_4_lts.html",
          },
          {
            id: "sql_13_p6",
            badge: "Company Pack",
            badgeColor: "#6d28d9",
            title:
              "Chapter 13 · Part 6: Original 25 Company Pack Upgraded — Set 1 (Q51–Q60)",
            shortTitle: "Ch 13 P6: Company Set 1 (Q51–Q60)",
            subtitle:
              "Original 25 company interview pack upgraded to LeetCode format — Q51–Q60",
            lessons: "Q51–Q60",
            file: "sql/chapter_13_part_6_of_8_original_25_company_pack_upgraded_q51_q60_mysql_8_4_lts.html",
          },
          {
            id: "sql_13_p7",
            badge: "Company Pack",
            badgeColor: "#6d28d9",
            title:
              "Chapter 13 · Part 7: Original 25 Company Pack Upgraded — Set 2 (Q61–Q70)",
            shortTitle: "Ch 13 P7: Company Set 2 (Q61–Q70)",
            subtitle:
              "Original 25 company interview pack upgraded to LeetCode format — Q61–Q70",
            lessons: "Q61–Q70",
            file: "sql/chapter_13_part_7_of_8_original_25_company_pack_upgraded_q61_q70_mysql_8_4_lts.html",
          },
          {
            id: "sql_13_p8",
            badge: "Grand Finale",
            badgeColor: "#15803d",
            title:
              "Chapter 13 · Part 8: Company Classics (Q71–Q75) & Grand 75-Q Master Pattern Index",
            shortTitle: "Ch 13 P8: Finale & 75-Q Index (Q71–Q75)",
            subtitle:
              "Final company classics Q71–Q75 plus the Grand 75-Question Master Pattern Index",
            lessons: "Q71–Q75 + Index",
            file: "sql/chapter_13_part_8_of_8_grand_finale_company_classics_q71_q75_grand_75_q_master_index.html",
          },
        ],
      },
      {
        title: "Module 5: TCS DBMS & SQL Interview Master Bank (Chapter 14)",
        chapters: [
          {
            id: "sql_14_p1",
            badge: "TCS Bank P1",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 14 · Part 1: TCS DBMS Core, Keys, ER & Normalization (D01–D14)",
            shortTitle: "Ch 14 P1: DBMS Core & Norm (D01–D14)",
            subtitle:
              "DBMS vs RDBMS/NoSQL, 3-Schema & 3-Tier, Keys, ER, Weak Entity, Closure, 1NF–5NF & Denormalization",
            lessons: "D01–D14",
            file: "sql/chapter_14_part_1_tcs_dbms_core_keys_er_normalization.html",
          },
          {
            id: "sql_14_p2",
            badge: "TCS Bank P2",
            badgeColor: "#0f766e",
            title:
              "Chapter 14 · Part 2: TCS Transactions, ACID, Concurrency & Indexing (T01–T14)",
            shortTitle: "Ch 14 P2: ACID & Indexing (T01–T14)",
            subtitle:
              "ACID, Isolation & MVCC, 2PL, Deadlocks, WAL/Checkpoints, B+ Trees, OLTP/OLAP, Sharding & CAP",
            lessons: "T01–T14",
            file: "sql/chapter_14_part_2_tcs_transactions_acid_concurrency_indexing.html",
          },
          {
            id: "sql_14_p3",
            badge: "TCS Bank P3",
            badgeColor: "#6d28d9",
            title:
              "Chapter 14 · Part 3: TCS SQL Commands, Joins, 3VL, Views & Routines (S01–S16)",
            shortTitle: "Ch 14 P3: SQL Theory & Traps (S01–S16)",
            subtitle:
              "DELETE/TRUNCATE/DROP, WHERE/HAVING, Joins, Set Ops, NULL/3VL, IN/EXISTS, Window Ranks, Views, Triggers & SQLi",
            lessons: "S01–S16",
            file: "sql/chapter_14_part_3_tcs_sql_commands_constraints_views_procedures_comparisons.html",
          },
          {
            id: "sql_14_p4",
            badge: "TCS Queries P4",
            badgeColor: "#b45309",
            title:
              "Chapter 14 · Part 4: TCS SQL Query & Scenario Pack (Q01–Q18)",
            shortTitle: "Ch 14 P4: TCS SQL Queries (Q01–Q18)",
            subtitle:
              "18 Real TCS SQL Queries, View/Trigger/Procedure DDL & Concurrency Scenario with MySQL 8.4 Setup Script",
            lessons: "Q01–Q18",
            file: "sql/chapter_14_part_4_tcs_sql_queries_and_scenarios.html",
          },
        ],
      },
      {
        title: "Interactive Practice Plan (Video + LeetCode SQL 50)",
        chapters: [
          {
            id: "sql_7day_plan",
            badge: "10-Day Plan",
            badgeColor: "#0d9488",
            title: "MySQL 8.4 — 10-Day Video & LeetCode SQL Plan",
            shortTitle: "10-Day SQL Video Plan",
            subtitle:
              "44 SQL Qs (all JOINs together on D2–D3, all Windows + Gaps & Islands together on D6–D7) + DBMS theory on D10 — powered by Start Practicing & top explainers",
            lessons: "10 Days · 44 Qs",
            file: "sql/mysql_7day_video_leetcode_plan.html",
          },
        ],
      },
    ],
  },
  {
    id: "java",
    name: "Java & OOP",
    shortName: "Java",
    icon: "☕",
    badge: "Java 21 LTS",
    accent: "#ea580c",
    accentSoft: "#fff7ed",
    tagline:
      "Core Java Internals, Complete OOP Mastery, Relationships, SOLID & Design Patterns",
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
            subtitle:
              "Platform = CPU + OS, C/C++ vs Java Bytecode, Interpreter + JIT, javap -c & Java 21 Updates",
            lessons: "Lectures 01–02",
            file: "java/chapter_01_java_foundations_jvm_jre_jdk_jit.html",
          },
          {
            id: "java_02",
            badge: "Ch 02 · L03–04",
            badgeColor: "#0d9488",
            title:
              "Chapter 02: Primitives, Keywords vs. Literals, 2's Complement & IEEE 754",
            shortTitle: "Ch 02: Primitives & IEEE 754",
            subtitle:
              "51 Keywords vs 3 Literals, Binary/Octal/Hex, 8 Primitives, 2's Complement (-128..+127) & BigDecimal",
            lessons: "Lectures 03–04",
            file: "java/chapter_02_primitives_number_systems_2s_complement_ieee754.html",
          },
          {
            id: "java_03",
            badge: "Ch 03 · L05–06",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 03: Type Casting, Promotion Rules, Operators & Bitwise Shifts",
            shortTitle: "Ch 03: Casting & Operators",
            subtitle:
              "Widening/Narrowing, 4 Promotion Rules, Compound +=, Short-Circuit &&/||, Bitwise Shifts & XOR Swap",
            lessons: "Lectures 05–06",
            file: "java/chapter_03_casting_type_promotion_operators_bitwise.html",
          },
          {
            id: "java_04",
            badge: "Ch 04 · L07",
            badgeColor: "#6d28d9",
            title:
              "Chapter 04: Control Flow Part 1 — Conditionals, Switch & Pattern Matching",
            shortTitle: "Ch 04: Conditionals & Switch",
            subtitle:
              "if-else-if Ladders, Dangling else, javac tableswitch vs lookupswitch & Java 21 Pattern Matching",
            lessons: "Lecture 07",
            file: "java/chapter_04_control_flow_selection_switch_pattern_matching.html",
          },
          {
            id: "java_05",
            badge: "Ch 05 · L08",
            badgeColor: "#b45309",
            title:
              "Chapter 05: Control Flow Part 2 — Loops, Patterns & TCS Number Logic",
            shortTitle: "Ch 05: Loops & TCS Math",
            subtitle:
              "while/do-while/for/for-each, Labeled Jumps, Pattern Blueprint & Overflow-Safe TCS Math Loops",
            lessons: "Lecture 08",
            file: "java/chapter_05_loops_patterns_and_tcs_number_logic.html",
          },
          {
            id: "java_m1_bank",
            badge: "Module 1 · 10 Q&As",
            badgeColor: "#be123c",
            title:
              "Module 1 Interview Bank: 10 Real-Time TCS & Big-Tech Questions",
            shortTitle: "M1 Interview Bank (10 Q&As)",
            subtitle:
              "5 Theory Deep-Dives + 5 Verified 6-Step Coding Solutions (Prime, Palindrome, Set Bits, XOR, Strong)",
            lessons: "TCS & Product Prep",
            file: "java/module_01_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 2: Arrays, Memory & Functions",
        chapters: [
          {
            id: "java_06",
            badge: "Ch 06 · L09–10 P1",
            badgeColor: "#0d9488",
            title:
              "Chapter 06: 1D Arrays, Linear RAM Internals & Interview Patterns",
            shortTitle: "Ch 06: 1D Arrays & Memory",
            subtitle:
              "Heap Allocation, Base + Size × i, CPU Cache, Pass-by-Value & 5 Solved Array Problems (Brute Force → Optimal)",
            lessons: "Lectures 09–10 (P1)",
            file: "java/chapter_06_1d_arrays_ram_internals_and_interview_problems.html",
          },
          {
            id: "java_07",
            badge: "Ch 07 · L09–10 P2",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 07: 2D, Jagged & 3D Arrays — Linear RAM & Matrix Problems",
            shortTitle: "Ch 07: 2D, Jagged & 3D Arrays",
            subtitle:
              "Why RAM Is 1D Linear, Row-Major vs Java Array of References, Jagged/3D & Solved Matrix Problems",
            lessons: "Lectures 09–10 (P2)",
            file: "java/chapter_07_2d_jagged_3d_arrays_and_matrix_problems.html",
          },
          {
            id: "java_08",
            badge: "Ch 08 · L11 P1",
            badgeColor: "#6d28d9",
            title:
              "Chapter 08: Functions (Methods), Overloading, Varargs & Pass-by-Value",
            shortTitle: "Ch 08: Methods & Pass-by-Value",
            subtitle:
              "4 Signatures, Overloading Rules, Scope, Varargs (int...) & Solved Math Methods (GCD/LCM, Fast Power)",
            lessons: "Lecture 11 (P1)",
            file: "java/chapter_08_methods_overloading_scope_varargs_pass_by_value.html",
          },
          {
            id: "java_09",
            badge: "Ch 09 · L11 P2",
            badgeColor: "#ea580c",
            title: "Chapter 09: Call Stack & Recursion Mastery",
            shortTitle: "Ch 09: Call Stack & Recursion",
            subtitle:
              "LIFO Stack Frames, Base Case vs StackOverflowError, fib(0)=0 O(2^n) Tree vs O(n) Iter & Solved Problems",
            lessons: "Lecture 11 (P2)",
            file: "java/chapter_09_call_stack_and_recursion_mastery.html",
          },
          {
            id: "java_m2_bank",
            badge: "Module 2 · 10 Q&As",
            badgeColor: "#be123c",
            title:
              "Module 2 Interview Bank: 10 Real-Time TCS & Big-Tech Questions",
            shortTitle: "M2 Interview Bank (10 Q&As)",
            subtitle:
              "5 Theory Deep-Dives + 5 Verified Coding Solutions (Move Zeroes, Kadane, Dutch Flag, Two Sum, Missing XOR)",
            lessons: "TCS & Product Prep",
            file: "java/module_02_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 3: Object-Oriented Programming Mastery",
        chapters: [
          {
            id: "java_10",
            badge: "Ch 10 · L12",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 10: OOP Foundations — Classes, Objects & References",
            shortTitle: "Ch 10: Classes, Objects & Refs",
            subtitle:
              "4 Procedural Problems, Blueprint vs Heap Instance, 4-Step new() Lifecycle, Naming Rules & Almost-Pure OOP",
            lessons: "Lecture 12",
            file: "java/chapter_10_oop_foundations_classes_objects_and_references.html",
          },
          {
            id: "java_11",
            badge: "Ch 11 · L13",
            badgeColor: "#0d9488",
            title: "Chapter 11: Constructors, this Keyword & Chaining",
            shortTitle: "Ch 11: Constructors & this",
            subtitle:
              "5 Constructor Rules, Default Constructor Trap, Shadowing (this.field), this(...) Chaining & OutOfMemoryError",
            lessons: "Lecture 13",
            file: "java/chapter_11_constructors_this_keyword_and_chaining.html",
          },
          {
            id: "java_12",
            badge: "Ch 12 · L14",
            badgeColor: "#6d28d9",
            title: "Chapter 12: Object Memory Layout & Pass-by-Value Copy",
            shortTitle: "Ch 12: Object Layout & Copy",
            subtitle:
              "HotSpot 12B Header + 8B Padding, Field Reordering, Pass-by-Value Swap Proof & Shallow vs Deep Copy",
            lessons: "Lecture 14",
            file: "java/chapter_12_object_memory_layout_and_pass_by_value_copy.html",
          },
          {
            id: "java_13",
            badge: "Ch 13 · L15",
            badgeColor: "#ea580c",
            title: "Chapter 13: static & final Keywords",
            shortTitle: "Ch 13: static & final",
            subtitle:
              "Shared Class Memory, Static vs Instance Initializer Order, final Reference Trap & Blank final",
            lessons: "Lecture 15",
            file: "java/chapter_13_static_and_final_keywords.html",
          },
          {
            id: "java_14",
            badge: "Ch 14 · L16 P1",
            badgeColor: "#1d4ed8",
            title: "Chapter 14: Encapsulation, Data Hiding & Invariants",
            shortTitle: "Ch 14: Encapsulation & Invariants",
            subtitle:
              "Data Hiding vs True Encapsulation, Invariant Enforcement, Defensive Copying & Immutable DTOs",
            lessons: "Lecture 16 (P1)",
            file: "java/chapter_14_encapsulation_data_hiding_and_invariants.html",
          },
          {
            id: "java_15",
            badge: "Ch 15 · L16 P2",
            badgeColor: "#0d9488",
            title: "Chapter 15: Packages, Imports & Access Modifiers",
            shortTitle: "Ch 15: Packages & Access Matrix",
            subtitle:
              "Package Hierarchy, Wildcard Collisions, 4×5 Visibility Matrix & Cross-Package protected Trap",
            lessons: "Lecture 16 (P2)",
            file: "java/chapter_15_packages_imports_and_access_modifiers.html",
          },
          {
            id: "java_16",
            badge: "Ch 16 · L17 P1",
            badgeColor: "#6d28d9",
            title: "Chapter 16: Inheritance & super Keyword",
            shortTitle: "Ch 16: Inheritance & super",
            subtitle:
              "IS-A (extends), Diamond Problem, super.field / super.method() / super(...) & Top-Down Ctor Order",
            lessons: "Lecture 17 (P1)",
            file: "java/chapter_16_inheritance_and_super_keyword.html",
          },
          {
            id: "java_17",
            badge: "Ch 17 · L17 P2",
            badgeColor: "#ea580c",
            title: "Chapter 17: Compile-Time Polymorphism & Method Hiding",
            shortTitle: "Ch 17: Overloading & Hiding",
            subtitle:
              "Static Binding, null Specificity, Widening+Boxing Trap, static Method Hiding & Field Hiding",
            lessons: "Lecture 17 (P2)",
            file: "java/chapter_17_compile_time_polymorphism_and_method_hiding.html",
          },
          {
            id: "java_18",
            badge: "Ch 18 · L17 P3",
            badgeColor: "#1d4ed8",
            title:
              "Chapter 18: Runtime Polymorphism, Dynamic Dispatch & Casting",
            shortTitle: "Ch 18: Overriding & vtable",
            subtitle:
              "5 Overriding Rules, Covariant Returns, vtable Dynamic Dispatch, ClassCastException & Pattern instanceof",
            lessons: "Lecture 17 (P3)",
            file: "java/chapter_18_runtime_polymorphism_dynamic_dispatch_and_casting.html",
          },
          {
            id: "java_19",
            badge: "Ch 19 · L17 & L24",
            badgeColor: "#0d9488",
            title: "Chapter 19: Abstraction & Abstract Classes",
            shortTitle: "Ch 19: Abstract Classes",
            subtitle:
              "Encapsulation vs Abstraction, Constructors in Abstract Classes, Template Method & Illegal Combos",
            lessons: "Lectures 17 & 24 (P1)",
            file: "java/chapter_19_abstraction_and_abstract_classes.html",
          },
          {
            id: "java_20",
            badge: "Ch 20 · L24 P2",
            badgeColor: "#1d4ed8",
            title: "Chapter 20: Interfaces & Modern Java Contracts",
            shortTitle: "Ch 20: Interfaces & Java 8/9+",
            subtitle:
              "Implicit Modifiers, default/static/private Methods, Diamond Resolution & Abstract Class vs Interface",
            lessons: "Lecture 24 (P2)",
            file: "java/chapter_20_interfaces_and_modern_java_contracts.html",
          },
          {
            id: "java_21",
            badge: "Ch 21 · L21 + Bonus",
            badgeColor: "#0d9488",
            title: "Chapter 21: Object Relationships — Association, Aggregation & Composition",
            shortTitle: "Ch 21: Aggregation & Composition",
            subtitle:
              "IS-A vs HAS-A, Weak vs Strong Ownership, Composition Over Inheritance & Fragile Base Class",
            lessons: "Lecture 21 + Bonus",
            file: "java/chapter_21_object_relationships_association_aggregation_composition.html",
          },
          {
            id: "java_22",
            badge: "Ch 22 · Bonus P1",
            badgeColor: "#6d28d9",
            title: "Chapter 22: SOLID Principles in Java",
            shortTitle: "Ch 22: SOLID Principles",
            subtitle:
              "SRP, OCP, LSP (Rectangle/Square), ISP & DIP — Bad vs Refactored Production Java Code",
            lessons: "Bonus (Part 1)",
            file: "java/chapter_22_solid_principles_in_java.html",
          },
          {
            id: "java_23",
            badge: "Ch 23 · Bonus P2",
            badgeColor: "#ea580c",
            title:
              "Chapter 23: Design Patterns — Singleton, Factory, Builder & Strategy",
            shortTitle: "Ch 23: Design Patterns",
            subtitle:
              "Thread-Safe Singleton (DCL volatile, Bill Pugh, Enum), Factory Method, Fluent Builder & Strategy",
            lessons: "Bonus (Part 2)",
            file: "java/chapter_23_design_patterns_singleton_factory_builder_strategy.html",
          },
          {
            id: "java_m3_bank",
            badge: "Module 3 · 30 Q&As",
            badgeColor: "#be123c",
            title:
              "Module 3 Interview Bank: 30 In-Depth OOP & Design Questions",
            shortTitle: "M3 OOP Bank (30 Q&As)",
            subtitle:
              "30 TCS & Big-Tech 4-Part OOP Solutions (Memory Layout, vtable, Protected Trap, SOLID, Patterns)",
            lessons: "TCS & Product Prep",
            file: "java/module_03_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 4: Core Java Classes, Memory & Strings",
        chapters: [
          {
            id: "java_24",
            badge: "Ch 24 · L18",
            badgeColor: "#0d9488",
            title: "Chapter 24: Wrapper Classes & Autoboxing",
            shortTitle: "Ch 24: Wrappers & Autoboxing",
            subtitle:
              "8 Wrappers, javac valueOf/intValue Lowering, Integer Cache (-128..127), Null Unboxing & Overload Order",
            lessons: "Lecture 18",
            file: "java/chapter_24_wrapper_classes_and_autoboxing.html",
          },
          {
            id: "java_25",
            badge: "Ch 25 · L19",
            badgeColor: "#1d4ed8",
            title: "Chapter 25: Nested & Inner Classes",
            shortTitle: "Ch 25: Nested & Inner Classes",
            subtitle:
              "Static Nested vs Member Inner (this$0 Leak Risk), Local & Effectively Final Capture, Anonymous vs Lambda",
            lessons: "Lecture 19",
            file: "java/chapter_25_nested_and_inner_classes.html",
          },
          {
            id: "java_26",
            badge: "Ch 26 · L20 & L22",
            badgeColor: "#6d28d9",
            title: "Chapter 26: I/O, Object Class, equals/hashCode & clone",
            shortTitle: "Ch 26: Object, equals & hashCode",
            subtitle:
              "Scanner Pitfall, Object & Interfaces, equals/hashCode HashMap Contract, Overload Trap & Copy Constructors",
            lessons: "Lectures 20 & 22",
            file: "java/chapter_26_io_object_class_equals_hashcode_clone.html",
          },
          {
            id: "java_27",
            badge: "Ch 27 · L21 & L23",
            badgeColor: "#b45309",
            title: "Chapter 27: Immutable Classes & Enums",
            shortTitle: "Ch 27: Immutability & Enums",
            subtitle:
              "5 Rules & Defensive Copies, Shallow record Trap, Enum Ctors, Abstract Constant Bodies, EnumSet & EnumMap",
            lessons: "Lectures 21 & 23",
            file: "java/chapter_27_immutable_classes_and_enums.html",
          },
          {
            id: "java_28",
            badge: "Ch 28 · L25–26",
            badgeColor: "#ea580c",
            title: "Chapter 28: Strings, String Pool, Immutability & Builders",
            shortTitle: "Ch 28: Strings & StringBuilder",
            subtitle:
              "Heap SCP (Java 7+), Constant Folding, intern(), Compact Strings (JEP 254) & 4 6-Step TCS String Problems",
            lessons: "Lectures 25–26",
            file: "java/chapter_28_strings_pool_immutability_and_builders.html",
          },
          {
            id: "java_m4_bank",
            badge: "Module 4 · 10 Q&As",
            badgeColor: "#be123c",
            title: "Module 4 Interview Bank: 10 Core Java & String Questions",
            shortTitle: "M4 Core Java Bank (10 Q&As)",
            subtitle:
              "5 Theory Deep-Dives + 5 Verified 6-Step String Coding Solutions (Rotation, Sliding Window, Compression, Anagrams, Reverse Words)",
            lessons: "TCS & Product Prep",
            file: "java/module_04_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 5: Generics, Collections & Sorting",
        chapters: [
          {
            id: "java_29",
            badge: "Ch 29 · L27–28",
            badgeColor: "#0d9488",
            title: "Chapter 29: Generics, Type Erasure & Wildcards (PECS)",
            shortTitle: "Ch 29: Generics & Wildcards",
            subtitle:
              "javac Type Erasure, Bridge Methods, Array Covariance vs Invariance, PECS (? extends / ? super) & Unchecked Warnings",
            lessons: "Lectures 27–28",
            file: "java/chapter_29_generics_type_erasure_and_wildcards.html",
          },
          {
            id: "java_30",
            badge: "Ch 30 · L29–31",
            badgeColor: "#1d4ed8",
            title: "Chapter 30: Collections Hierarchy, Iterators & Lists",
            shortTitle: "Ch 30: Lists & Iterators",
            subtitle:
              "Collection vs Map, Fail-Fast CME Best-Effort (2nd-to-Last Trap), ArrayList vs LinkedList & Legacy Vector/Stack",
            lessons: "Lectures 29–31",
            file: "java/chapter_30_collections_hierarchy_iterators_and_lists.html",
          },
          {
            id: "java_31",
            badge: "Ch 31 · L32–34",
            badgeColor: "#6d28d9",
            title: "Chapter 31: Sets, Maps & HashMap Internals",
            shortTitle: "Ch 31: Sets & HashMap",
            subtitle:
              "OpenJDK HashMap (Spreading, 0.75, Treeify 8/64), Mutable Key Bug, LinkedHashMap LRU & ConcurrentHashMap",
            lessons: "Lectures 32–34",
            file: "java/chapter_31_sets_maps_and_hashmap_internals.html",
          },
          {
            id: "java_32",
            badge: "Ch 32 · L35",
            badgeColor: "#b45309",
            title: "Chapter 32: Queues, ArrayDeque & PriorityQueue",
            shortTitle: "Ch 32: Queues & Heaps",
            subtitle:
              "offer/poll/peek vs add/remove/element, ArrayDeque (No null) & PriorityQueue Binary Heap (Not Sorted Iteration)",
            lessons: "Lecture 35",
            file: "java/chapter_32_queues_arraydeque_and_priorityqueue.html",
          },
          {
            id: "java_33",
            badge: "Ch 33 · L36–37",
            badgeColor: "#ea580c",
            title: "Chapter 33: Comparable vs. Comparator Sorting",
            shortTitle: "Ch 33: Comparable & Comparator",
            subtitle:
              "a - b Overflow Trap, Integer.compare, comparing().thenComparing() & TreeSet compareTo vs equals",
            lessons: "Lectures 36–37",
            file: "java/chapter_33_comparable_vs_comparator_sorting.html",
          },
          {
            id: "java_m5_bank",
            badge: "Module 5 · 10 Q&As",
            badgeColor: "#be123c",
            title: "Module 5 Interview Bank: 10 Generics, Collections & Sorting Questions",
            shortTitle: "M5 Collections Bank (10 Q&As)",
            subtitle:
              "5 Theory Deep-Dives + 5 Verified 6-Step Solutions (Two Sum, Top K, Valid Parens, Kth Largest, Merge Intervals)",
            lessons: "TCS & Product Prep",
            file: "java/module_05_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 6: Functional Java, Exceptions, JVM GC & Concurrency",
        chapters: [
          {
            id: "java_34",
            badge: "Ch 34 · L38",
            badgeColor: "#0d9488",
            title: "Chapter 34: Functional Interfaces, Lambdas & Method References",
            shortTitle: "Ch 34: Lambdas & ::",
            subtitle:
              "SAM Rule, Effectively Final, Lambda this, java.util.function & All 4 Method Reference Kinds",
            lessons: "Lecture 38",
            file: "java/chapter_34_functional_interfaces_lambdas_method_references.html",
          },
          {
            id: "java_35",
            badge: "Ch 35 · L39–42",
            badgeColor: "#1d4ed8",
            title: "Chapter 35: Stream API, Optional & Parallel Streams",
            shortTitle: "Ch 35: Streams & Optional",
            subtitle:
              "Lazy Trace, map vs flatMap, Collectors (toMap Dup Key), orElse vs orElseGet & Parallel Stream Pitfalls",
            lessons: "Lectures 39–42",
            file: "java/chapter_35_stream_api_optional_and_parallel_streams.html",
          },
          {
            id: "java_36",
            badge: "Ch 36 · L43–44",
            badgeColor: "#6d28d9",
            title: "Chapter 36: Exception Handling & try-with-resources",
            shortTitle: "Ch 36: Exceptions & TWR",
            subtitle:
              "Error vs Exception, finally Return Traps, System.exit, Multi-Catch & Suppressed Exceptions",
            lessons: "Lectures 43–44",
            file: "java/chapter_36_exception_handling_and_try_with_resources.html",
          },
          {
            id: "java_37",
            badge: "Ch 37 · L45–46",
            badgeColor: "#b45309",
            title: "Chapter 37: JVM Memory Architecture & Garbage Collection",
            shortTitle: "Ch 37: JVM Memory & GC",
            subtitle:
              "Spec Areas vs HotSpot Generations, G1 Default (JEP 248), System.gc() Hint & WeakReference Demo",
            lessons: "Lectures 45–46",
            file: "java/chapter_37_jvm_memory_architecture_and_garbage_collection.html",
          },
          {
            id: "java_38",
            badge: "Ch 38 · L47–49",
            badgeColor: "#ea580c",
            title: "Chapter 38: Multithreading Foundations & Lifecycle",
            shortTitle: "Ch 38: Threads & Lifecycle",
            subtitle:
              "Runnable vs Thread, start() vs run(), 6 Thread.State Values, sleep/join/yield & Daemon Threads",
            lessons: "Lectures 47–49",
            file: "java/chapter_38_multithreading_foundations_and_lifecycle.html",
          },
          {
            id: "java_39",
            badge: "Ch 39 · L50–52",
            badgeColor: "#0d9488",
            title: "Chapter 39: Synchronization, volatile, JMM & wait/notify",
            shortTitle: "Ch 39: Sync, volatile & JMM",
            subtitle:
              "count++ Race, volatile Happens-Before, Instance vs Class Lock, Deadlock & while+wait/notifyAll",
            lessons: "Lectures 50–52",
            file: "java/chapter_39_synchronization_volatile_jmm_and_wait_notify.html",
          },
          {
            id: "java_40",
            badge: "Ch 40 · L53–55",
            badgeColor: "#1d4ed8",
            title: "Chapter 40: Explicit Locks, CAS & Atomic Concurrency",
            shortTitle: "Ch 40: Locks & CAS",
            subtitle:
              "ReentrantLock, ReadWriteLock, StampedLock (Not Reentrant), CAS, ABA & LongAdder vs AtomicLong",
            lessons: "Lectures 53–55",
            file: "java/chapter_40_locks_and_atomic_cas_concurrency.html",
          },
          {
            id: "java_41",
            badge: "Ch 41 · L56–57",
            badgeColor: "#6d28d9",
            title: "Chapter 41: Executors, CompletableFuture & Virtual Threads",
            shortTitle: "Ch 41: Executors & Loom",
            subtitle:
              "ThreadPoolExecutor Queue-Before-Max Rule, CompletableFuture, Virtual Threads (JEP 444) & Pinning (JEP 491)",
            lessons: "Lectures 56–57",
            file: "java/chapter_41_executors_completablefuture_and_virtual_threads.html",
          },
          {
            id: "java_m6_bank",
            badge: "Module 6 · 10 Q&As",
            badgeColor: "#be123c",
            title:
              "Module 6 Interview Bank: 10 Functional, Exceptions, JVM GC & Concurrency Questions",
            shortTitle: "Module 6 Bank: 10 Q&As",
            subtitle:
              "5 Theory Deep-Dives (Lambdas, Streams, GC/JEP 248, JMM, Loom/JEP 491) + 5 Verified 6-Step Coding Solutions",
            lessons: "TCS & Product Prep",
            file: "java/module_06_interview_bank.html",
          },
        ],
      },
      {
        title: "Module 7: TCS Java & OOP Interview Master Bank (Chapter 42)",
        chapters: [
          {
            id: "java_42_p1",
            badge: "TCS Bank P1",
            badgeColor: "#ea580c",
            title:
              "Chapter 42 · Part 1: TCS Core Java, JVM Memory, Strings & Traps (J01–J15)",
            shortTitle: "Ch 42 P1: Core Java & JVM (J01–J15)",
            subtitle:
              "JDK/JRE/JVM, Heap/Metaspace, Integer Cache, SCP, Immutability, Init Order, finally, Serialization & Java 17/21",
            lessons: "J01–J15",
            file: "java/chapter_42_part_1_tcs_core_java_jvm_strings_and_traps.html",
          },
          {
            id: "java_42_p2",
            badge: "TCS Bank P2",
            badgeColor: "#c2410c",
            title:
              "Chapter 42 · Part 2: TCS OOPs in Java, SOLID & Design Patterns (O01–O15)",
            shortTitle: "Ch 42 P2: OOPs & SOLID (O01–O15)",
            subtitle:
              "4 Pillars, Diamond Problem, this/super, Overloading/Overriding, Method Hiding, Abstract vs Interface, Coupling, SOLID & Singleton",
            lessons: "O01–O15",
            file: "java/chapter_42_part_2_tcs_oops_solid_and_design_patterns.html",
          },
          {
            id: "java_42_p3",
            badge: "TCS Bank P3",
            badgeColor: "#0f766e",
            title:
              "Chapter 42 · Part 3: TCS Java Collections, Java 8+ Streams & Concurrency (C01–C15)",
            shortTitle: "Ch 42 P3: Collections & Loom (C01–C15)",
            subtitle:
              "HashMap/CHM, Fail-Fast, Comparable, Lambdas/Streams/Optional, Threads, volatile, Deadlock, ThreadPool & Virtual Threads",
            lessons: "C01–C15",
            file: "java/chapter_42_part_3_tcs_collections_java8_and_concurrency.html",
          },
          {
            id: "java_42_p4",
            badge: "TCS Coding P4",
            badgeColor: "#6d28d9",
            title:
              "Chapter 42 · Part 4: TCS Java Coding & Stream API Pack (P01–P15)",
            shortTitle: "Ch 42 P4: TCS Coding & Streams (P01–P15)",
            subtitle:
              "15 Verified 6-Step Coding & Stream Solutions Compiled & Executed on JDK 21",
            lessons: "P01–P15",
            file: "java/chapter_42_part_4_tcs_java_coding_and_streams.html",
          },
        ],
      },
    ],
  },
  {
    id: "dsa",
    name: "DSA · C++ (Infosys)",
    shortName: "DSA C++",
    icon: "⚡",
    badge: "SP / DSE",
    accent: "#dc2626",
    accentSoft: "#fef2f2",
    tagline:
      "Complete Infosys SP/DSE C++ Plan: Primary codestorywithMIK · Secondary TUF (92 Qs)",
    megabookUrl: "dsa/infosys_sp_dse_13day_cpp_plan.html",
    groups: [
      {
        title: "Infosys SP / DSE — Complete C++ Plan (MIK Primary + TUF Backup)",
        chapters: [
          {
            id: "dsa_infosys_cpp",
            badge: "SP / DSE · 10 Jan",
            badgeColor: "#dc2626",
            title: "Infosys SP/DSE Complete C++ Plan (MIK Primary + TUF Backup)",
            shortTitle: "Infosys C++ Plan",
            subtitle:
              "Primary: codestorywithMIK (11 playlists + 12 theory intros + 46 question videos + 4 twins) · Secondary: TUF / backups (92 Qs), with MIK vs TUF Greedy/DP approach notes",
            lessons: "12 Days · 92 Qs",
            file: "dsa/infosys_sp_dse_13day_cpp_plan.html",
          },
          {
            id: "dsa_full_roadmap_dynamic",
            badge: "Dynamic · 450 Qs",
            badgeColor: "#0f766e",
            title: "Complete DSA Roadmap — 2–5 Qs/Day · 15–90 Days Dynamic Playlist",
            shortTitle: "Full DSA Roadmap (450 Qs)",
            subtitle:
              "17 ordered topics · 450 real Qs (51 P1 / 130 P2 / 135 P3 / 134 P4). Pick 2–5 Qs/day & 15–90 days (min 60 Qs guard) — topic-weighted allocation gives DP/Graphs/Greedy/Trees more slots automatically.",
            lessons: "15–90 Days · 450 Qs",
            file: "dsa/full_dsa_roadmap_dynamic.html",
          },
        ],
      },
    ],
  },
];
