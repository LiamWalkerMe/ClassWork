import java.util.Arrays;

public class Main2 {

    public static void main(String[] args) {
        int[] array = {12, 11, 13, 5, 6, 7};

        //QuickSort
        // Print original array
        System.out.println("Original array:");
        printArray(array);

        // Sort array using Quick Sort
        QuickSort.quickSort(array);

        // Print sorted array
        System.out.println("Quick Sort array:");
        printArray(array);

        //HeapSort
        HeapSort.heapSort(array);

        System.out.println("Heap Sorted array:");
        printArray(array);
    }

    // Method to print array elements
    public static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
