# OOP Assignment 1 - Classes and Objects

A Java console solution for the gym locker assignment.

## Requirements

- Java 17 or newer (the project was compiled and tested with Java 21).
- No external libraries and no collection classes are used. The implementation uses arrays.

## Compile

From the project folder:

```bash
javac src/*.java
```

On Windows PowerShell or Command Prompt, this also works:

```bat
javac src\*.java
```

## Run the program

```bash
java -cp src Main
```

The program starts with six lockers sized 10, 20, 20, 30, 50, and 80 liters. Available commands:

```text
put Aliya 15
put Dias 25
take Aliya
where Dias
status
report
day 261960
exit
```

`day <barcode>` runs Task 4. Replace `261960` with your own six-digit barcode before submitting.

## Run tests

```bash
java -cp src LockerRoomTests
```

The test harness contains 14 checks for valid and invalid values, locker selection, tie-breaking, exact capacity, duplicate assignment, refusal, taking, lookup, reporting, and room capacity.

## Files

- `src/Student.java` - student data and bag-size validation.
- `src/Locker.java` - one locker and its owner.
- `src/LockerRoom.java` - locker array and locker allocation/reporting rules.
- `src/Main.java` - console commands and Task 4 sequence.
- `src/LockerRoomTests.java` - simple test harness.
- `UML.png` / `UML.dot` - class diagram and its Graphviz source.
- `evidence/` - output logs used in the report.

## Before submitting

1. Replace the example barcode `261960` in the report with your own six-digit barcode and regenerate the Task 4 output.
2. Add your real GitHub repository URL to the report.
3. Make sure the repository is public or otherwise accessible to your instructor.
4. Review the classes and practise explaining the allocation algorithm and the test cases.


Personal Task 4 barcode: `261960`. Bag sizes for S1-S6: `15, 35, 10, 50, 35, 5` liters. S5 is refused because the remaining free lockers at that point are 20 l and 30 l; the `take S5` step therefore correctly reports that S5 has no locker. Final report: `Occupied volume: 210 l (bags 135 l, empty 75 l)`.
