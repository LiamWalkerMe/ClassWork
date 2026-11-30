
public class Main {

    // Part 1
    public static void main(String[] args) {
        System.out.println("Welcome to CS 112!");

        Main.printMyName();

        System.out.println("You are " + Main.footToInches(6) + " inches tall.");

        //Part 3 Utlizied
        Course course = new Course("Mark Aloka", "CS 112", 3, true);
        System.out.println("My favorite class is " + course);

    }

    // Part 2
    public static void printMyName() {
        System.out.println("Liam Walker:");
    }

    public static int footToInches(int feet) {
        return feet * 12;
    }

    

}
