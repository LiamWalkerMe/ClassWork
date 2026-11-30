package com.example.cs113hw2;

import java.util.ArrayList;

public class AddressBook {
    ArrayList<DirectoryEntry> theDirectory = new ArrayList<>();

    /**
     * Adds a DirectoryEntry to the end of the Array List
     * @param directoryEntry
     */
    public void add(DirectoryEntry directoryEntry) {
        theDirectory.add(directoryEntry);
    }

    /**
     *
     * @param name
     * @return int of index of specified stringd
     */
    public int findEntryIndex(String name) {
        for(DirectoryEntry directoryEntry : theDirectory) {
            if(directoryEntry.getName() == name) {
                return theDirectory.indexOf(directoryEntry);
            }

        }
        return -1;
    }
}
