# Explanation of the Student Grade Management System

This document explains the technical implementation, logic, and structure of the Student Grade Management System assignment.

## 1. Core Logic & Data Structures
*   **Parallel Arrays:** Since the program uses parallel arrays, index `i` in the `names`, `grade`, and `letterGrade` arrays all reference the same student’s data.
*   **2D Array (`grade[5][3]`):** This structure acts as the primary data storage. The first dimension (5) represents each individual student, while the second dimension (3) stores their scores for three distinct subjects.
*   **Input Validation:** A `while(flag)` loop combined with an `if` statement ensures that only grades between 0 and 100 are accepted. This prevents data errors by forcing the user to provide valid input before the program proceeds.

## 2. Methodology & Calculations
*   **Average Calculation (`avrg` method):** This method iterates through a student's 1D array of three grades, calculates the sum, and divides by the length of the array (3). Returning a `float` allows for precise decimal averages.
*   **Letter Grading (`letter` method):** This function uses a conditional `if-else if-else` ladder to evaluate the numeric average and return the corresponding character grade ('A', 'B', 'C', 'D', or 'F').
*   **Searching (`getStudentData` method):** This method performs a linear search through the `names` array using the `.equals()` method. If a match is found, the system accesses the parallel arrays to display the student's specific grades and letter grade.
*   **Highest Grade (`highest` method):** This function utilizes nested loops. The outer loop traverses each subject, while the inner loop identifies the maximum grade. A secondary loop then matches that maximum value back to the student's name, effectively handling potential ties.

## 3. Program Flow & User Interaction
*   **Main Menu Loop:** The program operates within a `while(flag)` loop that keeps the application active until the user chooses to exit.
*   **Buffer Management:** Because `scanner.nextByte()` leaves a newline character in the input buffer, `scanner.nextLine()` is explicitly used in `case 3`. This clears the buffer, ensuring subsequent string inputs (like student names) are read correctly.
*   **Termination:** Selecting `7` (the Exit option) sets `flag = false`, which terminates the loop and gracefully ends the program.

## 4. Design Philosophy
The program utilizes **modular programming**, which involves breaking down the functionality into distinct, reusable `static` methods. This approach offers several benefits:
*   **Maintainability:** Logic (such as the grading scale or average calculation) is isolated in specific methods, making it easy to update without disrupting the rest of the code.
*   **Readability:** The `main` method remains clean and concise, serving as a high-level controller for the application's flow.