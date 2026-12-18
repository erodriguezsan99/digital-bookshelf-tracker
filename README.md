# Digital Bookshelf & Reading Progress Tracker

## Project Aim & Description
The Digital Bookshelf & Reading Progress Tracker is a desktop application written in Java. It helps users catalog their personal library, track reading progress, filter books by category, and see summary reading statistics in real time.

## Contributors
- Edgar Rodriguez
- Leah Scaife
- Edgardo Garcia

## Class Distribution
| Class | Description | Owner |
|---|---|---|
| `Book.java` | Holds the details of one book (title, author, category, total pages, pages read) and its progress | Edgar Rodriguez |
| `Bookshelf.java` | Holds all books in an ArrayList. Will handle adding, removing, searching, and filtering by category | Edgardo Garcia |
| `BookshelfGUI.java` | Swing window that shows the shelf, the category filter, and the reading stats | Leah Scaife |
| `Main.java` | Entry point that launches the GUI | Leah Scaife |
| `BookshelfTest.java` | Testing code for Book and Bookshelf | Edgar Rodriguez |

## Class Structure
- **Book**: attributes `title`, `author`, `isbn`, `category`, `totalPages`, `pagesRead`. Two constructors (default and full), plus getters and setters. Pages read is always kept between 0 and the total pages. It can also report progress as a percentage and a status (Not Started, Reading, or Finished).
- **Bookshelf**: attributes `shelfName`, `books` (ArrayList of Book). Two constructors, plus getters and setters.
- **BookshelfGUI**: attributes `bookshelf`, `windowTitle`. Two constructors, plus getters and setters.
- **Main**: opens the GUI window.
- **BookshelfTest**: runs checks on Book and Bookshelf and prints a pass or fail summary.

`BookshelfGUI` uses a `Bookshelf`, and a `Bookshelf` holds many `Book` objects.

## Interface Functionality
**Book list**: shows each book as "Title - Author (pages read/total pages)".
**Stats**: at the top of the window, the number of books and the total pages read update after every change.
**Category filter**: the drop-down at the top fills in automatically as books are added. Pick a category to show only those books, or pick All to see everything.
**Add Book**: opens a form for title, author, ISBN, category, and total pages. A new book starts with 0 pages read.
**Remove Book**: select a book in the list, then click Remove Book.
**Update Progress**: select a book, click Update Progress, and enter how many pages you have read. The number is kept between 0 and the book's total pages.
- If something is not valid (like letters where a number is needed, or no book selected), a message pops up.

## How to Run
You need a JDK (Java Development Kit), version 11 or newer. To check, open a terminal and type `javac -version`.

1. Download or unzip this folder.
2. Open a terminal in the folder (the one that has `Main.java` in it).
3. Compile everything:
   ```
   javac *.java
   ```
4. Start the app:
   ```
   java Main
   ```

To run the tests instead:
```
java BookshelfTest
```

## Screenshots
Screenshots of the running app will go in the `media` folder.

## Credits and Resources
**Textbook**: Eck, D. J. (2022, May). Introduction to Programming Using Java (Version 9.0, JavaFX Edition). Hobart and William Smith Colleges. https://math.hws.edu/javanotes/ (author: David J. Eck, https://math.hws.edu/eck/).
**Testing reference**: UMBC CMSC 202, "Testing Your Class". https://courses.cs.umbc.edu/undergraduate/202/fall09/Projects/UnitTest.shtml. Used it for the idea of testing a class with a main method that calls each method and checks the results, which is how BookshelfTest.java works.
