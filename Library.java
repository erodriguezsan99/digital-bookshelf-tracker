
/**
 * The Library class manages shelves and users as the top-level catalog.
 * @author Leah Scaife
 * @version 12/4/26
 */

import java.util.ArrayList;

import java.util.ArrayList;

/*
 * Project: Digital Bookshelf System
 * Author: Leah
 * Date: 2026-12-04
 * Description: Manages shelves and users as the top-level catalog.
 */

public class Library {
    private String name;
    private ArrayList<Bookshelf> shelves;
    private ArrayList<User> users;

    // Default constructor: creates an empty library with an empty name, no shelves, and no users.
    public Library() {
        this.name = "";
        this.shelves = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    // Constructor: creates a library with a name, and empty lists for shelves and users.
    public Library(String name) {
        this.name = name;
        this.shelves = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    // Returns the name of the library.
    public String getName() {
        return name;
    }

    // Sets the name of the library.
    public void setName(String name) {
        this.name = name;
    }

    // Returns the list of shelves in the library.
    public ArrayList<Bookshelf> getShelves() {
        return shelves;
    }

    // Sets the list of shelves in the library.
    public void setShelves(ArrayList<Bookshelf> shelves) {
        this.shelves = shelves;
    }

    // Returns the list of users in the library.
    public ArrayList<User> getUsers() {
        return users;
    }

    // Sets the list of users in the library.
    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    // Adds a shelf to the library.
    public void addShelf(Bookshelf shelf) {
        shelves.add(shelf);
    }

    // Adds a user to the library.
    public void addUser(User user) {
        users.add(user);
    }
}