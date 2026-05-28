# Homework 2

This folder contains the source code for Homework 2 of CM1210.

## Files included
- `input.txt`
- `insertionSort.java`
- `main.java`
- `mergeSort.java`
- `MyArrayQueue.java`
- `Queue.java`
- `RemoveWords.java`
- `sortMethod.java`
- `stopwords.txt`

This homework covers basic algorithms and data structures in Java:
- `insertionSort.java` and `mergeSort.java` implement two classic sorting algorithms.
- `Queue.java` and `MyArrayQueue.java` define queue behavior and a custom array-backed queue implementation.
- `RemoveWords.java` removes stop words from text using `stopwords.txt`.
- `main.java` runs the demo and ties the sorting and word-removal utilities together using `input.txt`.

## How to compile and run

```bash
cd HW2
javac *.java
java main
```

## Example input/output

- `input.txt` contains the raw sample text data.
- `stopwords.txt` contains common stopwords that should be filtered out.

When you run `main`, the output includes:
- `Removed list:` — the input text split into words with stopwords removed.
- `Insertion sort:` — the filtered list sorted by insertion sort.
- `Merge sort:` — the filtered list sorted by merge sort.
- Timing information for sorting 100, 200, and 500 words.
- The number of move operations recorded by each sorting algorithm.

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

> Note: The `main.java` file is the driver program for Homework 2.
