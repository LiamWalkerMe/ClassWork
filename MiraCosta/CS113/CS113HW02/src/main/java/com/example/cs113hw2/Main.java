package com.example.cs113hw2;

public class Main {
    public static void main(String[] args) {

        //Create directory entries
        AddressBook addressBook = new AddressBook();
        addressBook.add(new DirectoryEntry("John John", "555-1212"));
        addressBook.add(new DirectoryEntry("Bob John", "555-1212"));
        addressBook.add(new DirectoryEntry("Liam Walker", "555-1212"));
        addressBook.add(new DirectoryEntry("John Smith", "555-1212"));
        
        //Search for array entries
        System.out.println("Searching for \"John Smith\" in array:");
        System.out.println(addressBook.findEntryIndex("John Smith"));
        System.out.println("Searching for \"Bobby Bliss\" in array (does not exists):");
        System.out.println(addressBook.findEntryIndex("Bobby Bliss"));
    }
}
