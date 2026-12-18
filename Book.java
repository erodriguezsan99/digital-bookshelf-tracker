// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgar Rodriguez
// Date: December 17, 2026
// Description: Stores the details of one book and keeps track of how much of it has been read.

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

    // Creates a book with all of its details filled in (pages are kept in a valid range)
    public Book(String title, String author, String isbn, String category, int totalPages, int pagesRead) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.totalPages = Math.max(0, totalPages);
        this.pagesRead = Math.min(Math.max(0, pagesRead), this.totalPages);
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

    // Sets the total number of pages and trims pages read if it is now too high
    public void setTotalPages(int totalPages) {
        this.totalPages = Math.max(0, totalPages);
        if (pagesRead > this.totalPages) {
            pagesRead = this.totalPages;
        }
    }

    // Returns the number of pages read so far
    public int getPagesRead() {
        return pagesRead;
    }

    // Sets the pages read, keeping it between 0 and the total pages
    public void setPagesRead(int pagesRead) {
        this.pagesRead = Math.min(Math.max(0, pagesRead), totalPages);
    }

    // Returns reading progress as a percentage from 0 to 100
    public double getProgressPercent() {
        if (totalPages == 0) {
            return 0;
        }
        return 100.0 * pagesRead / totalPages;
    }

    // Returns true when every page has been read
    public boolean isFinished() {
        return totalPages > 0 && pagesRead >= totalPages;
    }

    // Returns "Finished", "Reading", or "Not Started" based on progress
    public String getStatus() {
        if (isFinished()) {
            return "Finished";
        }
        if (pagesRead > 0) {
            return "Reading";
        }
        return "Not Started";
    }

    // Returns the book as text in the form "Title by Author"
    @Override
    public String toString() {
        return title + " by " + author;
    }
}
