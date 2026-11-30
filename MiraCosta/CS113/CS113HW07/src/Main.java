import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\n--- Adjacency Matrix ---");
        System.out.print("Enter name of file (Don't forget the extension): ");

        String userInput = scanner.nextLine();

        AdjacencyMatrix adjacencyMatrix = new AdjacencyMatrix(userInput);
        adjacencyMatrix.constructMatrix();

        System.out.println("Adjacency Matrix: ");
        System.out.println(adjacencyMatrix);

        System.out.print("Would you like to check if two vertices are connected? (y/n): ");

        userInput = scanner.nextLine();

        if(Objects.equals(userInput, "y")) {
           System.out.print("Enter Vertex 1: ");
           String v1 = scanner.nextLine();

           System.out.print("\nEnter Vertex 2: ");
           String v2 = scanner.nextLine();


           if(adjacencyMatrix.checkConnectivity(v1, v2)) {
               System.out.println("These Vertices are connected!");
           } else {
               System.out.println("These Vertices are not connected.");
           }

        }
        System.out.println("Exiting Program");
        adjacencyMatrix.close();
        scanner.close();

    }
}
