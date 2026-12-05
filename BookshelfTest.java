// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgar Rodriguez
// Date: December 4, 2026
// Description: Stub for the testing code. Will check Book and Bookshelf behavior.

package bookshelf;

public class BookshelfTest {

    // Runs the tests and prints the results
    public static void main(String[] args) {
        Book book = new Book("Sample Title", "Sample Author", "000-0000000000", "Fiction", 300, 0);
        System.out.println("Created book: " + book.getTitle());
    }
}
