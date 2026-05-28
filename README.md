# CM1210 Homework

This repository contains the Java source code for Homework 1 and Homework 2 from CM1210.

## Folder structure

- `HW1/`
  - `Q1/` — Homework 1 Question 1 Java code
  - `Q2/` — Homework 1 Question 2 Java code and `dates.txt`
- `HW2/` — Homework 2 Java code and sample input files

## Homework 1

### Q1
- `Assignment1.java`
- `Assignment1Test.java`
- `SimpleDate.java`

This question implements a Java assignment program with a separate test driver. It demonstrates object-oriented design, class interaction, and date handling through the `SimpleDate` helper class.

### Q2
- `Assignment1.java`
- `DataApp.java`
- `Format.java`
- `Loader.java`
- `SimpleDate.java`
- `dates.txt`

This question builds a small data application that reads date records from `dates.txt`, parses them with `Loader`, formats them using `Format`, and displays results in `DataApp`.

## Homework 2

- `input.txt`
- `insertionSort.java`
- `main.java`
- `mergeSort.java`
- `MyArrayQueue.java`
- `Queue.java`
- `RemoveWords.java`
- `sortMethod.java`
- `stopwords.txt`

This homework includes implementations of insertion sort, merge sort, a queue class, a word-removal utility, and a main driver program.

## How to compile and run

### Homework 1, Question 1
```bash
cd HW1/Q1
javac *.java
java Assignment1
```

### Homework 1, Question 2
```bash
cd HW1/Q2
javac *.java
java Assignment1
```

### Homework 2
```bash
cd HW2
javac *.java
java main
```

## Example input/output

### Homework 1, Question 1
- Run `Assignment1` to execute the primary assignment logic. This question does not require a separate input file.
- Example output will include the results of the assignment and any test-driven behavior from `Assignment1Test` when executed.

### Homework 1, Question 2
- Run `Assignment1` in `HW1/Q2` to load and format date data from `dates.txt`.
- Example output will show the loaded date records after parsing and formatting by `DataApp`.

### Homework 2
- `HW2/input.txt` contains sample text.
- `HW2/stopwords.txt` contains common stopwords that will be removed.
- Running `main` produces a filtered word list and then sorts it with insertion sort and merge sort.

Sample output:
```text
Removed list:
[Cybersecurity, now, listed, top, priorities, globally, according, latest, Annual, Global, CEO, Survey, by, PwC, sitting, only, behind, pandemic, terms, extreme, concerns, ...]
Insertion sort:
[... sorted words ...]
Time taken to sort 100 words: 1234 microsecond(s)
Time taken to sort 200 words: 2345 microsecond(s)
Time taken to sort 500 words: 3456 microsecond(s)
Number of move: 1234
Merge sort:
[... sorted words ...]
Time taken to sort 100 words: 567 microsecond(s)
Time taken to sort 200 words: 678 microsecond(s)
Time taken to sort 500 words: 789 microsecond(s)
Number of move: 1234
```

> Note: Actual timing values vary by system and input size.

> Note: If any classes use packages or require a different entry point, adjust the `java` command accordingly.
