import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class SetOpertations {
    public static void main(String[] args) {
        // TASK 1 //
        System.out.println("\nTASK 1");
        System.out.println();

        //Initialize hashSet
        HashSet<String> hashSet = new HashSet<String>(5);

        //Add elements, including one duplicate
        hashSet.add("Apple");
        hashSet.add("Orange");
        hashSet.add("Banana");
        hashSet.add("Grape");
        hashSet.add("Apple");

        //Print the set
        System.out.println("HashSet toString: " + hashSet);


        // TASK 2 //
        System.out.println("\nTASK 2");
        System.out.println();


        //Print hashSet size
        System.out.println("HashSet size: " + hashSet.size());

        //Test if hashSet has "Apple"
        System.out.println("Does HashSet contains \"Apple\" : " + hashSet.contains("Apple"));

        //Test if hashSet has "Watermelon"
        System.out.println("Does HashSet contains \"Watermelon\" : " + hashSet.contains("Apple"));

        //Check if hashSet is empty
        System.out.println("HashSet isEmpty: " + hashSet.isEmpty());


        // TASK 3 //
        System.out.println("\nTASK 3");

        //Add Mango
        hashSet.add("Mango");

        //Remove Grape
        hashSet.remove("Grape");

        // Output updated set
        System.out.println(hashSet);


        // TASK 4 //
        System.out.println("\nTASK 4");

        //Iterate over the set using for each loop to print out each element
        for (String element : hashSet) {
            System.out.println(element);
        }

        System.out.println();

        //Iterate using an Iterator to print each element
        Iterator<String> iterator = hashSet.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        //From observations both methods of printing out the list do the same thing.

        // TASK 5 //
        System.out.println("\nTASK 5");

        //Create new hashSet
        HashSet<String> hashSet2 = new HashSet<String>();

        //Add new values
        hashSet2.add("Apple");
        hashSet2.add("Banana");
        hashSet2.add("Cherry");
        hashSet2.add("Date");

        //Print out common elements
        for (String element : hashSet) {
            if(hashSet2.contains(element)) {
                System.out.print(element + " ");

            }

        }

        System.out.println();

        //Prints out unique elements
        for (String element : hashSet) {
            if(!hashSet2.contains(element)) {
                System.out.print(element + " ");

            }

        }

        for (String element : hashSet2) {
            if(!hashSet.contains(element)) {
                System.out.print(element + " ");

            }

        }

        System.out.println();

    }

}
