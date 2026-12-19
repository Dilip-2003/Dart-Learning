# Chapter 27 Review Report

- **File:** `java/chapter_27_immutable_classes_and_enums.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets (`ImmutableEmployee`, `ShallowRecord`, `Operation`, `EnumSet`, `EnumMap`, `valueOf` exception) verified in `java-review/snippets/ch27/Chapter27Verify.java`. |
| 2 | Output | PASS | Verified stdout matches comments (`joinDate ms = 1000, skills = [Java]`, `rec.tags() = [v1, v2]`, `ADD (ordinal=0, sym=+): 3 op 4 = 7`, `MUL (ordinal=1, sym=*): 3 op 4 = 12`, `IllegalArgumentException`, `EnumSet=[ADD, MUL], EnumMap={ADD=Addition}`). |
| 3 | Claims | PASS | Clearly proved `record` is shallowly immutable; did not claim any class exposing mutable fields is immutable. |
| 4 | Attribution | PASS | `javac` synthesizes `values()` and enforces private enum constructors. |
| 5 | Consistency | PASS | Consistent with Ch 14 (records & compact constructors) and Ch 23 (enum Singleton). |
| 6 | Forward references | PASS | Clean links back to Ch 14 and Ch 23. |
| 7 | Hygiene | PASS | Correct `<title>`, 1 SVG (`viewBox`), 6 4-part `.q-card`s matching plan, `27.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Records (Java 16 final), `List.copyOf` (Java 10+) verified on JDK 21. |

## Snippets Compiled & Run

- `java-review/snippets/ch27/Chapter27Verify.java` (`javac` exit `0`, stdout verified).
