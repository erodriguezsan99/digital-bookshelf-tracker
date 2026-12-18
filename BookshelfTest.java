// Project: Digital Bookshelf & Reading Progress Tracker
// Author: Edgar Rodriguez
// Date: December 17, 2026
// Description: Runs simple checks on Book and Bookshelf and prints a pass or fail summary.

import java.util.ArrayList;

public class BookshelfTest {
    private static int passed = 0;
    private static int failed = 0;

    // Runs every test, prints the results, and exits with an error code if any test failed
    public static void main(String[] args) {
        testBook();
        testBookshelfBasics();
        testBookshelfSearchAndFilter();

        System.out.println();
        System.out.println("Passed: " + passed + "   Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // Records and prints the result of one check
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    // Builds a small shelf of four books used by the Bookshelf tests
    private static Bookshelf makeShelf() {
        Bookshelf shelf = new Bookshelf();
        shelf.addBook(new Book("With the Old Breed", "E. B. Sledge", "111", "Military History", 326, 326));
        shelf.addBook(new Book("The Phoenix Project", "Gene Kim", "222", "Technology", 345, 100));
        shelf.addBook(new Book("How Linux Works", "Brian Ward", "333", "technology", 392, 200));
        shelf.addBook(new Book("Automate the Boring Stuff with Python", "Al Sweigart", "444", "Programming", 592, 0));
        return shelf;
    }

    // Tests the Book class
    private static void testBook() {
        Book empty = new Book();
        check("Book: default constructor has zero pages", empty.getTotalPages() == 0 && empty.getPagesRead() == 0);
        check("Book: zero total pages gives 0 percent", empty.getProgressPercent() == 0);

        Book book = new Book("Automate the Boring Stuff with Python", "Al Sweigart", "444", "Programming", 592, 148);
        check("Book: full constructor stores title and author",
                book.getTitle().equals("Automate the Boring Stuff with Python") && book.getAuthor().equals("Al Sweigart"));
        check("Book: full constructor stores isbn and category",
                book.getIsbn().equals("444") && book.getCategory().equals("Programming"));
        check("Book: progress percent is 25", book.getProgressPercent() == 25.0);
        check("Book: status is Reading", book.getStatus().equals("Reading"));

        book.setPagesRead(592);
        check("Book: status is Finished when all pages read", book.isFinished() && book.getStatus().equals("Finished"));

        book.setPagesRead(0);
        check("Book: status is Not Started at zero pages", book.getStatus().equals("Not Started"));

        book.setPagesRead(999);
        check("Book: pages read cannot go above total", book.getPagesRead() == 592);

        book.setPagesRead(-5);
        check("Book: pages read cannot go below zero", book.getPagesRead() == 0);

        book.setPagesRead(300);
        book.setTotalPages(200);
        check("Book: lowering total pages trims pages read", book.getPagesRead() == 200);

        Book overread = new Book("Too Far", "Nobody", "555", "Test", 50, 80);
        check("Book: constructor keeps pages read within total", overread.getPagesRead() == 50);

        book.setTitle("New Title");
        book.setAuthor("New Author");
        book.setIsbn("999");
        book.setCategory("New Category");
        check("Book: setters change the text fields",
                book.getTitle().equals("New Title") && book.getAuthor().equals("New Author")
                        && book.getIsbn().equals("999") && book.getCategory().equals("New Category"));
        check("Book: toString shows title and author", book.toString().equals("New Title by New Author"));
    }

    // Tests the basic Bookshelf features: constructors, adding, removing, and getters
    private static void testBookshelfBasics() {
        Bookshelf shelf = new Bookshelf();
        check("Bookshelf: default name is set", shelf.getShelfName().equals("My Bookshelf"));
        check("Bookshelf: starts empty", shelf.getBooks().size() == 0);

        ArrayList<Book> list = new ArrayList<Book>();
        list.add(new Book("Don Quijote de la Mancha", "Miguel de Cervantes", "666", "Spanish Literature", 1000, 0));
        Bookshelf named = new Bookshelf("Spanish Reading", list);
        check("Bookshelf: full constructor stores name and books",
                named.getShelfName().equals("Spanish Reading") && named.getBooks().size() == 1);

        shelf.addBook(new Book("How Linux Works", "Brian Ward", "333", "Technology", 392, 200));
        check("Bookshelf: addBook adds a book", shelf.getBooks().size() == 1);

        check("Bookshelf: removeBook ignores upper and lower case", shelf.removeBook("HOW LINUX WORKS"));
        check("Bookshelf: shelf is empty after removing", shelf.getBooks().isEmpty());
        check("Bookshelf: removeBook returns false for a missing title", !shelf.removeBook("How Linux Works"));

        shelf.setShelfName("Renamed");
        check("Bookshelf: setShelfName works", shelf.getShelfName().equals("Renamed"));

        shelf.setBooks(list);
        check("Bookshelf: setBooks replaces the list", shelf.getBooks() == list);
    }

    // Tests searching by title and filtering by category
    private static void testBookshelfSearchAndFilter() {
        Bookshelf shelf = makeShelf();

        check("Search: finds a book by part of the title", shelf.searchByTitle("breed").size() == 1);
        check("Search: ignores upper and lower case", shelf.searchByTitle("PHOENIX").size() == 1);
        check("Search: finds a word in a long title", shelf.searchByTitle("python").size() == 1);
        check("Search: blank text returns every book", shelf.searchByTitle("").size() == 4);
        check("Search: no match returns an empty list", shelf.searchByTitle("zzz").isEmpty());

        check("Filter: category match ignores case", shelf.filterByCategory("TECHNOLOGY").size() == 2);
        check("Filter: single match", shelf.filterByCategory("Military History").size() == 1);
        check("Filter: unknown category returns an empty list", shelf.filterByCategory("Poetry").isEmpty());
    }
}
