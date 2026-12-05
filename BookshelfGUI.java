
/**
 * Swing window that shows the shelf, category filter, and the reading stats.
 * @author Leah Scaife
 * @version 12/4/2026
 */
public class BookshelfGUI {
    private Bookshelf bookshelf;
    private String windowTitle;

    // Default constructor: sets the title to a default name and leaves the bookshelf empty.
    public BookshelfGUI() {
        this.windowTitle = "Digital Bookshelf";
        this.bookshelf = new Bookshelf();
    }

    // Constructor: if a title and bookshelf are given, sets them.
    public BookshelfGUI(String windowTitle, Bookshelf bookshelf) {
        this.windowTitle = windowTitle;
        this.bookshelf = bookshelf;
    }

    // Returns the bookshelf used by the GUI.
    public Bookshelf getBookshelf() {
        return bookshelf;
    }

    // If the bookshelf is given, sets the bookshelf used by the GUI.
    public void setBookshelf(Bookshelf bookshelf) {
        this.bookshelf = bookshelf;
    }

    // Returns the title of the window.
    public String getWindowTitle() {
        return windowTitle;
    }

    // If the title is given, sets the window title.
    public void setWindowTitle(String windowTitle) {
        this.windowTitle = windowTitle;
    }
}