/**
 * Driver program that creates standard 52-card deck (as Card array)
 * and prints out each card in deck.
 *
 * @author ???
 * @version ???
 */

public class Main {

	/* ALGORITHM
	*
	1. Generate 52 card deck into Card array
	- ???
	
	
	2. Print deck (simple)
	- ???
	*
	*/
	

	
	public static void main(String[] args) {
		/*** RUNNING TESTER ***/
		//uncomment line below to run CardTester:
		CardTester.main(null);

		/*** DRIVER PROGRAM ***/
		char[] suits = {'♥', '♦', '♣', '♠'};
        Card[] deck = new Card[52]; // 52 cards 

        int index = 0;
        for (char suit : suits) {
            for (int value = 1; value <= 13; value++) {
                deck[index++] = new Card(value, suit);
            }
        }

		//2. Print deck
		System.out.println();
		System.out.println("==============================================");
		System.out.println("Full Deck sorted by value and suit: ");
		System.out.println();
		
		int count = 0;
		for (Card card : deck) {
			count++;
			System.out.print(card.toString() + " ");
			
			if (count == 13) {
				System.out.println();
				count = 0;
			}
        }
	}
}