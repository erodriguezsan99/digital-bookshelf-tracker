
/**
 * Main class for digital bookshelf system
 * @author Leah Scaife
 * @version 12/4/2026
 */
public class Main {
    private Library library;

    // Default constructor: creates an empty driver with no library.
    public Main() {
        this.library = null;
    }

    // Constructor: creates a driver that uses the given library.
    public Main(Library library) {
        this.library = library;
    }

    // Returns the library used by the driver.
    public Library getLibrary() {
        return library;
    }

    // Sets the library used by the driver.
    public void setLibrary(Library library) {
        this.library = library;
    }

    // Entry point: starts the digital bookshelf system.
    public static void main(String[] args) {
        System.out.println("Digital Bookshelf System");
    }
}