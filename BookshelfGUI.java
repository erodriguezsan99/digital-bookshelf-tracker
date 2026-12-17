/*
 * Project: Digital Bookshelf & Reading Progress Tracker
 * Author: Leah Scaife
 * Date: 2026-12-04
 * Description: Swing window that shows the shelf, the category filter, and the reading stats.
 */

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BookshelfGUI extends JFrame {
    private Bookshelf bookshelf;
    private String windowTitle;

    private DefaultListModel<String> listModel;
    private JList<String> bookList;
    private JComboBox<String> categoryFilter;
    private JLabel statsLabel;

    // Default constructor: sets the window title to "Digital Bookshelf" and builds the window.
    public BookshelfGUI() {
        this("Digital Bookshelf", new Bookshelf());
    }

    // Constructor: sets the title and bookshelf, then builds the window.
    public BookshelfGUI(String windowTitle, Bookshelf bookshelf) {
        this.windowTitle = windowTitle;
        this.bookshelf = bookshelf;
        buildWindow();
    }

    // Builds all the Swing components and adds them to the window.
    private void buildWindow() {
        setTitle(windowTitle);
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel: category filter and stats
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Category:"));

        categoryFilter = new JComboBox<>();
        categoryFilter.addItem("All");
        categoryFilter.addActionListener(e -> refreshList());
        topPanel.add(categoryFilter);

        statsLabel = new JLabel("Books: 0 | Pages read: 0");
        topPanel.add(statsLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center: book list
        listModel = new DefaultListModel<>();
        bookList = new JList<>(listModel);
        add(new JScrollPane(bookList), BorderLayout.CENTER);

        // Bottom: buttons
        JPanel bottomPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Book");
        JButton removeButton = new JButton("Remove Book");
        JButton updateProgressButton = new JButton("Update Progress");

        addButton.addActionListener(e -> showAddBookDialog());
        removeButton.addActionListener(e -> removeSelectedBook());
        updateProgressButton.addActionListener(e -> showUpdateProgressDialog());

        bottomPanel.add(addButton);
        bottomPanel.add(removeButton);
        bottomPanel.add(updateProgressButton);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshList();
        setLocationRelativeTo(null);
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
        setTitle(windowTitle);
    }

    // Refreshes the book list, category dropdown, and stats label.
    private void refreshList() {
        listModel.clear();
        ArrayList<Book> books = bookshelf.getBooks();

        String selectedCategory = (String) categoryFilter.getSelectedItem();
        int totalPagesRead = 0;

        for (Book book : books) {
            totalPagesRead += book.getPagesRead();

            if (book.getCategory() != null && !book.getCategory().isEmpty()
                    && !categoryFilterContains(book.getCategory())) {
                categoryFilter.addItem(book.getCategory());
            }

            if (selectedCategory == null || selectedCategory.equals("All")
                    || book.getCategory().equalsIgnoreCase(selectedCategory)) {
                listModel.addElement(book.getTitle() + " - " + book.getAuthor()
                        + " (" + book.getPagesRead() + "/" + book.getTotalPages() + " pages)");
            }
        }

        statsLabel.setText("Books: " + books.size() + " | Pages read: " + totalPagesRead);
    }

    // Checks whether the category dropdown already contains a category.
    private boolean categoryFilterContains(String category) {
        for (int i = 0; i < categoryFilter.getItemCount(); i++) {
            if (categoryFilter.getItemAt(i).equalsIgnoreCase(category)) {
                return true;
            }
        }
        return false;
    }

    // Opens a dialog to add a new book.
    private void showAddBookDialog() {
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField isbnField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField pagesField = new JTextField();

        Object[] message = {
            "Title:", titleField,
            "Author:", authorField,
            "ISBN:", isbnField,
            "Category:", categoryField,
            "Total Pages:", pagesField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Book",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            int totalPages = 0;
            try {
                totalPages = Integer.parseInt(pagesField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Total pages must be a number.");
                return;
            }

            Book book = new Book(
                titleField.getText(),
                authorField.getText(),
                isbnField.getText(),
                categoryField.getText(),
                totalPages,
                0
            );
            bookshelf.getBooks().add(book);
            refreshList();
        }
    }

    // Removes the selected book from the shelf.
    private void removeSelectedBook() {
        int index = bookList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a book to remove.");
            return;
        }
        bookshelf.getBooks().remove(index);
        refreshList();
    }

    // Opens a dialog to update the pages read for the selected book.
    private void showUpdateProgressDialog() {
        int index = bookList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a book to update.");
            return;
        }

        Book selected = bookshelf.getBooks().get(index);
        String input = JOptionPane.showInputDialog(this,
                "Pages read (total " + selected.getTotalPages() + "):",
                selected.getPagesRead());

        if (input != null) {
            try {
                int pagesRead = Integer.parseInt(input);
                selected.setPagesRead(pagesRead);
                refreshList();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Pages read must be a number.");
            }
        }
    }

    // Entry point for testing the GUI by itself.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BookshelfGUI gui = new BookshelfGUI();
            gui.setVisible(true);
        });
    }
}
