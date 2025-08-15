import java.util.Scanner;

public class RomanNumeralsTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RomanNumeralsManager manager = new RomanNumeralsManager();
        char choice;

        System.out.println("This program using Repetition Control Structures displays how many digit/s inputted " +
                "\nby the user, the equivalent inputted number in words, and in Roman Numerals.");

        do {
            System.out.println();
            System.out.print("    Enter an Integer Number    : ");
            int num = scanner.nextInt();

            if (num < 1) {
                System.out.println("    You entered an INVALID INPUT.");
            } else {
                manager.setNumber(num);

                int digitCount = manager.countDigits();
                System.out.println();
                System.out.println("    You entered a " + digitCount + " digit number.");
                System.out.println("    The number is " + num);

                String words = manager.convertToWords();
                System.out.println("    The number in words        : " + words);

                String romanNumeral = manager.convertToRomanNumeral();
                System.out.println("    In Roman Numerals          : " + romanNumeral);
            }

            System.out.print("\nInput Another? [Y/N]: ");
            choice = scanner.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("Program Terminated...");
        scanner.close();
    }
}