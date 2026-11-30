import java.util.Scanner;

public class AssetQueueDriver {

    public static void main(String[] args) {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        AssetQueue assetQueue = new AssetQueue();


        while (running) {
            System.out.println("\n--- Asset Management Menu ---");
            System.out.println("1. Add an asset to the queue.");
            System.out.println("2. Remove an asset from the queue.");
            System.out.println("3. Retrieve the asset at the front of the queue.");
            System.out.println("4. Display queue size.");
            System.out.println("5. Display sorted assets.");
            System.out.println("6. Add a dependency between assets.");
            System.out.println("7. Check if an asset can be retrieved based on dependencies.");
            System.out.println("8. Exit the program.");
            System.out.print("Choose an option (1-8): ");


            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    //Add an asset to the queue.
                    System.out.print("Please enter the name of the Asset: ");

                    scanner.nextLine();
                    String name = scanner.nextLine();


                    System.out.print("Please enter the quantity of the Asset: ");
                    int quantity = scanner.nextInt();

                    Asset asset = new Asset(name, quantity);
                    assetQueue.addAsset(asset);

                    System.out.print("Asset Added!");

                    break;
                case 2:
                    // Remove an asset from the queue.
                    System.out.print("Please enter the name of the Asset you wish to remove: ");

                    scanner.nextLine();
                    String name2 = scanner.nextLine();

                    assetQueue.removeAsset(name2);
                    System.out.println("Removed object!");


                    break;
                case 3:
                    //Retrieve the asset at the front of the queue.
                    System.out.println("Retrieved asset: " + assetQueue.retrieveAsset());

                    break;
                case 4:
                    //Display queue size.
                    System.out.println("Queue size: " + assetQueue.getQueueSize());

                    break;
                case 5:
                    System.out.println("\nUnsorted Queue: ");
                    System.out.println(assetQueue);

                    //Display sorted assets.
                    System.out.println("\nSORTED ASSETS:");
                    System.out.println("Priority Queue (By Quantity): ");
                    System.out.println(assetQueue.getPriorityQueue());

                    System.out.println("Sorted List by name (By Name):");
                    System.out.println(assetQueue.getSortedAssets());

                    System.out.println("Sorted Tree (By Name):");
                    System.out.println(assetQueue.getAssetTree());


                    break;
                case 6:
                    //Add a dependency between assets.
                    System.out.print("Enter name of Asset that will be dependent: ");

                    scanner.nextLine();
                    String dependent = scanner.nextLine();

                    System.out.print("Enter name of Asset that will be the dependee: ");

                    String depenedee = scanner.nextLine();

                    assetQueue.addDependency(dependent, depenedee);

                    break;
                case 7:
                    //Check if an asset can be retrieved based on dependencies.
                    System.out.print("Enter name of Asset to check if it can be retrieved: ");
                    scanner.nextLine();
                    String dependencyCheck = scanner.nextLine();

                    if(assetQueue.canRetrieveAsset(dependencyCheck)) {
                        System.out.println("This Asset is not dependent, and can be retrieved!");
                    } else {
                        System.out.println("This Asset is dependent, and cannot be retrieved.");
                    }

                    break;
                case 8:
                    //Exit the program.
                    running = false;
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }


    }



}
