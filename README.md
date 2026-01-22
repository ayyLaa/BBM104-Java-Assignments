# BBM104: Java Programming Projects

A collection of Java applications developed for the **Introduction to Programming Laboratory II (BBM104)** course. These projects demonstrate advanced Object-Oriented Programming (OOP) principles including Encapsulation, Inheritance, Polymorphism, Abstraction, and Exception Handling.

## 🛠️ Tech Stack
* **Language:** Java 8 (Oracle JDK 1.8)
* **IDE:** IntelliJ IDEA
* **Key Concepts:** OOP Pillars, Collections Framework, File I/O, Custom Exceptions.

## 📂 Projects Overview

### 1. University Library Management System (Assignment 1)
A console-based simulation for tracking library assets and user transactions.
* **Features:**
    * **User Roles:** Manages permissions for Students (max 5 items), Academics (max 3 items), and Guests (max 1 item).
    * **Inventory:** Tracks Books, Magazines, and DVDs with unique attributes.
    * **Logic:** Handles borrowing limits, overdue date calculations, and penalty systems (users with >$6 debt cannot borrow).
* **Key Concepts:** Inheritance, Encapsulation.

### 2. Zoo Manager System (Assignment 2)
A simulation system for managing a zoo environment and its resources.
* **Features:**
    * **Animal Care:** Manages feeding and cleaning for Lions, Elephants, Penguins, and Chimpanzees using polymorphic behaviors.
    * **Dynamic Calculations:** Food requirements are calculated dynamically based on animal age (e.g., `5.0 + (age - 5) * 0.05` for Lions).
    * **Security:** Distinguishes between Personnel (can feed/clean) and Visitors (can only visit).
* **Key Concepts:** Abstraction, Polymorphism, Custom Exceptions (`UnauthorizedActionException`, `NotEnoughFoodException`).

### 3. Student Management System (Assignment 3)
A comprehensive academic database system for a university.
* **Features:**
    * **Data Parsing:** Reads and links data from 6 interrelated files (Persons, Departments, Programs, Courses, Assignments, Grades).
    * **Reporting:** Generates detailed text reports including GPA calculations, course grade distributions, and enrollment lists.
    * **Sorting:** Uses `TreeMap` to keep outputs sorted and organized.
* **Key Concepts:** Advanced File I/O, Collections Framework (`Map`, `List`), Data Integrity.

## 🚀 How to Run

> **Note:** This repository contains source code only. To run these applications, you must provide your own input text files (datasets) formatted according to the project specifications. Each project requires specific command-line arguments (file paths) to execute:

Library System Arguments:
`java Main <items> <users> <commands> <output>`

Zoo Manager Arguments:
`java Main <animals> <persons> <foods> <commands> <output>`

Student System Arguments:
`java Main <persons> <departments> <programs> <courses> <assignments> <grades> <output>`

