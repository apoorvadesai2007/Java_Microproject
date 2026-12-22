# Student Record Management System

**Course:** OOP with Java (1BCS302)  
**Assigned statement:** 20 — Student Record with Constructors  
**Difficulty:** Moderate

## Team details

| Roll No. | Team member name | USN | GitHub username |
|---|---|---|---|
| 22 | Apoorva R Desai | 2BL25CS022 | @apoorvadesai2007 |

## Problem statement

Develop a menu-driven Java application to maintain student academic records. The application allows a user to add a student, display all records, search using the USN, and update a student's CGPA. Each record stores USN, name, semester, and CGPA. The program validates input and prevents duplicate USNs.

## Objectives

- Represent each student using a Student object.
- Demonstrate constructor overloading and this() constructor chaining.
- Protect student data using encapsulation and validated setters.
- Perform record operations through a console menu.
- Handle invalid input and missing records safely.

## OOP concepts and where they appear

| Concept | File/class | Demonstration |
|---|---|---|
| Constructor overloading | src/Student.java — Student | Three constructors accept zero, two, or four arguments. |
| this() constructor chaining | src/Student.java — Student | Shorter constructors delegate to the four-argument constructor using this(...). |
| Encapsulation | src/Student.java — Student | Fields are private; public getters and validated setters control access. |

## Class design

- **Student:** Stores USN, name, semester, and CGPA. It validates data, exposes getters/setters, and displays one record.
- **Main:** Contains the menu, an ArrayList of Student objects, input helpers, and operations to add, view, search, and update records.

Main creates and manages Student objects. Each Student owns its data; Main accesses it through public methods.

## Compile and run

From the repository root, run:

    javac src/*.java
    java -cp src Main

The classpath is set to src because the compiled classes are generated in that directory.

## Sample input and expected output

    Enter your choice: 1
    Enter USN: 2BL25CS022
    Enter student name: Apoorva R Desai
    Enter semester (1-8): 3
    Enter CGPA (0.0-10.0): 8.7
    Student record added successfully.

    Enter your choice: 2
    USN             NAME                      SEMESTER   CGPA
    2BL25CS022      Apoorva R Desai           3          8.70

Error example: entering semester 9 displays: Semester must be between 1 and 8.

## Repository structure

    Java_Microproject/
    |-- README.md
    |-- src/
    |   |-- Main.java
    |   `-- Student.java
    |-- output/
    |   `-- sample-console-output.txt
    |-- report/
    |   `-- Student_Record_Project_Report.pdf
    `-- .gitignore

## Git workflow

Pull before beginning work, make a meaningful change, then stage, commit, and push. Each team member should commit from their own GitHub account so individual contribution is visible. Suggested messages include:

- Add Student class with overloaded constructors
- Add validated accessors for student data
- Implement menu-driven student record operations
- Add report and sample output

**Before submission:** If you are working in a team, add each teammate as a separate row in the team details table, include their USN and GitHub username, and invite them and the instructor as repository collaborators. Verify the program and report. The existing repository name is Java_Microproject; confirm with your instructor whether the required team-number naming format must also be followed.