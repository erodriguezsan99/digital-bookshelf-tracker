// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgardo Garcia
// Date: December 4, 2026
// Description: Holds all the books in the shelf in an ArrayList. This is a stub for now.
// Adding, removing, searching, and filtering by category will be added later.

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
}
