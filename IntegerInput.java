import javax.swing.*;

public class IntegerInput {

    public static void main(String[] args) {
        
        String input = JOptionPane.showInputDialog(null, "Enter an Integer Number");

        if (input != null && input.matches("[1-9][0-9]{0,3}")) {
            
            int integer = Integer.parseInt(input);

           
            String[] words = {"one digit", "two digit", "three digit", "four digit"};
            int digitCount = String.valueOf(integer).length();
            String message = "          You entered a " + words[digitCount - 1] + " number";

            // Display result
            JOptionPane.showMessageDialog(null, 
                "A program to input an integer using JOptionPane method\n" +
                "          Entered Integer Number: " + integer + "\n" + message, 
                "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            
            JOptionPane.showMessageDialog(null, 
                "A program to input an integer using JOptionPane method\n" +
                "          You entered an invalid number" + "\n" + 
                "          The Number is " + input ,"result" , JOptionPane.INFORMATION_MESSAGE);
        }
    }
}