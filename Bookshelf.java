// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgardo Garcia
// Date: December 17, 2026
// Description: Holds all the books in the shelf in an ArrayList. It can add a book,
// remove a book, search by title, and filter the books by category.

import java.util.ArrayList;

public class Bookshelf {

    private String shelfName;
    private ArrayList<Book> books;

    // Default constructor: makes an empty shelf with a default name
    public Bookshelf() {
        shelfName = "My Bookshelf";
        books = new ArrayList<Book>();
    }

    // Full constructor: makes a shelf with the given name and list of books
    public Bookshelf(String shelfName, ArrayList<Book> books) {
        this.shelfName = shelfName;
        this.books = books;
    }

    // Returns the name of the shelf
    public String getShelfName() {
        return shelfName;
    }

    // Changes the name of the shelf
    public void setShelfName(String shelfName) {
        this.shelfName = shelfName;
    }

    // Returns the list of books on the shelf
    public ArrayList<Book> getBooks() {
        return books;
    }

    // Replaces the list of books on the shelf
    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    // Adds a book to the end of the shelf
    // Parameter: book, the book to add
    public void addBook(Book book) {
        books.add(book);
    }

    // Removes the first book with the given title (ignores upper/lower case)
    // Parameter: title, the title of the book to remove
    // Returns true if a book was removed, false if no book had that title
    public boolean removeBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                books.remove(i);
                return true;
            }
        }
        return false;
    }

    // Searches the shelf for books whose title contains the given text
    // Parameter: text, the part of the title to look for (ignores upper/lower case)
    // Returns a list of the books that match (empty if none match)
    public ArrayList<Book> searchByTitle(String text) {
        ArrayList<Book> results = new ArrayList<Book>();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getTitle().toLowerCase().contains(text.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    // Gets all the books in one category
    // Parameter: category, the category to filter by (ignores upper/lower case)
    // Returns a list of the books in that category (empty if none match)
    public ArrayList<Book> filterByCategory(String category) {
        ArrayList<Book> results = new ArrayList<Book>();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getCategory().equalsIgnoreCase(category)) {
                results.add(book);
            }
        }
        return results;
    }
}
