# Chapter 24 Review Report

- **File:** `java/chapter_24_wrapper_classes_and_autoboxing.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | Compiled and ran `Chapter24Verify.java` (both default flags and `-Djava.lang.Integer.IntegerCache.high=200`), ran `javap -c`, and compiled `WidenThenBoxErr.java` (negative test). |
| 2 | Output | PASS | Every comment and output-prediction answer matches verified stdout (`127 == 127: true`, `128 == 128: false`, `true` with `high=200`, `NullPointerException`, `NumberFormatException`, `Double: false`, `Char: true false`, `Boolean: true`, `boxThenWiden: Integer`). |
| 3 | Claims | PASS | Separated JLS §5.1.7 guarantees from OpenJDK `IntegerCache.high` / `AutoBoxCacheMax` details; removed hype/`!`. |
| 4 | Attribution | PASS | Autoboxing/unboxing explicitly attributed to `javac` (proven via `javap -c` showing `Integer.valueOf` and `Integer.intValue`). |
| 5 | Consistency | PASS | Consistent with Ch 17 overload rules (exact → widening → boxing → varargs; widen-then-box illegal). |
| 6 | Forward references | PASS | Added `(see Ch 26)`, `(see Ch 29)`, `(see Ch 30–32)`, `(see Ch 36)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 1 SVG (`viewBox`), 1 `.table-scroll` table, 4 output-prediction checks, 6 4-part `.q-card`s matching plan, `24.7 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | `new Integer(n)` deprecated Java 9, deprecated for removal Java 16 (standard JDK API fact). |

## Snippets Compiled & Run

1. `java-review/snippets/ch24/Chapter24Verify.java` (default flags):
   - `127 == 127: true`, `127 equals 127: true`, `128 == 128: false`, `128 equals 128: true`
   - `Caught on unbox: NullPointerException`, `Caught in ternary: NullPointerException`
   - `p=127, v==127: true`, `Caught bad parse: NumberFormatException`
   - `exact: int 5`, `onlyWide: long 5`, `onlyBox: Integer 5`, `onlyVarargs: len=1`, `boxThenWiden: Integer`
   - `Double 1.0 == 1.0: false`, `Char 127 == 127: true`, `Char 128 == 128: false`, `Boolean true == valueOf: true`
2. With `-Djava.lang.Integer.IntegerCache.high=200`: `128 == 128: true`, `Char 128 == 128: false`.
3. `javap -c Chapter24Verify`: confirmed `invokestatic java/lang/Integer.valueOf:(I)Ljava/lang/Integer;` and `invokevirtual java/lang/Integer.intValue:()I`.
4. `java-review/snippets/ch24/WidenThenBoxErr.java`:
   ```
   WidenThenBoxErr.java:4: error: incompatible types: int cannot be converted to Long
           takeLong(5);
                    ^
   1 error
   ```
