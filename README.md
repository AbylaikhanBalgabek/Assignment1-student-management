# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a small Java program that stores information about students and a course they are enrolled in. The program can keep a student's data (name, ID, major, GPA, credits), update it with validation, and calculate simple statistics such as the average GPA of a course, the student with the most credits, the number of honors students, and the total credits of a group.

The project consists of three classes:

- **Student** – describes one student.
- **Course** – describes a course and holds an array of `Student` objects.
- **Main** – the driver program that creates objects, calls their methods and prints the results.

The project combines the topics learned in class:

- **Data types, variables, conditions and loops** – `if / else`, `for` loops, `&&` and `||` conditions.
- **Arrays of objects** – `Student[]` inside `Course` and a separate `Student[]` in `Main`.
- **Classes, objects, constructors and methods** – every class has its own constructor and methods.
- **Encapsulation and data hiding** – all fields are `private` and are accessed only through getters, setters and other methods.
- **Composition** – a `Course` "has" students (an array of `Student` objects).
- **Error handling** – invalid GPA, negative credits and wrong array indexes are checked and reported instead of crashing the program.

## B. Class Descriptions

### Student

**Private fields:**

| Field | Type | Description |
|---|---|---|
| `name` | `String` | full name |
| `id` | `int` | student ID |
| `major` | `String` | academic program |
| `gpa` | `double` | current GPA |
| `credits` | `int` | total earned credits |

**Constructor:** `Student(String name, int id, String major)` – sets the name, ID and major, and initializes `gpa = 0.0` and `credits = 0`.

**Methods:**

- Getters and setters for all fields. `setGpa` accepts only values from 0.0 to 4.0, and `setCredits` does not accept negative values; otherwise an error message is printed and the field is not changed.
- `addCredits(int c)` – adds `c` to the current credits (only if `c` is not negative).
- `updateGPA(double newGPA)` – sets a new GPA if it is between 0.0 and 4.0.
- `isHonors()` – returns `true` if the GPA is 3.5 or higher.
- `toString()` – returns a text with all the student's data, so `System.out.println(student)` prints readable information.

### Course

**Private fields:** `courseName` (`String`), `instructor` (`String`), `students` (`Student[]`).

**Constructor:** `Course(String courseName, String instructor, int arraySize)` – saves the name and the instructor and creates an empty array of the given size (all cells are `null` at the beginning).

**Methods:**

- `addStudent(Student s, int index)` – puts a student into the array cell with the given index. If the index is negative or not less than the array length, an error message is printed and the array is not changed.
- `courseAverageGPA()` – returns the average GPA of the students in the course. Empty cells (`null`) are skipped, and the method returns 0.0 if there are no students.
- `highestCreditStudent()` – returns the student with the maximum number of credits, skipping empty cells.
- `toString()` – returns a course summary: course name, instructor and the number of students that are actually added.

**Composition:** `Course` contains an array of `Student` objects. The course does not create the students itself; it stores references to the same `Student` objects that are created in `Main`. This is the "has-a" relationship between the two classes.

### Main

The driver program does the following:

1. Creates several `Student` objects and sets their GPAs and credits with `updateGPA` and `addCredits`.
2. Prints the students with `toString()`.
3. Creates a `Course`, adds students to it with `addStudent`, and prints the student with the highest credits, the course summary and the average GPA. It also checks that a wrong index is handled correctly.
4. Creates a separate array of five students and processes it with three static methods:
   - `Student getTopStudent(Student[] arr)` – the student with the highest GPA;
   - `int countHonors(Student[] arr)` – the number of honors students (GPA ≥ 3.5);
   - `int totalCredits(Student[] arr)` – the total credits of all students.

## C. Instructions to Compile and Run

Open a terminal in the project folder and run:

```
cd src
javac *.java
java Main
```

`javac *.java` compiles all three classes, and `java Main` starts the program. The project can also be run from IntelliJ IDEA with the green run button next to the `main` method.

## D. Screenshots

Program output in the terminal:

![Terminal output](docs/screenshots/terminal-output.png)

Program output in IntelliJ IDEA:

![IntelliJ output](docs/screenshots/intellij-output.png)

The output shows the student data printed with `toString()`, the course summary, the student with the highest credits (Thomas), the total credits (50), the number of honors students (2), the best student by GPA (Ivan) and the average GPA of the course (about 3.05).

## E. Reflection

While working on this project I learned how to describe real objects with classes and how to connect classes with each other. I understood the difference between a class and an object, how a constructor sets the initial values of the fields, and how arrays of objects work, including the fact that an array cell can be empty (`null`) and must be checked before calling its methods. I also learned that static methods belong to the class and are called without creating an object.

The biggest challenges were small mistakes that were hard to notice at first. For example, when I declared a variable with the same name as a field inside a method, the field was not changed, and when a getter called itself instead of returning the field, the program crashed with an endless recursion. I also had problems with misplaced closing brackets and a missing `return`, and with calculating the average GPA when some array cells were empty. Fixing these errors helped me understand how Java looks for variables, how `return` works and why checking `null` and array indexes is important.

Encapsulation turned out to be very useful. Because the fields are `private`, nobody can write an impossible GPA like 10 or a negative number of credits directly; all changes go through methods that validate the data. This makes the code safer, easier to test and easier to change later. Using OOP also made the program clear: each class has one responsibility, and `Main` only combines them.