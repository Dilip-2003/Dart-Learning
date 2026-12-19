# Chapter 01 Review Report — `chapter_01_java_foundations_jvm_jre_jdk_jit.html`

- **Branch:** `java-notes-review`
- **JDK Used:** `javac 21.0.13.1` / `OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)`
- **`verify_chapter.py`:** Not present in repository; equivalent automated checks run via PowerShell regex audit (results below).
- **`node --check subjects.js`:** PASS (exit code 0).

## 1. Mandatory 8-Point Self-Review

| # | Check | Result | Notes |
| :--- | :--- | :--- | :--- |
| 1 | Compile | PASS | `FirstProgram.java` and `NonStaticMain.java` compiled cleanly with `javac 21.0.13.1`. Terminal command block is a shell CLI fragment (not Java source). |
| 2 | Output | PASS | `java FirstProgram TCS`, `javap -c FirstProgram`, `java FirstProgram.class`, and `java NonStaticMain` all matched exact runtime output. |
| 3 | Claims | PASS | Removed/softened unsupported absolutes (`always install the JDK`, `compiles ... once`, `near-C++ speed`, `refuses to run`, `eliminates dangling pointers`, bytecode verification phrasing). |
| 4 | Attribution | PASS | Bytecode generation & `javap -c` output attributed to `javac`; interpretation, tiered JIT compilation, verification, and GC attributed to the JVM/HotSpot. |
| 5 | Consistency | PASS | Consistent with Ch 02 (8 primitives), Ch 13 (`static`), Ch 20 (`interface`), Ch 37 (GC), and Ch 01 Q1.6 / JEP 512 notes for Ch 13. |
| 6 | Forward references | PASS | Added explicit `(see Ch 02)`, `(see Ch 13)`, `(see Ch 20)`, `(see Ch 37)` forward links. |
| 7 | Hygiene | PASS | `<title>` matches Chapter 01; sections `1.1`–`1.10`; 3 unique SVGs with `viewBox`; 2/2 tables wrapped in `.table-scroll`; code bar title matches `public class FirstProgram`; 0 banned phrases; calm tone; 6/6 `.q-card`s with all 4 parts; Quick Revision box added. |
| 8 | Version | PASS | Verified via `search_web` (`openjdk.org` index): JDK 25 LTS GA Sept 16 2025, JEP 289 (Java 9), JEP 330 (Java 11), JEP 398 (Java 17), JEP 411 (Java 17), JEP 445 (Java 21 preview), JEP 486 (Java 24), JEP 512 (Java 25 final). Fixed false claim that Applets were removed in Java 17. *(Transparency: summaries retrieved via `search_web`, not direct raw HTML fetch.)* |

## 2. Automated HTML Gate Check

- `q-cards`: `6` (plan requires 6)
- `svgs`: `3` / `svg viewBox`: `3` (plan requires 3)
- `tables`: `2` / `table-scroll`: `2`
- `meta viewport`: `True`
- `overflow-x: hidden`: `True`
- `initPortalMode()`: `True`
- `../index.html?subject=java`: `True`
- Raw LaTeX `$...$`: `0`
- Banned phrases / hype words: `0`
- `node --check subjects.js`: exit code `0`

## 3. Change Log

| Location | Old text | New text | Why | Verified? |
| :--- | :--- | :--- | :--- | :--- |
| Sidebar nav (L633–634) | `1.8 Modern Java 17/21 Clarifications` | `1.8 Modern Java 17/21/25 Clarifications` + `1.10 Quick Revision` | Reflect Java 25 LTS updates and add Quick Revision link | reasoned |
| Sec 1.1 (L683–687) | `only understand`, `total gibberish!`, `simply refuses to run — ... every single platform!` | Calm technical phrasing (`operate on binary signals`, `will not run natively`) | Rule 2 (absolutes) & Rule 7 (tone) | reasoned |
| Fig 1.1 SVG (L721, L752) | Trailing `!` in diagram captions | Removed `!` | Rule 7 (tone) | reasoned |
| Sec 1.2–1.3 (L768–797) | Emoji/exclamation marks, `Eliminates dangling pointers`, `we'll master this in OOP!`, `checks that it doesn't forge pointers or overflow the stack`, `destroy C/C++'s core superpower!` | Calm tone; forward links `(see Ch 37)`, `(see Ch 20)`; accurate bytecode verification phrasing (`type safety, operand-stack bounds, and bytecode structure`) | Rules 2, 5, 6, 7 & technical accuracy | reasoned |
| Sec 1.4 (L807, L833, L845–851) | `The Genius of the JIT`, `only used`, `compiles ... once`, `near-C++ speed`, `...Compiler!` | `How the JIT ... Solves It`, `Advanced / optional` tag, tiered compilation & deoptimization note, `competitive peak speed` | Rules 2, 3, 7, 10 (no hype, no false "once" claim) | reasoned |
| Sec 1.5 (L937, L941) | `couldn't ... files!`, `As a programmer, you always install the JDK.` | Calm tone; `To compile Java source code locally, you typically install the JDK.` | Rule 2 (remove `always`) & Rule 7 | reasoned |
| Sec 1.7 (L985, L988, L1002, L1008–1025) | `Demo.java — Your First Runnable Java Program`, `Java 21 LTS`, informal `javap -c` comments | `FirstProgram.java` title matching `public class FirstProgram`; JDK 25 LTS link; exact `javap -c` comments; tagged `Advanced / optional` | Rules 1, 7, 8, 10 | compiled |
| Sec 1.8 (L1048) | `Standalone JRE Disappeared After Java 11` | `Oracle Stopped Shipping a Standalone JRE Installer in JDK 11` (noted third-party OpenJDK builds vary) | Rule 2 (spec/vendor accuracy) | reasoned |
| Sec 1.8 (L1053) | `Java Applets were deprecated in Java 9 and removed in Java 17` | `Applet API was deprecated in Java 9 (JEP 289) and deprecated for removal in Java 17 (JEP 398)`; `SecurityManager` deprecated for removal in 17 (JEP 411) and permanently disabled in 24 (JEP 486) | Factual fix (Applets were NOT removed in Java 17) | verified via `search_web` (`openjdk.org/jeps/289,398,411,486`) |
| Sec 1.8 (L1063–1064) | `java Demo.java`, no forward links | `java FirstProgram.java` with JEP 330 link; `(see Ch 02)` and `(see Ch 13)` | Rules 5, 7, 8 | verified via `search_web` (`openjdk.org/jeps/330`) |
| Q1.1–Q1.5 | Q1.2–Q1.5 missing parts of the 4-part `.q-card` structure; Q1.5 lacked exact error | Standardized all 6 Q&As to 4 parts (`1. Direct Answer`, `2. Step-by-Step Trace / Why`, `3. Common Mistake`, `4. Interview Takeaway`); added exact `java FirstProgram.class` error | Rule 9 & Rule 2 (exact output) | compiled/run (`java FirstProgram.class`) |
| Q1.6 | Missing part 3 (`Common Mistake`); vague `"finalized in later releases"` | Added part 3; exact `NonStaticMain` runtime error; cited JEP 445 (Java 21 preview) and JEP 512 (Java 25 final) with OpenJDK URLs | Rules 8, 9 | compiled/run (`NonStaticMain` on JDK 21) + JEP 512 via `search_web` |
| Sec 1.10 (new) | Missing Quick Revision box | Added concise Quick Revision section (`#sec-1-11`) | Rule 10 | reasoned |

## 4. Snippets Compiled & Run

### 1. `java-review/snippets/ch01/FirstProgram.java`
- `javac java-review\snippets\ch01\FirstProgram.java` → exit code `0` (no errors/warnings).
- `java -cp java-review\snippets\ch01 FirstProgram TCS` →
```text
Hello, Java World!
First CLI arg: TCS
```
- `javap -c -cp java-review\snippets\ch01 FirstProgram` →
```text
  public static void main(java.lang.String[]);
    Code:
       0: getstatic     #7                  // Field java/lang/System.out:Ljava/io/PrintStream;
       3: ldc           #13                 // String Hello, Java World!
       5: invokevirtual #15                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
       8: aload_0
       9: arraylength
      10: ifle          27
      13: getstatic     #7                  // Field java/lang/System.out:Ljava/io/PrintStream;
      16: aload_0
      17: iconst_0
      18: aaload
      19: invokedynamic #21,  0             // InvokeDynamic #0:makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
      24: invokevirtual #15                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      27: return
```
- `java -cp java-review\snippets\ch01 FirstProgram.class` →
```text
Error: Could not find or load main class FirstProgram.class
Caused by: java.lang.ClassNotFoundException: FirstProgram.class
```

### 2. `java-review/snippets/ch01/NonStaticMain.java`
- `javac java-review\snippets\ch01\NonStaticMain.java` → exit code `0` (no errors/warnings).
- `java -cp java-review\snippets\ch01 NonStaticMain` →
```text
Error: Main method is not static in class NonStaticMain, please define the main method as:
   public static void main(String[] args)
```

## 5. Snippets NOT Compiled

- **Terminal commands block (Sec 1.7):** Shell CLI commands (`javac`, `java`, `javap`) — executed individually above, not compiled as a Java file.
- **Java 25 instance `main` behavior (JEP 512, mentioned in Q1.6):** Cannot be executed on installed JDK `21.0.13.1` (not runtime-verified on JDK 25).
