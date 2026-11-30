/**
 * Main.java - Driver class to demonstrate revised historical examples
 * 
 * @author ???
 * @version ???
 */

public class Main {
	public static void main(String[] args) {
		String columbusDescription = "Christopher Columbus was celebrated as a daring and visionary explorer who, against all odds, crossed the vast Atlantic Ocean and “discovered” a new world. His journey was portrayed as a heroic feat that opened the door to civilization, bringing European culture, technology, and prosperity to lands previously unknown to the Old World. This account emphasized Columbus's bravery and ingenuity, painting him as a pioneer whose actions led to the enlightenment and advancement of human society.";
		Date columbusDay = new Date(10, 12, 1492);
		HistoricalEvent columbusRiot = new HistoricalEvent(columbusDescription, columbusDay);

		System.out.println("====================================================");
		System.out.println("HISTORICAL EVENT EXAMPLE:");
		System.out.println("====================================================");
		System.out.println(columbusRiot);

		String columbusRevised = "The revised and more accurate version of Columbus's story highlights the complex and often tragic consequences of his voyages. In this retelling, Columbus is understood not as a hero who \"discovered\" the Americas, but rather as a catalyst for the beginning of European colonization. The lands Columbus encountered were already inhabited by indigenous peoples with rich cultures, histories, and economies. Columbus's arrival marked the start of centuries of exploitation, violence, and displacement for these native populations, including the enslavement and forced labor of many. Additionally, the contact introduced devastating diseases that decimated indigenous communities. Far from being a simple tale of progress, Columbus’s expeditions triggered profound demographic, cultural, and political changes that reshaped the Americas, often to the detriment of its original inhabitants. This revised narrative urges a deeper understanding of the long-term effects of colonization and the suffering it caused.",
				columbusCitation = "https://news.miami.edu/stories/2022/10/is-it-time-to-reimagine-and-rewrite-the-christopher-columbus-story.html";
		RevisedHistoricalEvent tulsaMassacre = new RevisedHistoricalEvent(columbusDescription, columbusDay,
				columbusRevised, columbusCitation);

		System.out.println("\n====================================================");
		System.out.println("REVISED HISTORICAL EVENT EXAMPLE:");
		tulsaMassacre.teach();
	}
}