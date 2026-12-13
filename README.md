# Student Record Management System

A **Java Console-Based Application** designed to manage student academic records using fundamental data structures and algorithms.

The system loads student information from a text file, allows users to input grades during runtime, calculates academic averages, generates rankings, and demonstrates various data structure operations.

## Features

- **Student Management** – Load and display student records from a text file.
- **Grade Management** – Input grades for five predefined subjects and automatically calculate student averages.
- **Student Ranking** – Ranking students according to their academic averages and display the Top N students.
- **Searching** – Search for students using their ID or name.
- **Undo System** – Revert the most recent grade input using a Stack.
- **Request Processing** – Process student grade-encoding requests in order using a Queue.

## Data Structures and Algorithms

This project demonstrates the practical application of fundamental data structures and algorithms.

| Data Structure / Algorithm | Application |
|---|---|
| Array | Stores student grades |
| Linked List | Dynamically stores student records |
| Stack (LIFO) | Handles undo operations |
| Queue (FIFO) | Processes grade-encoding requests |
| Sorting | Arranges students by average or name |
| Linear Search | Searches for students |
| Binary Search | Searches for students in sorted data |

## Subjects

Each student has five predefined subjects:

1. Mathematics
2. English
3. Science
4. Information Technology
5. History

The system automatically calculates the average based on the grades entered.

## Project Structure

```text
StudentRecordManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── model/
│   ├── management/
│   ├── structures/
│   ├── operations/
│   ├── services/
│   └── ui/
│
├── data/
│   └── students.txt
│
└── README.md
```

## Data Source

Student information is loaded from `students.txt`.

**File Format:**

```text
ID|Name|Age|Gender
```

**Example:**

```text
101|Juan Dela Cruz|18|M
102|Maria Santos|17|F
103|Pedro Reyes|18|M
```

Student information is read-only and cannot be modified through the application.

## System Workflow

1. Load student records from `students.txt`.
2. Store student information in a Linked List.
3. Select a student and input their grades.
4. Calculate the student's average.
5. Perform searching, sorting, and ranking operations.
6. Process grade-encoding requests through the Queue.
7. Undo the most recent grade input through the Stack.
8. Display the processed results.

## Important Notes

- Student records are loaded from an external text file.
- Student information is read-only.
- Grades are entered dynamically during runtime.
- Grades are not saved to the text file.
- The system focuses on data structures, algorithms, and academic record processing.

## Technologies Used

- **Programming Language:** Java
- **Application Type:** Console Application
- **Data Storage:** Text File (`.txt`)
- **Core Concepts:** Object-Oriented Programming, Data Structures, and Algorithms

---

*Developed as an academic project to demonstrate the implementation and practical application of fundamental data structures and algorithms in Java.*
