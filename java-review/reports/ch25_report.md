# Chapter 25 Review Report

- **File:** `java/chapter_25_nested_and_inner_classes.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Compiled and ran `Chapter25Verify.java`; verified generated `.class` files and inspected `this$0` via `javap -p`. |
| 2 | Output | PASS | Verified stdout matches comments (`StaticNested (no outer ref)`, `MemberInner -> OuterHost`, `LocalAdder(5) = 15`, `anon is anonymous? true`, `anon outerName = OuterHost`, `lambda this class = Chapter25Verify`, `lambda factor = 10`). |
| 3 | Claims | PASS | Qualified `this$0` omission in JDK 18+ as `Advanced / optional`; avoided `"lambdas never allocate"`; calm tone. |
| 4 | Attribution | PASS | `javac` synthesizes `this$0`, `$1.class`, and `invokedynamic` call site; JVM links lambda dynamically via `LambdaMetafactory`. |
| 5 | Consistency | PASS | Consistent with Ch 15 (nested access modifiers) and Ch 23 (`HttpRequest.Builder` static nested class). |
| 6 | Forward references | PASS | Added `(see Ch 34)` (lambdas) and `(see Ch 38)` (`Runnable`). |
| 7 | Hygiene | PASS | Correct `<title>`, 1 SVG (`viewBox`), 2 `.table-scroll` tables, 5 4-part `.q-card`s matching plan, `25.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Java 16 `static` members in inner classes (JLS §8.1.3) and Java 8+ lambdas stated accurately. |

## Snippets Compiled & Run

- `java-review/snippets/ch25/Chapter25Verify.java` (`javac` exit `0`, stdout verified).
- Generated `.class` files: `Chapter25Verify.class`, `Chapter25Verify$StaticNested.class`, `Chapter25Verify$MemberInner.class`, `Chapter25Verify$1LocalAdder.class`, `Chapter25Verify$1.class` (no `.class` file for lambda).
- `javap -p`: confirmed `final Chapter25Verify this$0;` in `MemberInner` and absent in `StaticNested`.
