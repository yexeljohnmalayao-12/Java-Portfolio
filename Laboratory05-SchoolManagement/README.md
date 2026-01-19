# Laboratory 5 – School Management System

## About This Lab

In this lab, we are creating a simple **School Management System** in Java.  
The program models people in a school, like students and teachers, and the courses they take or teach.  
It uses **inheritance** and **aggregation** to show how classes can relate to each other.

---

## What I Learned

- How to use **inheritance** (`Student` and `Teacher` extend `Person`)
- How to use **aggregation** (Teachers have Courses)
- How to use constructors and the `super` keyword
- How to design simple real-world systems using OOP
- How to display information for objects in a structured way

---

## How the Program Works

1. Create a `Person` class with name, age, gender, and a method to show basic info.
2. Create a `Student` class that extends `Person`, adds student ID, and shows student info.
3. Create a `Teacher` class that extends `Person`, adds department, and can have multiple `Course` objects.
4. Create a `Course` class with course code and course name, with a method to display course info.
5. In the main program (`TeacherStudentAssignment.java`), create at least one student, one teacher, and one course, then display all their information.

---

## Files in the Project

Laboratory05-SchoolManagement/
├── src/
│ └── TeacherStudentAssignment.java
└── README.md

---

- **TeacherStudentAssignment.java** – Contains all class definitions and the main method. Everything is in one file for simplicity.

---

## How to Run

1. Open `TeacherStudentAssignment.java` in your Java IDE.
2. Run the program.
3. Check the output to see student info, teacher info, and course info displayed.

---

## Notes

- Teachers can have multiple courses, showing **HAS-A relationship**
- Students and teachers share common attributes through **inheritance**
- The program is structured to make it easy to add more students, teachers, or courses
- The lab emphasizes understanding class relationships and object-oriented design
