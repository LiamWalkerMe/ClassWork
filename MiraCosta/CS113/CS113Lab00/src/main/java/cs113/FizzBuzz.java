package main.java.cs113;


public class FizzBuzz {
    public static void main(String[] args) {
        //loops from 1 to 100 inclusive
        for(int i = 1; i <= 100; i++) {

            //checks if number is multipliable by 3, 5, both, or neither.
            if(i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }

        }

    }
}
