import javax.swing.JOptionPane;

public class LinearSearch {
    public static void main(String[] args) {
        // Step 4 & 5: Input for the number of elements 'n'
        String inputN = JOptionPane.showInputDialog(null, "Enter number of elements:");
        int n = Integer.parseInt(inputN);

        // Step 6: Creating array to store all the numbers
        int[] array = new int[n];

        // Step 7: Input each element of the array
        JOptionPane.showMessageDialog(null, "Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            String input = JOptionPane.showInputDialog(null, "Enter integer " + (i + 1) + ":");
            array[i] = Integer.parseInt(input);
        }

        // Step 8: Input the value to search for
        String inputSearch = JOptionPane.showInputDialog(null, "Enter value to find:");
        int search = Integer.parseInt(inputSearch);

        // Step 9: Perform Linear Search
        int position = -1; // Initialize position as -1 (not found)
        for (int c = 0; c < n; c++) {
            if (array[c] == search) {
                position = c + 1; // Position (1-based index)
                break; // Exit loop once found
            }
        }

        // Display the result
        if (position != -1) {
            JOptionPane.showMessageDialog(null, search + " is present at location " + position);
        } else {
            JOptionPane.showMessageDialog(null, search + " is not present in the array.");
        }

        // Step 10: Stop
        System.exit(0); // Terminate the program
    }
}