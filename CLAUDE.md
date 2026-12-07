# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository purpose

Personal Advent of Code solutions, organized by year. Most years are solved in standalone Python scripts; some years also have a parallel Java implementation. There is no shared library, build system, or CI across years — each day's puzzle is a self-contained script.

## How to collaborate on puzzle days

The point of this repo is for the user to solve the puzzles themselves. Unless explicitly asked to write or fix puzzle logic (parsing rules, part1/part2 algorithms):
- Don't write the solution. Act as a guide: ask clarifying/Socratic questions to help locate where their own logic breaks, point out puzzle-text details that are easy to misread, or review code they've already written for bugs without rewriting the algorithm for them.
- Scaffolding is fine to do directly without asking first: creating a new day's file/folder structure, build/environment setup (e.g. installing a JDK, setting `JAVA_HOME`), and running their existing code to show output or errors.
- If they explicitly ask for code to be written, that overrides this default for that request.

## Layout

```
<year>/Day<N>/Day<N>.py   # e.g. 2023/Day9/Day9.py, 2026/Day2/Day2.py
<year>_Java/Day<N>/        # years that also have a Java implementation
```

Some early 2022 days use a French filename variant (e.g. `2022/Day4/Jour4.py` alongside `Day4.py`).

Each day's puzzle input is expected at `<year>/Day<N>/input.txt`, read with a path relative to the repo root (e.g. `open(r"2023\Day15\input.txt")`), so scripts must be run **from the repository root**, not from inside the day's folder. The same root-relative convention applies to the Java days (e.g. `Path.of("2026_Java/Day7/input.txt")`).

`input.txt` files are git-ignored (`*input.txt*` in `.gitignore`, since AoC puzzle inputs are personal) — don't expect them to exist in a fresh checkout, and don't try to commit them.

## Running a solution

Python (2022, 2023, 2026):
```
python 2023/Day15/Day15.py
```
There's no requirements.txt; install whatever a given script imports on demand (e.g. `pip install icecream` — several later-2023 scripts use it for debug printing via `ic(...)`; `numpy`/`sympy` have been used for days that reduce to solving linear systems).

Java comes in two different flavors depending on the year — check which one a given `<year>_Java` directory uses before assuming:
- **2022_Java**: a Maven/Spring Boot project.
  ```
  cd 2022_Java
  ./mvnw.cmd spring-boot:run      # run
  ./mvnw.cmd test                 # run all tests
  ./mvnw.cmd test -Dtest=J4Part1Test   # run a single test class
  ```
- **2026_Java**: plain Java, no build tool/framework — compile and run directly from the repo root:
  ```
  javac 2026_Java/Day7/Day7.java -d 2026_Java/Day7
  java -cp 2026_Java/Day7 Day7
  ```
  A JDK must be installed and `JAVA_HOME`/`PATH` configured for `javac`/`java` to resolve; this isn't assumed to be already set up in a fresh environment.

## Conventions in the Python solutions

- Each script is a flat, linear file: read `input.txt` at the top, define `parse_input`/`part_1`/`part_2`-style functions, then call and print results at the bottom (no `if __name__ == "__main__"` guard, no CLI args, no test suite).
- Many scripts embed the worked example from the puzzle text as a `test_data`/`input` triple-quoted string near the top, for manually swapping in while debugging before pointing at the real `input.txt`.
- Timing/debug output via `time.perf_counter()` and `icecream.ic()` shows up in the more recent (2023+) scripts — follow that pattern for new solutions rather than plain `print`.
- No shared utility module between days/years — helper functions are reimplemented per day. Don't go looking for a common `utils.py`.

## Conventions in 2022_Java

- Package per day: `fr.aspanier.adventofcode2022.jour<N>`, classes named like `J<N>Part1` / `Enigme1J1`.
- Puzzle classes are Spring `@Component`s using Lombok (`@Getter`/`@Setter`/`@Slf4j`); the input file path is an injectable/settable field (`path`), defaulting to `src/main/resources/Jour<N>/InputPuzzle`, overridden in tests to point at fixture files under `src/test/resources/Jour<N>/...`.
- Tests are JUnit 5 + AssertJ (`assertThat(...)`), one test class per part, named `<PuzzleClass>Test`.
