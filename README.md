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
- **Book**: attributes `title`, `author`, `category`, `totalPages`, `pagesRead`. Two constructors (default and full), plus getters and setters.
- **Bookshelf**: attributes `shelfName`, `books` (ArrayList of Book). Two constructors, plus getters and setters.
- **BookshelfGUI**: attributes `bookshelf`, `windowTitle`. Two constructors, plus getters and setters.
- **Main** and **BookshelfTest**: no attributes, just a `main` method each.

`BookshelfGUI` uses a `Bookshelf`, and a `Bookshelf` holds many `Book` objects.

## Status
Stubs only for now. Each member uploads their own class to the repository.

## How to Run
To be added once the application is built.

## Screenshots
Screenshots of the running app will go in the `media` folder.

## Credits and Resources
To be added (tutorials, graphics, and any other sources used).
