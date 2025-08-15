import java.util.Scanner;
public class SummationExample {
    public static int Summation(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueInput = true;
        System.out.println("This program computes an array of five inputted numbers and returns"
        +"\nthe sum outside of the method.\n");
        while (continueInput) {
            int[] numbers = new int[5];
            for (int i = 0; i < 5; i++) {
                System.out.print("\tInput Number[" + i + "]   : ");
                while (true) {
                    if (scanner.hasNextInt()) {
                        numbers[i] = scanner.nextInt();
                        break; 
                    } else {
                        String input = scanner.next();
                        if (input.equalsIgnoreCase("exit")) {
                            continueInput = false;
                            break;
                        }
                        System.out.print("Invalid input. Please enter an integer: ");
                    }
                }
                if (!continueInput) break;
            }
            if (continueInput) {
                int sum = Summation(numbers);
                System.out.println("\nThe Sum of the numbers    : " + sum);
            }
            if (continueInput) {
                System.out.print("\nInput Another? [Y/N] : "); // Prompt for continuation
                String response = scanner.next();
                continueInput = response.equalsIgnoreCase("Y");
                if (continueInput) {
                    System.out.println(); // Add a new line for better formatting
                }
            }
        }
        System.out.println("\nProgram Terminated...");
        scanner.close();
    }
}