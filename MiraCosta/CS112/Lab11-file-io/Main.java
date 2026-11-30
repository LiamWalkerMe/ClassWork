import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		
		ArrayList<Plant> plantList = new ArrayList<Plant>();
		try (Scanner sc = new Scanner(new File("Forage.csv"))) {
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				Plant plant = new Plant(line);
				plantList.add(plant);
			}
			sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }

		for (int i = 0; i < plantList.size(); i++) {
			System.out.println();
			System.out.println(plantList.get(i));
			System.out.println();
		}

	}
}