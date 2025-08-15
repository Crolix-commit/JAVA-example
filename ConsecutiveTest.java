import java.util.Scanner;

public class ConsecutiveTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsecutiveChecker checker = new ConsecutiveChecker();
        
        char continueChoice;
        boolean isFirstRun = true;
        System.out.println("This program will check the inputted 4 integers if consecutive or not.");
        
        do {
            int[] numbers = new int[4];
            System.out.print("\n      Input the first number  : ");
            numbers[0] = scanner.nextInt();
            System.out.print("      Input the second number : ");
            numbers[1] = scanner.nextInt();
            System.out.print("      Input the third number  : ");
            numbers[2] = scanner.nextInt();
            System.out.print("      Input the fourth number : ");
            numbers[3] = scanner.nextInt();
            boolean isConsecutive = checker.checkConsecutive(
                numbers[0], numbers[1], numbers[2], numbers[3]
            );
            if (isConsecutive) {
                System.out.println("\nThe 4 numbers are consecutive.");
            } else {
                System.out.println("\nThe 4 numbers are not consecutive.");
            }
            if (isFirstRun) {
                System.out.print("\nInput Number [Y/N]? ");
                isFirstRun = false;
            } else {
                System.out.print("\nInput another Number [Y/N]? ");
            }
            continueChoice = scanner.next().toUpperCase().charAt(0);  
        } while (continueChoice == 'Y');
        System.out.println("\nProgram terminated . . .");
        scanner.close();
    }
}