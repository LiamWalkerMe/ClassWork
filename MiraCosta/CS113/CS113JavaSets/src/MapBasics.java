import java.util.HashMap;
import java.util.Map;

public class MapBasics {
    public static void main(String[] args) {
        // TASK 1 //
        System.out.println("\nTASK 1");

        //Create new hasMap that contains stock of fruit
        HashMap<String, Integer> fruitStock = new HashMap<>();
        fruitStock.put("Apple", 1);
        fruitStock.put("Orange", 2);
        fruitStock.put("Banana", 3);
        fruitStock.put("Grape", 4);

        System.out.println("Fruit Stock: " + fruitStock);

        // TASK 2 //
        System.out.println("\nTASK 2");

        //Exploring Map Functions
        System.out.println("Map Size: " + fruitStock.size());
        System.out.println("Is Map Empty: " + fruitStock. isEmpty());
        System.out.println("Does map contain key 'Apple': " + fruitStock.containsKey("Apple"));
        System.out.println("Does map contain value 2: " + fruitStock.containsValue(2));

        // TASK 3 //
        System.out.println("\nTASK 3");

        fruitStock.put("Banana", 5);
        fruitStock.put("Mango", 6);
        fruitStock.remove("Grape");

        System.out.println("Updated Map: " + fruitStock);
        System.out.println("Updated Map Size: " + fruitStock.size());

        // TASK 4 //
        System.out.println("\nTASK 4");

        System.out.println("Iteration using keySet:");

        for(String key : fruitStock.keySet()) {
            System.out.println(key + " = " + fruitStock.get(key));
        }

        System.out.println("\nInteration iusing entrySet:");
        for(Map.Entry<String, Integer> entry : fruitStock.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // TASK 5 //
        System.out.println("\nTASK 5");

        System.out.println("Values: " + fruitStock.values());
        System.out.println("Does the map contain value 3: " + fruitStock.containsValue(3));

    }
}
