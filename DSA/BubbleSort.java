import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        // Step 2: Declare variables
        Scanner scanner = new Scanner(System.in);
        int n;

        // Step 4: Input array elements
        System.out.println("Enter the number of elements in the array:");
        n = scanner.nextInt();
        int[] array = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println("Original Array:");
        displayArray(array);

        // Step 5: Call the bubble sort method
        bubbleSort(array);

        // Step 6: Display the sorted array
        System.out.println("Sorted Array:");
        displayArray(array);

        scanner.close(); // Step 7: Close the class
    }

    // Step 5: Bubble sort method
    public static void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 1; j < n - i; j++) {
                if (array[j - 1] > array[j]) {
                    // Swap array[j-1] and array[j]
                    int temp = array[j - 1];
                    array[j - 1] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    // Utility method to display array
    public static void displayArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}