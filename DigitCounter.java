import javax.swing.JOptionPane;

public class DigitCounter {
    public static void main(String[] args) {
        int number = 0;
        String input;

        while (true) {
            input = JOptionPane.showInputDialog(null, "Enter an integer Number", "Input", JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                JOptionPane.showMessageDialog(null, "Operation Cancelled.");
                System.exit(0);
            }
            try {
                number = Integer.parseInt(input);
                if (number > 0 && number <= 9999) break;
                JOptionPane.showMessageDialog(null, 
                 "A program to input an integer using JOptionPane method\n" +
                 "          You entered an invalid number" + "\n" + 
                 "          The Number is "+ number ,"result" , JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid integer.");
            }
        }

        // Convert digit length to words
        String[] words = {"one digit", "two digit", "three digit", "four digit"};
        int digitCount = String.valueOf(number).length();
        String message = "          You entered a " + words[digitCount - 1] + " number";

        // Display result
        JOptionPane.showMessageDialog(null, 
            "A program to input an integer using JOptionPane method\n" +
            "          Entered Integer Number: " + number + "\n" + message, 
            "Result", JOptionPane.INFORMATION_MESSAGE);
    }
}