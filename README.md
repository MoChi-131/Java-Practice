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

> Note: If any classes use packages or require a different entry point, adjust the `java` command accordingly.
