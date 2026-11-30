// Driver.java
// Stub for interactive polynomial adder driver

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Polynomial poly1 = new Polynomial();
        Polynomial poly2 = new Polynomial();
        Polynomial result = null;
        boolean running = true;

        //Menu item to edit polynomials, add them together, display results or exit
        while (running) {
            System.out.println("\n--- Polynomial Adder Menu ---");
            System.out.println("1. Edit first polynomial");
            System.out.println("2. Edit second polynomial");
            System.out.println("3. Add polynomials");
            System.out.println("4. Display result");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    //Calls the edit polynomial class and provides scanner and the polynomial to edit
                    poly1 = editPolynomial(scanner, poly1);

                    break;
                case 2:
                    //Calls the edit polynomial class and provides scanner and the polynomial to edit
                    poly2 = editPolynomial(scanner, poly2);
                    break;
                case 3:
                    //Call the add polynomial class with the two polynomials to add
                    result = addPolynomials(poly1, poly2);
                    break;
                case 4:
                    //Displays results
                    System.out.println("Added polynomial: " + result);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }




    }
    public static Polynomial editPolynomial(Scanner scanner, Polynomial polynomial) {
        //Menu to add term, remove term, or clear the specified polynomial
        System.out.println("\n--- Polynomial Adder Menu ---");
        System.out.println("1. Add Term");
        System.out.println("2. Remove Term");
        System.out.println("3. Clear Polynomial");
        System.out.println("4. Main Menu");
        System.out.print("Choose an option (1-5): ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                //Grabs the term and makes a term variable, then adds it to the polynomial
                System.out.print("Enter Term: ");

                String term = scanner.nextLine();
                term = scanner.nextLine();


                Term newTerm = new Term(term);
                polynomial.addTerm(newTerm);

                System.out.println("Entered Term");


                break;
            case 2:
                //Uses the provided index to remove the term
                System.out.print("Enter Location of Term to remove: ");
                int index = scanner.nextInt();

                polynomial.remove(index);

                System.out.println("Term Removed");

                break;
            case 3:
                //Clears the polynomial
                polynomial.clear();
                System.out.println("Polynomial cleared");

                break;
            case 4:

                break;

            default:
                System.out.println("Invalid choice. Please select 1-4.");

        }
        System.out.println("Polynomial now reads: " + polynomial.toString());
        return polynomial;
    }



    // Uses the .add function to add twp polynomials, makes a copy of p1 to avoid changes
    public static Polynomial addPolynomials(Polynomial p1, Polynomial p2) {
        Polynomial p1copy = new Polynomial(p1);
        p1copy.add(p2);
        return p1copy;
    }
}
