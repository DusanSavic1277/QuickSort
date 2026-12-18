QuickSort Algorithm in Java

A simple implementation of the QuickSort sorting algorithm in Java. This project demonstrates the fundamentals of sorting algorithms, recursion, array manipulation, and the divide and-conquer approach.

About the Project

This project implements QuickSort, an efficient comparison based sorting algorithm that uses a pivot element to divide an array into smaller partitions.
The program generates an array of 10 random integers, displays the original array, sorts it using QuickSort, and prints the sorted result.

How It Works

The algorithm follows these steps:

1. Generate an Array – Creates an array containing 10 random integers between 0 and 100.
2. Select a Pivot – Uses the last element of the current array section as the pivot.
3. Partition the Array – Rearranges elements so that smaller values are placed before the pivot and larger values after it.
4. Swap Elements – Moves elements into their correct positions.
5. Recursive Sorting – Applies the same process to the left and right partitions.
6. Complete Sorting – Continues until the entire array is sorted.

Technologies Used
- Java
- Java Standard Library
- java.util.Random

## 📂 Project Structure

```text
QuickSort/
└── src/
    └── quicksort/
        └── QuickSort.java
```

How to Run
Prerequisites:
- Java Development Kit (JDK) installed.
- An IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code, or a terminal.

Run from the terminal:
```bash
javac -d out src/quicksort/QuickSort.java
java -cp out quicksort.QuickSort
```

Example Output
```text
Before
45 12 89 3 67 21 100 8 54 32

After
3 8 12 21 32 45 54 67 89 100
```

Note: The output will vary because the array is generated randomly each time the program runs.

Time and Space Complexity:
| Case | Time Complexity |
|---|---|
| Best Case | O(n log n) |
| Average Case | O(n log n) |
| Worst Case | O(n²) |

Space Complexity: O(log n) on average due to recursive calls, with O(n) worst case recursion depth.

Learning Objectives:
This project was created to practice and demonstrate:

- Understanding of sorting algorithms.
- Recursive method implementation.
- Divide and conquer problem solving.
- Array manipulation and element swapping.
- Working with Java's Random class.
- Understanding algorithm time and space complexity.
