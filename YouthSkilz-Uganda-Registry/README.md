# YouthSkilz Uganda Registry

A complete, dependency-free Java 17+ console application demonstrating OOP,
conditional branching, typed collections, lookup, and a controlled input loop.

## Project structure

```text
YouthSkilz-Uganda-Registry/
  src/
    Main.java                  Interactive menu and input validation
    YouthParticipant.java      Encapsulated domain object and grant rules
    YouthRegistryManager.java  ArrayList storage, iteration, lookup and updates
  tests/
    RegistryTests.java         Dependency-free regression checks
  README.md
  REQUIREMENTS.md              Mapping to all four assessment parts
  SAMPLE-OUTPUT.txt            Real captured console session
  run.bat
  test.bat
```

## Using the menu

1. Register a participant with a unique ID, name, age, district, skill track,
   and attendance percentage. Tracks: Digital Skills, Tailoring, Agribusiness.
2. List complete details and summary counts for every record.
3. Search by national ID; matching ignores case and surrounding spaces.
4. Update attendance and recompute the participant's grant tier.
5. Exit. End-of-input also terminates gracefully and closes the Scanner.

Invalid numbers, blank text, duplicate IDs, and non-finite percentages are rejected.
Records are stored in an ArrayList **only for the current session**. They do not
persist after exit. There are no external dependencies or network connections.

## Illustrative grant rules (not official Uganda policy)

- Age outside 18-35 inclusive: INELIGIBLE, UGX 0.
- Age 18-35 and attendance below 80%: PENDING, UGX 0.
- Age 18-35 and attendance 80% to below 90%: Standard tier, UGX 100,000.
- Age 18-35 and attendance 90-100%: Gold tier, UGX 150,000.

Grant balance represents an **assessed demo amount**, not a payment or wallet.
Evaluation replaces the amount; repeated evaluation never adds money.
No real mobile-money transfer is performed. Sample names and IDs are fictional.
National IDs are illustrative identifiers, not validated official document numbers.

## Tests

Run `test.bat`, or in Command Prompt / PowerShell 7+:

```bat
javac -d out src/*.java tests/*.java && java -cp out RegistryTests
```

In PowerShell 5.1, run the compile command first, then run the Java command only
when `$LASTEXITCODE -eq 0`. Tests throw AssertionError on failure; no libraries
or JVM assertion flags are required.

## IDE notes

- VS Code: install the Extension Pack for Java, open the extracted folder,
  then use Run above `Main.main` or the terminal command.
- IntelliJ: open the folder, select JDK 17+, mark `src` as Sources Root, and
  run `Main.main`. No package declaration is used to keep terminal use simple.

The companion website displays these exact files for review and download.
It does not execute Java in the browser or simulate the console application.
