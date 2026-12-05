// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgar Rodriguez
// Date: December 4, 2026
// Description: Stub for the Book class. Stores the details of one book and its reading progress.

package bookshelf;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private String category;
    private int totalPages;
    private int pagesRead;

    // Creates an empty book with default values
    public Book() {
        this("", "", "", "", 0, 0);
    }

    // Creates a book with all of its details filled in
    public Book(String title, String author, String isbn, String category, int totalPages, int pagesRead) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.totalPages = totalPages;
        this.pagesRead = pagesRead;
    }

    // Returns the book title
    public String getTitle() {
        return title;
    }

    // Sets the book title
    public void setTitle(String title) {
        this.title = title;
    }

    // Returns the book author
    public String getAuthor() {
        return author;
    }

    // Sets the book author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Returns the ISBN
    public String getIsbn() {
        return isbn;
    }

    // Sets the ISBN
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    // Returns the book category
    public String getCategory() {
        return category;
    }

    // Sets the book category
    public void setCategory(String category) {
        this.category = category;
    }

    // Returns the total number of pages
    public int getTotalPages() {
        return totalPages;
    }

    // Sets the total number of pages
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    // Returns the number of pages read so far
    public int getPagesRead() {
        return pagesRead;
    }

    // Sets the number of pages read so far
    public void setPagesRead(int pagesRead) {
        this.pagesRead = pagesRead;
    }
}
