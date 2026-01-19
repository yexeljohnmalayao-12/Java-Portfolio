# Laboratory 1 – Library Book Management System

## What This Lab Is About

In this lab, we are making a **small Java program** to manage books in a library.  
The program lets you add books, change their status between available and borrowed, see all books, and get a simple report about the books.

---

## What I Learned

- How to use **arrays** to store multiple objects
- How to write **methods** to do specific tasks (`addBook()`, `updateBookStatus()`, etc.)
- How to make a **menu** with `switch-case`
- How to handle **wrong input** without crashing the program

---

## How the Program Works

1. When you run the program, it shows a menu with options:
   - Add a book
   - Update book status
   - Show all books
   - Generate report
   - Exit
2. Adding a book asks for the book title. Status is automatically “Available”.
3. Updating a book status lets you mark it as “Borrowed” or “Available”.
4. Showing all books prints the title and current status.
5. The report shows total books, available books, and borrowed books.

---

## Files in the Project

Laboratory01-LibraryBookManagement/
├── src/
│ └── Main.java
└── README.md

---

- **Main.java** – Contains all the code: the menu, the book array, and all methods.

---

## How to Run It

1. Open `Main.java` in your Java IDE.
2. Run the program.
3. Follow the menu options to try adding books, changing their status, and generating reports.

---

## Notes

- Maximum books allowed is 5.
- The program shows messages when you enter wrong menu choices or book numbers.
- Each method has a clear purpose to keep the code simple and readable.
