import javax.swing.SwingUtilities;

/*
 * Project: Digital Bookshelf & Reading Progress Tracker
 * Author: Leah Scaife
 * Date: 2026-12-17
 * Description: Entry point that launches the GUI.
 */

public class Main {

    // Entry point: creates the GUI window to start the digital bookshelf system.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BookshelfGUI gui = new BookshelfGUI();
            gui.setVisible(true);
        });
    }
}
