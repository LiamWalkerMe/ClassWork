import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		CaffeinatedBeverage[] inventory = new CaffeinatedBeverage[10];
		Scanner keyboard = new Scanner(System.in);
		// Prompt user with options in a loop
		int choice, ounces, brewTemp, count = 0;
		String name;
		double price;

		do {
			System.out.println("1) Enter new Tea");
			System.out.println("2) Enter new Yerba Mate");
			System.out.println("3) Exit");
			System.out.print(">>");
			choice = keyboard.nextInt();
			keyboard.nextLine(); // Cleans buffer

			switch (choice) {
				case 1: // Tea
					System.out.print("Enter name      : ");
					name = keyboard.nextLine();
					System.out.print("Enter ounces    : ");
					ounces = keyboard.nextInt();
					System.out.print("Enter price     $ ");
					price = keyboard.nextDouble();
					System.out.print("Enter brew temperature (in Celsius): ");
					brewTemp = keyboard.nextInt();

					// Create a Tea, put into array
					inventory[count] = new Tea(name, ounces, price, brewTemp);

					System.out.println("Your tea order has been added: " + inventory[count]);
					count++;
					break;

				case 2: // YerbaMate
					System.out.print("Enter name      : ");
					name = keyboard.nextLine();
					System.out.print("Enter ounces    : ");
					ounces = keyboard.nextInt();
					System.out.print("Enter price     $ ");
					price = keyboard.nextDouble();
					System.out.print("Enter brew temperature (in Celsius): ");
					brewTemp = keyboard.nextInt();

					// Create a Tea, put into array
					inventory[count] = new YerbaMate(name, ounces, price, brewTemp, 0);

					System.out.println("Your Yerba Mate order has been added: " + inventory[count]);
					count++;
					break;

				case 3: // Closes
					System.out.println("Your orders: \n");
					for (int i = 0; i < count; i++) {
						System.out.println((i + 1) + ").");
						System.out.println(inventory[i].toString());
					}

					if (findAveragePrice(inventory, count) != 0) {
						System.out.println("Average price of drinks: " + findAveragePrice(inventory, count));
					} else {
						System.out.println("No Drinks in order");
					}

					if (findHighestPricedYerbaMate(inventory, count) != null) {
						System.out.println("Details of highest price of Yerba Mate: "
								+ findHighestPricedYerbaMate(inventory, count));
					} else {
						System.out.println("No Yerba Mates in order");
					}

					break;

			}

		} while (choice != 3);
		keyboard.close();

	}

	/**
	 * Finds the average price of all beverages in the provided array
	 * 
	 * @param inventory
	 * @param count
	 * @return double of average price
	 */
	public static double findAveragePrice(CaffeinatedBeverage[] inventory, int count) {
		double totalPrice = 0.00;
		for (int i = 0; i < count; i++) {
			totalPrice += inventory[i].getPrice();
		}

		return totalPrice / count;
	}

	/**
	 * Finds the highest priced YerbaMate and returns that Object
	 * 
	 * @param inventory
	 * @param count
	 * @return YerbaMate object with highest price
	 */
	public static YerbaMate findHighestPricedYerbaMate(CaffeinatedBeverage[] inventory, int count) {
		YerbaMate highestPricedYerba = new YerbaMate("", 0, 0, 0, 0);
		for (int i = 0; i < count; i++) {
			if (inventory[i].getClass() == YerbaMate.class) {
				if (inventory[i].getPrice() > highestPricedYerba.getPrice()) {
					highestPricedYerba = (YerbaMate) inventory[i];
				}
			}

		}

		return highestPricedYerba;
	}
}