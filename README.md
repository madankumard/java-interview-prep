# JavaLab — Java Interview Prep

A hands-on practice project for Java interviews.
Every feature here exists to answer an interview question in `java-interview-prep.md`.
JavaLab is a plain-Java playground (no Spring, no web, no database) with a small, focused example per question,
so the code shows Java itself: OOP, collections, streams, concurrency and the JVM.

## Repo layout
```
├── CLAUDE.md                  # How Claude Code helps in this repo
├── java-interview-prep.md     # Question bank (tick as you go)
├── notes/                     # Revision notes, written by Claude per question
│   └── pdf/                   # Dark-theme PDF exports of the notes
├── tools/md2pdf.py            # Regenerates notes/pdf from notes/*.md
└── javalab/                   # The plain-Java Maven app (you type this code)
```

## Setup
1. Install Java 25 (JDK), IntelliJ IDEA, Git.
2. Open the repo in IntelliJ, then right-click `javalab/pom.xml` → **Add as Maven Project**.
3. File → Project Structure → Project → SDK: **25**.
4. In IntelliJ's terminal: `cd javalab` then `.\mvnw.cmd test` → `BUILD SUCCESS`.
5. Open IntelliJ's terminal at the repo root and run `claude`.

## Daily workflow
1. Ask Claude Code the next question by ID, e.g. `Basics 1`.
2. Read the answer in `notes/`.
3. Type the code into `javalab/`, run it, check it works.
4. Tell Claude "done with Basics 1" to tick it, then commit.

## Regenerating the PDFs
The PDFs in `notes/pdf/` don't update on their own when the notes change. Rebuild them after editing `notes/*.md`.

1. One-time setup: Python 3, Google Chrome (standard install path), and the Markdown renderer:
   ```
   pip install markdown-it-py pygments
   ```
2. From the repo root, rebuild what you need:
   ```
   python tools/md2pdf.py                    # every notes/*.md -> notes/pdf/<name>.pdf (dark)
   python tools/md2pdf.py notes/basics.md    # just one file
   python tools/md2pdf.py --theme light      # light version -> notes/pdf/<name>-light.pdf
   ```
3. Commit the updated PDFs together with the notes change.

## What I learned
Log bugs you hit and fixed — great interview stories.

| Date | Topic | What happened / what I learned |
|------|-------|--------------------------------|
|      |       |                                |
