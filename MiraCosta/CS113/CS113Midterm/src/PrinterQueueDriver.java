import java.util.Queue;
import java.util.Scanner;

public class PrinterQueueDriver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        PrinterQueue printerQueue = new PrinterQueue();

        while (running) {
            System.out.println("\n--- Printer Queue Menu ---");
            System.out.println("1. Add Document.");
            System.out.println("2. Remove Document");
            System.out.println("3. Print Document");
            System.out.println("4. Display Queue Size");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");


            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    //Calls another menu to add Document

                    System.out.print("Enter name of document: ");

                    scanner.nextLine();
                    String documentName = scanner.nextLine();

                    System.out.print("Enter number of pages: ");
                    int documentPages = scanner.nextInt();

                    Document newDocument = new Document(documentName, documentPages);

                    printerQueue.addDocument(newDocument);

                    break;
                case 2:
                    //Displays current list and number to remove
                    System.out.print("Enter name of document to remove: ");

                    String removeDocumentName = scanner.nextLine();
                    scanner.nextLine();

                    System.out.print("Enter number of pages of document to remove: ");
                    int removeDocumentPages = scanner.nextInt();

                    Document removeDocument = new Document(removeDocumentName, removeDocumentPages);

                    printerQueue.removeDocument(removeDocument);

                    break;
                case 3:
                    //Print Docuemnt
                    System.out.println("Printing Document: ");
                    System.out.println(printerQueue.printDocument());
                    break;
                case 4:
                    //Displays queue size
                    System.out.println("Queue Size: " + printerQueue.getQueueSize());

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

}
