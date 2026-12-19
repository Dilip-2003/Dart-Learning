# Chapter 26 Review Report

- **File:** `java/chapter_26_io_object_class_equals_hashcode_clone.html` (NEW)
- **JDK used:** `javac 21.0.13.1` / OpenJDK Temurin `21.0.13.1+2-LTS`
- **Commit:** pending

## 8-Point Self-Review

| # | Check | Result | Notes |
| :- | :--- | :--- | :--- |
| 1 | Compile | PASS | All snippets verified in `java-review/snippets/ch26/Chapter26Verify.java` (`javac` exit `0`). |
| 2 | Output | PASS | Verified stdout matches every comment (`Bad: age=21, name=''`, `Good: age=21, name='Asha Rao'`, `badMap=null`, `goodMap=One`, `Object ref equals: false`, `Student ref equals: true`, `Shallow b1.nums[0] = 99`, `CopyCtor c1.nums[0] = 10`). |
| 3 | Claims | PASS | Noted interfaces do not extend `Object` (JLS §9.2); noted copy constructors are *usually* preferred; no unverified absolutes. |
| 4 | Attribution | PASS | `Object` contracts vs OpenJDK identity `hashCode()` derivation clearly separated. |
| 5 | Consistency | PASS | Consistent with Ch 12 (copy constructor), Ch 18 (`equals` overload trap), and Ch 31 (`HashMap` buckets). |
| 6 | Forward references | PASS | Added `(see Ch 18)`, `(see Ch 24)`, `(see Ch 31)`, `(see Ch 36)`. |
| 7 | Hygiene | PASS | Correct `<title>`, 1 SVG (`viewBox`), 1 `.table-scroll` table, 6 4-part `.q-card`s matching plan, `26.6 Quick Revision`, registered in `subjects.js`, 0 raw LaTeX, 0 banned phrases. |
| 8 | Version / JEP | PASS | Pattern `instanceof` (Java 16+) verified on JDK 21. |

## Snippets Compiled & Run

- `java-review/snippets/ch26/Chapter26Verify.java` (`javac` exit `0`, stdout verified).
