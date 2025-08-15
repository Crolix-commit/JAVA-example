import javax.swing.JOptionPane;

public class PasswordTest {
    public static void main(String[] args) {
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;
        
        while (attempts < MAX_ATTEMPTS) {
            String password = JOptionPane.showInputDialog(
                null,
                "This Program Checks Whether an Input String is a Valid Password or Not\n\n"
                        + "*** PASSWORD RULES ***\n\n"
                        + "- A password must have at least eight characters.\n"
                        + "- A password consists of only letters and digits.\n"
                        + "- A password must contain at least two digits\n\n"
                        + "Enter Password:",
                "Password Validator",
                JOptionPane.QUESTION_MESSAGE
            );
            if (password == null) {
                JOptionPane.showMessageDialog(null, "No password entered. Exiting program...", "Exit", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
            if (PasswordValidator.isValidPassword(password)) {
                JOptionPane.showMessageDialog(null, "Valid Password... Please Proceed...", "Success", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            } else {
                attempts++;
                if (attempts == MAX_ATTEMPTS) {
                    JOptionPane.showMessageDialog(null, "Three Failed Inputs of Valid Password...\nYou are BLOCKED!", "Blocked", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Password... ACCESS DENIED! \nPlease Try Again...", "Error", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }
}