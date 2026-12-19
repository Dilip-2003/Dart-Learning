# Chapter 17 Review Report

- **File:** `java/chapter_17_compile_time_polymorphism_and_method_hiding.html`
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All code snippets wrapped in full classes with `main` and verified in `java-review/snippets/ch17/Chapter17Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Fixed Q1 bug (`"String: null"` → `"String"`). Every comment matches real stdout (`String`, `Object`, `int: 65`, `int: 5`, `long: 5`, `eat(Animal)`, `eat(Dog)`, `Long: 5`, `Parent static greet()`, `10`, `20`). |
| 3 | Claims | PASS | Removed `!` and softened absolute phrasing (`never polymorphic` → `do not participate in overriding`); kept spec-guaranteed rules (`static`/`private`/`final` cannot be overridden; widen-then-box is illegal). |
| 4 | Attribution | PASS | Overload selection, `invokestatic`, and field resolution correctly attributed to `javac`; runtime override dispatch to JVM. |
| 5 | Consistency | PASS | Consistent with Ch 16 (field hiding) and Ch 18 (runtime dispatch). |
| 6 | Forward references | PASS | Added `(see Ch 18)`, `(see Ch 24)`, `(see Ch 26)`, `(see Ch 28)`. |
| 7 | Hygiene | PASS | Fixed `<title>` (was Chapter 06), wrapped both snippets in classes with `main`, kept 1 SVG (`viewBox`) and 1 `.table-scroll` table, standardized 6 Q&As to 4-part format, added `17.5 Quick Revision`, 0 banned phrases, 0 raw LaTeX. |
| 8 | Version / JEP | PASS | No unverified version/JEP claims. |

## Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| `<title>` | `Chapter 06: 1D Arrays &amp; Linear RAM Internals` | `Chapter 17: Compile-Time Polymorphism &amp; Method Hiding` | Wrong copied title | HTML check |
| `17.1` | Fragment `OverloadTraps.java`, no `char`/`int`/`long`, `!` | Wrapped in `class OverloadTraps` with `main`, added `char`/`int`/`long` example, forward refs, calm tone | Runnable code + optional enhancement | Compiled & run |
| `17.2` | Fragment `MethodHidingDemo.java`, `!` | Wrapped in `class MethodHidingDemo` with `main`, calm tone | Runnable code | Compiled & run |
| `17.4` Q1 | `it prints "String: null" without crashing!` | `it prints "String" without throwing.` | **Real output bug** | Compiled & run |
| `17.4` Q1–Q6 | Mixed labels, `!` | Standardized 4-part labels, calm tone, forward refs | Standard compliance | Reasoned |
| `17.5` | Missing | Added `17.5 Quick Revision` + sidebar link | Standard compliance | HTML check |

## Snippets Compiled & Run

- `java-review/snippets/ch17/Chapter17Verify.java` (`javac` exit `0`, actual stdout):
  ```
  === OverloadTraps ===
  String
  Object
  === char / int / long ===
  int: 65
  int: 5
  long: 5
  === eat(Animal) vs eat(Dog) ===
  eat(Animal)
  eat(Dog)
  === boxLong ===
  Long: 5
  === MethodHiding & FieldHiding ===
  Parent static greet()
  Parent static greet()
  p.x = 10
  ((Child) p).x = 20
  ```

## Snippets NOT Compiled

- None.
