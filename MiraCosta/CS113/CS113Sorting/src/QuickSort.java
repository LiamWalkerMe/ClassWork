public class QuickSort {

    // Main method for Quick Sort
    public static void quickSort(int[] array) {
        int low = 0;
        int high = array.length - 1;

        // Call the helper method to perform Quick Sort recursively
        quickSortHelper(array, low, high);
    }

    // Helper method for Quick Sort
    private static void quickSortHelper(int[] array, int low, int high) {
        if (low < high) {
            // Partition the array and get the pivot index
            int pivotIndex = partition(array, low, high);

            // Recursively sort the two partitions
            quickSortHelper(array, low, pivotIndex - 1);
            quickSortHelper(array, pivotIndex + 1, high);
        }
    }

    // Method to partition the array and return the pivot index
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high]; // Choose the pivot as the last element
        int i = low - 1;

        for (int j = low; j < high; j++) {
            // If current element is smaller than or equal to pivot
            if (array[j] <= pivot) {
                i++;

                // Swap array[i] and array[j]
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Swap array[i+1] and array[high] (or pivot)
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }
}
