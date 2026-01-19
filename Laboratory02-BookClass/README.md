# Laboratory 2 – Book Class Practice

## About This Lab

In this lab, we are creating a **Book class** and using it to make multiple book objects.  
We will practice making objects, changing their attributes, and displaying information.

---

## What I Learned

- How to make a **class** in Java
- How to create **objects** from a class
- How to use **constructors** (default and parameterized)
- How to write **methods** to display and update information
- How to put multiple objects in an **array** and loop through them

---

## How the Program Works

1. Make a `Book` class with these properties:
   - Title
   - Author
   - Year published
   - Current page
2. Make a method called `displayDetails()` to print the book information.
3. Make a method called `changePage()` to update the current page.
4. Create at least five books in the main program (`MyBookList.java`) including your favorite.
5. Change the current page for some books and display them again.
6. Change the author of a book and display it.
7. Store all books in an array and print the titles of books published after 2010.

---

## Files in the Project

Laboratory02-BookClass/
├── src/
│ ├── Book.java
│ └── MyBookList.java
└── README.md

---

- **Book.java** – Class definition with properties and methods
- **MyBookList.java** – Main program that creates and updates book objects

---

## How to Run

1. Open both `Book.java` and `MyBookList.java` in your Java IDE.
2. Run `MyBookList.java`.
3. Watch the program display book details, updated pages, and filtered titles.

---

## Notes

- Each book is independent; changing one does not affect the others
- The array makes it easier to manage multiple books
- The program shows how to use constructors, methods, and arrays together in OOP
