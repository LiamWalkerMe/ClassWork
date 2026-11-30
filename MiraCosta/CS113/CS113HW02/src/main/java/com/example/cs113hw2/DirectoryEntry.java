package com.example.cs113hw2;

public class DirectoryEntry {
    String name;
    String number;

    /**
     * Constructor, no error check
     * @param name
     * @param number
     */
    public DirectoryEntry(String name, String number) {
        this.name = name;
        this.number = number;
    }

    /**
     * Returns name of DirectoryEntry
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns number of DirectoryEntry
     * @return number
     */
    public String getNumber() {
        return number;
    }
}
