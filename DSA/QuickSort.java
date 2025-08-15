// Step 2: Declare a class with class name as QuickSort
public class QuickSort {

    // Step 5: Declare a method with the name quick_srt
    public static void quick_srt(int[] array, int lo, int hi) {
        if (lo >= hi) { // Step 4: Proceed if lo <= hi; otherwise return
            return;
        }

        // Step 5: Calculate middle value as pivot
        int mid = array[lo + (hi - lo) / 2];
        int low = lo, high = hi;

        // Partitioning the array
        while (low <= high) {
            while (array[low] < mid) { // Step 6: Increment lo if array[low] < mid
                low++;
            }
            while (array[high] > mid) { // Step 7: Decrement hi if array[high] > mid
                high--;
            }
            if (low <= high) {
                // Swap elements
                int temp = array[low];
                array[low] = array[high];
                array[high] = temp;
                low++;
                high--;
            }
        }

        // Recursive calls to quick_srt
        quick_srt(array, lo, high);
        quick_srt(array, low, hi);
    }

    public static void main(String[] args) {
        // Step 3 & Step 4: Read variables and input array elements
        int[] array = {12, 9, 4, 99, 120, 1, 3, 10, 13};

        System.out.println("Quick sort technique");
        System.out.print("The elements before sorting are: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Step 5: Call quick_srt method
        quick_srt(array, 0, array.length - 1);

        // Step 6: Display the sorted elements
        System.out.print("The elements after sorting are: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}