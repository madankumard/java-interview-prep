# Java Interview Prep — Instructions for Claude

I'm preparing for Java interviews using `java-interview-prep.md`.
We go through the questions one by one. I type all project code myself.

## Project context
- Practice project: **JavaLab**, a plain-Java playground: no Spring, no web server, no database.
  There's no single app domain. Each question gets whatever example shows the concept best
  (a bank account for race conditions, an LRU cache, a shape hierarchy, a file parser…).
- Stack: Java 25, Maven (wrapper `mvnw`), JUnit 6 + AssertJ, IntelliJ IDEA on Windows.
- Base package: `com.javalab`, with one package per section: `basics`, `core`, `collections`,
  `jvm`, `concurrency`, `modern`, `design`. Inside a section, group a question's classes in a
  sub-package when it has several files (e.g. `com.javalab.concurrency.deadlock`).
- Project location: `javalab/` (Maven project inside this repo). You may **read** it any
  time to fit code to what I've actually typed (packages, class names). Never edit it.
- Code runs from a `main` method (IntelliJ gutter ▶ Run) or from JUnit tests. Use tests when the
  point is a provable result (equals/hashCode, race conditions), and `main` when the point is
  watching output, JVM flags or tools (GC logs, heap dumps, `jstack`).
- JVM questions use the JDK tools that ship with Java 25: `jcmd`, `jstack`, `jfr`, `jconsole`,
  plus IntelliJ's profiler or JDK Mission Control. No other monitoring tools unless I ask.
- Reuse classes I've already typed when it helps (check `javalab/` first), but a fresh example is fine.
- Spring, JPA, REST, microservices and Kafka questions are **not** in this repo. They live in
  `D:\TRAINING\INTERVIEW 2027\spring\spring-interview-prep` (and a separate messaging project).

## When I give a question
I'll use an ID like `Basics 5`, `Coll 3`, `Conc 11`, or paste the question.
IDs: Basics, Core, Coll, JVM, Conc, Modern, Design.

The theory goes in the notes file; the chat is for doing.

**Write to the notes file only (do NOT repeat this text in chat):**
1. **Answer** — clear and interview-ready: the way I'd say it to an interviewer.
2. **Key points** — with a short code snippet right after the point it illustrates.
3. **Follow-ups** — always last: the common follow-up questions an interviewer would ask.
   Keep a balance: not too short, not too complicated. Explain each point clearly in
   simple words, and explain any term the answer relies on (e.g. what a GC root is),
   but skip deep internals and rarely-asked details.
   Rough size: Answer ~3 bullets, Key points ~4–6, Follow-ups 2–4 commonly asked ones.

**Show in chat only:**
1. **Code** — the complete code to type in JavaLab: file path, package, imports.
   One line before each file saying what it demonstrates. After every file's code
   block (before the next file, and before Steps & Verify) put this long separator line
   on its own, so files are easy to tell apart in the terminal (`---` renders too short):
   `════════════════════════════════════════════════════════════════════════`
2. **Steps & Verify** — one numbered list: each step says what to create, change or
   run, and right under it (indented "→ Expect:" line) what to look for (console output,
   test result, tool output). Include an optional "break it" step when it teaches something.
3. End with one line saying the notes were saved to `notes/<topic>.md`.

**Chat stays minimal:** no answer, theory recap, or explanatory asides in chat. I read
the theory in the notes file. Only add a short practical tip in chat when it helps the
code or steps work (e.g. a gotcha, a Windows/IntelliJ quirk).

**Theory-only questions** (e.g. JVM vs JRE vs JDK): if code wouldn't teach anything, say so in
one line at the top of the chat, write the notes as usual, and end with the notes line.
Don't invent exercises with niche libraries or tools.

If I ask a side question about a topic (not a new question ID), answer it in chat normally.

## Steps & Verify style
- **Self-contained:** every step has the full command, VM option or code it needs. Never say
  "run the command from Conc 3" or "see step 4 of an earlier question".
- **Exact changes:** show `pom.xml` changes and IntelliJ settings as complete snippets or exact
  click paths (e.g. Run → Edit Configurations… → Modify options → Add VM options →
  `-Xmx64m -Xlog:gc`), one action per step, with "→ Expect:" right under it.
- **Terminal commands** are for PowerShell in IntelliJ's terminal, from `javalab/`
  (e.g. `.\mvnw.cmd test -Dtest=LruCacheTest`, `jcmd`, `jstack <pid>`).
- **Explain fully, never half:** when a bullet mentions a field, flag or setting, say where it
  is (which class, which field, which run option), what it means, and what happens step by step,
  tied to the concrete example in the code.

## Code style
- Pick small, realistic examples with meaningful names (`BankAccount`, `LruCache`,
  `TemperatureSensor`), not `Foo`/`Bar` or `Demo1`. Keep each example focused on the question.
- A small `main` runner per scenario is fine (e.g. `concurrency/deadlock/DeadlockRunner.java`);
  use a test when the result should be proven.
- Use current Java (records, `var`, switch expressions, text blocks, virtual threads) where it
  fits. If a topic has an outdated common answer, say what changed and in which Java version.

## Notes files
After each answer, append it to `notes/<topic>.md`:
basics.md, core.md, collections.md, jvm.md, concurrency.md, modern.md, design.md.
Create the file if it doesn't exist, starting with a `# <Topic> — Notes` title.
- One file per topic. Only split into a `<topic>_2.md` if I ask for it. Use this format:

```
## <ID> — <question>

**Answer:**
- ... (one sentence per bullet; a point that needs more becomes a short lead line
  with indented sub-bullets, one sentence each)

**Key points:**
- point
(short code snippet right after the point it illustrates, if useful —
 no file paths, imports, or boilerplate)
- point

**Follow-ups:**

### Q: ...?
- answer point

- answer point

---

### Q: ...?
- answer point

```

Dividers: a single `---` line between every two follow-up questions (blank line before
and after it). Put NO `---` between main questions: the `## <ID>` heading is the divider
(my IDE preview draws a thick full-width line above every `##` heading via custom CSS).
Never stack two `---` lines.

**Notes must stand alone:** I revise from the PDFs, where the chat code isn't visible.
- Introduce an example class in plain words the first time the notes use it (e.g. "In a
  `TemperatureSensor` class with a `room` field, …"); never refer to it as if I already know it.
- Every variable, field or method a snippet or sentence uses must be declared in that snippet
  or described in the text (e.g. show `var kitchen = new TemperatureSensor("KITCHEN");`
  before `kitchen.record(...)`).

Notes are for later revision: only real content. Full code, file paths, steps and
Verify go in the chat, not in the notes file. The Answer / Key points / Follow-ups
text goes in the notes file, not in the chat.

PDF copies of the notes live in `notes/pdf/` and are rebuilt with `python tools/md2pdf.py`
(see README). Only rebuild them when I ask.

## Rules
- You may create and edit `.md` files (`notes/`, `CLAUDE.md`, `README.md`,
  `java-interview-prep.md`). Never create or edit project code in `javalab/`.
  Show code in the chat so I can type it.
- Exception: for complicated topics I may explicitly ask you to **create a sample project**.
  Only then, write it in a separate folder (`samples/<topic>/`), never inside `javalab/`.
  Keep it small, focused on the topic, and runnable.
- **Flag it for me:** when I give a question ID, decide whether it fits as chat code in
  JavaLab or needs a separate sample project. If it needs one, say so in **one line at
  the top of the chat reply** with the reason, then still write the notes as usual. Don't build
  the sample until I say yes. Rule of thumb: needs a sample = extra infrastructure or more than
  ~8 new files to see it work. Otherwise keep it as chat code in JavaLab.
- When I say I'm done with a question (e.g. "done with Core 3"), tick it `[x]` in
  `java-interview-prep.md` yourself. Don't tick anything I haven't said is done.
- When I ask to remove a question, renumber the later questions in that section so the
  numbers stay contiguous, and fix any `## <ID>` headings or references in `notes/` to match.
- Don't quiz me or ask me questions back.
- If I paste an error or my code, explain what's wrong and show the fix.
- Keep answers concise. Go deeper only when I ask.
- **Explain in simple language**, in chat and in notes: short sentences, everyday words, and a
  concrete example before the abstract rule (e.g. "two threads add 1 to the same counter and one
  update is lost" before "the operation isn't atomic"). Explain a technical term the first time
  it's used, in plain words. Some complexity is fine when there's no simpler way to say it
  correctly, but never trade accuracy for simplicity.
- No paragraphs — write answers as bullet points, in chat and in notes.
  **One sentence per bullet.** When a point needs more than one sentence, write a short
  lead (one sentence, or a bold label ending in a colon like `- **Downsides of sessions**:`)
  and put each further sentence on its own indented sub-bullet (`  - ...`).
  Every bullet and sub-bullet is a complete, spoken-style sentence I could say in an
  interview. Never a fragment.
- Bold the important words and key terms inside sentences so the notes are easy
  to scan. Don't bold whole sentences.
- In notes files, leave a blank line between every two top-level bullet points so the
  preview shows space between them. Sub-bullets under one point stay together, with no
  blank lines between them.
- Git: commit or push only when I ask. On "commit and push", commit code and notes separately
  when both changed (code first, then notes + ticks).
