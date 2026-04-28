# Assignment 3: Sorting and Searching Algorithm Analysis System

## Project Overview

This project is a Java program that analyzes and compares sorting and searching algorithms.

The selected algorithms are:

- **Basic Sorting:** Bubble Sort
- **Advanced Sorting:** Quick Sort
- **Searching:** Binary Search

The purpose of the experiment is to test how different algorithms perform on arrays of different sizes and different input types.

The program tests:

- Small arrays: 10 elements
- Medium arrays: 100 elements
- Large arrays: 1000 elements
- Random arrays
- Sorted arrays

Execution time is measured using `System.nanoTime()`.

---

## Algorithm Descriptions

## Bubble Sort

Bubble Sort is a simple sorting algorithm. It compares neighboring elements and swaps them if they are in the wrong order.

In this project, Bubble Sort also uses an optimization: if the array is already sorted and no swaps are made, the algorithm stops early.

### Bubble Sort Time Complexity

| Case | Complexity |
|---|---|
| Best Case | O(n) |
| Average Case | O(n²) |
| Worst Case | O(n²) |

Bubble Sort is easy to understand, but it becomes slow when the array size increases.

---

## Quick Sort

Quick Sort is an advanced sorting algorithm. It selects a pivot element and divides the array into smaller parts. Then it sorts those parts recursively.

In this project, the pivot is selected from the middle of the array.

### Quick Sort Time Complexity

| Case | Complexity |
|---|---|
| Best Case | O(n log n) |
| Average Case | O(n log n) |
| Worst Case | O(n²) |

Quick Sort is usually much faster than Bubble Sort for large random arrays.

---

## Binary Search

Binary Search is a searching algorithm that works only on sorted arrays. It checks the middle element of the array and removes half of the search area in each step.

### Binary Search Time Complexity

| Case | Complexity |
|---|---|
| Best Case | O(1) |
| Average Case | O(log n) |
| Worst Case | O(log n) |

Binary Search is very efficient because it does not check every element one by one.

---

## Experimental Results

The table below shows the execution time results from the program output.

| Array Size | Input Type | Bubble Sort Time | Quick Sort Time | Binary Search Time | Faster Sorting Algorithm |
|---|---|---:|---:|---:|---|
| 10 | Random | 12,100 ns | 6,400 ns | 4,600 ns | Quick Sort |
| 10 | Sorted | 2,600 ns | 3,100 ns | 1,300 ns | Bubble Sort |
| 100 | Random | 385,500 ns | 27,800 ns | 2,100 ns | Quick Sort |
| 100 | Sorted | 5,800 ns | 26,000 ns | 1,800 ns | Bubble Sort |
| 1000 | Random | 5,744,700 ns | 123,000 ns | 2,600 ns | Quick Sort |
| 1000 | Sorted | 10,700 ns | 25,900 ns | 1,600 ns | Bubble Sort |

---

## Program Output Example

```text
Sorting and Searching Algorithm Analysis
Selected algorithms:
Basic Sort: Bubble Sort
Advanced Sort: Quick Sort
Search: Binary Search

Array size: 10

Input type: Random Array
Bubble Sort time: 12100 ns
Quick Sort time: 6400 ns
Binary Search time: 4600 ns
Result: Quick Sort was faster in this test.

Input type: Sorted Array
Bubble Sort time: 2600 ns
Quick Sort time: 3100 ns
Binary Search time: 1300 ns
Result: Bubble Sort was faster in this test.

Array size: 100

Input type: Random Array
Bubble Sort time: 385500 ns
Quick Sort time: 27800 ns
Binary Search time: 2100 ns
Result: Quick Sort was faster in this test.

Input type: Sorted Array
Bubble Sort time: 5800 ns
Quick Sort time: 26000 ns
Binary Search time: 1800 ns
Result: Bubble Sort was faster in this test.

Array size: 1000

Input type: Random Array
Bubble Sort time: 5744700 ns
Quick Sort time: 123000 ns
Binary Search time: 2600 ns
Result: Quick Sort was faster in this test.

Input type: Sorted Array
Bubble Sort time: 10700 ns
Quick Sort time: 25900 ns
Binary Search time: 1600 ns
Result: Bubble Sort was faster in this test.
```

---

## Analysis Questions

### Which sorting algorithm performed faster? Why?

For random arrays, **Quick Sort** performed faster than Bubble Sort. This is because Quick Sort divides the array into smaller parts and sorts them recursively. Its average time complexity is **O(n log n)**, which is much better than Bubble Sort's **O(n²)**.

For sorted arrays, **Bubble Sort** performed faster in these tests. This happened because the Bubble Sort implementation has an early stop optimization. If the array is already sorted, no swaps are made, and the algorithm finishes quickly.

---

### How does performance change with input size?

As the array size increased, the execution time also increased.

For random arrays:

- Bubble Sort increased from **12,100 ns** for 10 elements to **5,744,700 ns** for 1000 elements.
- Quick Sort increased from **6,400 ns** for 10 elements to **123,000 ns** for 1000 elements.

This shows that Bubble Sort becomes much slower as the input size grows, while Quick Sort handles larger arrays much more efficiently.

---

### How does sorted vs unsorted data affect performance?

Sorted data affected Bubble Sort strongly. On sorted arrays, Bubble Sort was very fast because it did not need to make swaps and stopped early.

For example:

- On a random array of 1000 elements, Bubble Sort took **5,744,700 ns**.
- On a sorted array of 1000 elements, Bubble Sort took only **10,700 ns**.

Quick Sort was still fast, but for already sorted arrays in this experiment, Bubble Sort was faster because of the early stop optimization and lower overhead.

---

### Do the results match the expected Big-O complexity?

Yes, the results mostly match the expected Big-O complexity.

Bubble Sort is **O(n²)** on average, so it became much slower on larger random arrays. Quick Sort is **O(n log n)** on average, so it performed much better on larger arrays.

The sorted array results also make sense because optimized Bubble Sort can reach **O(n)** in the best case.

---

### Which searching algorithm is more efficient? Why?

This project uses **Binary Search**. Binary Search is efficient because it divides the search area in half on every step. Its time complexity is **O(log n)**.

The results show that Binary Search stayed very fast even when the array size increased.

For example:

- 10 elements random array: **4,600 ns**
- 100 elements random array: **2,100 ns**
- 1000 elements random array: **2,600 ns**

The time does not increase much because Binary Search does not check every element.

---

### Why does Binary Search require a sorted array?

Binary Search requires a sorted array because it uses the order of elements to decide which half of the array to ignore.

If the target is smaller than the middle element, Binary Search continues on the left side. If the target is larger, it continues on the right side.

If the array is not sorted, this logic does not work, and Binary Search can give an incorrect result.

---

## Screenshots

Program output screenshots are stored in:

```text
docs/screenshots/
```

Example screenshot files:

```text
docs/screenshots/output-1.png
docs/screenshots/output-2.png
docs/screenshots/output-3.png
```

Screenshots should show:

- Program output
- Array sizes: 10, 100, and 1000
- Bubble Sort execution time
- Quick Sort execution time
- Binary Search execution time
- Comparison result

---

## Reflection

During this assignment, I learned that algorithm efficiency becomes more important when the input size increases. Bubble Sort is simple and easy to understand, but it becomes very slow on large random arrays. Quick Sort is more complex, but it performs much better for large datasets because it divides the problem into smaller parts.

I also learned that theoretical Big-O complexity is useful for predicting performance, but practical results can depend on the input type and implementation details. For example, Bubble Sort was faster on sorted arrays because it had an early stop optimization. The main challenge was organizing the program into separate classes and measuring execution time correctly using `System.nanoTime()`.

---

## GitHub Repository Structure

```text
assignment2-sorting-searching/
├── src/
│   ├── Sorter.java
│   ├── Searcher.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

---

## Commit Storyline

Example commits used for this project:

```text
init: project structure and base files
feat(sorter): implemented bubble sort
feat(sorter): implemented quick sort
feat(searcher): implemented binary search
feat(experiment): added performance measurement
docs(readme): added analysis and results
perf(cleanup): improved code readability
release: v1.0
```
