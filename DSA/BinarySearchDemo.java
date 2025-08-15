import javax.swing.JOptionPane;
import java.util.Arrays;

public class BinarySearchDemo {

    public static void main(String[] args) {
        boolean tryAgain = true;

        while (tryAgain) {
            // Get the number of elements from the user
            String input = JOptionPane.showInputDialog(null, "Enter the number of integers:", "Binary Search", JOptionPane.QUESTION_MESSAGE);
            int num = Integer.parseInt(input);

            // Create an array to hold the integers
            int[] array = new int[num];

            // Get the integers from the user
            for (int i = 0; i < num; i++) {
                String numberInput = JOptionPane.showInputDialog(null, "Enter integer " + (i + 1) + ":", "Binary Search", JOptionPane.QUESTION_MESSAGE);
                array[i] = Integer.parseInt(numberInput);
            }

            // Sort the array
            Arrays.sort(array);

            // Display the sorted integers
            StringBuilder sortedNumbers = new StringBuilder("Sorted integers:\n");
            for (int number : array) {
                sortedNumbers.append(number).append("\n");
            }
            JOptionPane.showMessageDialog(null, sortedNumbers.toString(), "Binary Search", JOptionPane.INFORMATION_MESSAGE);

            // Get the target value to search for
            String targetInput = JOptionPane.showInputDialog(null, "Enter the integer to search for:", "Binary Search", JOptionPane.QUESTION_MESSAGE);
            int target = Integer.parseInt(targetInput);

            // Perform binary search
            int result = binarySearch(array, target);

            // Display the result
            if (result == -1) {
                JOptionPane.showMessageDialog(null, "Integer " + target + " not found in the array.", "Binary Search", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Integer " + target + " found at index " + result + ".", "Binary Search", JOptionPane.INFORMATION_MESSAGE);
            }

            // Ask if the user wants to try again
            int response = JOptionPane.showConfirmDialog(null, "Would you like to try again?", "Binary Search", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.NO_OPTION) {
                tryAgain = false; // Exit the loop if the user chooses 'No'
            }
        }
    }

    // Binary search method
    public static int binarySearch(int[] array, int target) {
        int first = 0;
        int last = array.length - 1;

        while (first <= last) {
            int mid = (first + last) / 2;

            if (array[mid] == target) {
                return mid; // Target found
            } else if (array[mid] < target) {
                first = mid + 1; // Search in the right half
            } else {
                last = mid - 1; // Search in the left half
            }
        }
        return -1; // Target not found
    }
}