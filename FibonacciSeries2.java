import java.util.Scanner;

public class FibonacciSeries2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("This program display the sequence based on the number entered by user.");

        while (true) {
            System.out.print("\n         Input how may numbers you want in the sequence: ");
            if (scanner.hasNextInt()) {
                int num = scanner.nextInt();

                if (num > 0 && num <= 15) { 
                    System.out.print("         Fibonacci Series of " + num + " numbers: ");
                    printFibonacciWhileLoop(num); 
                    System.out.println();
                    System.out.println("\nProgram Terminated...");
                    break; 
                } else {
                    System.out.println("         INVALID! Input out of range. Please input again...");
                }
            } else {
                System.out.println("INVALID! Please enter a valid integer.");
                scanner.next(); // Consume the non-integer input
            }
        }

        scanner.close();
    }

    // Using a while loop to calculate Fibonacci series
    private static void printFibonacciWhileLoop(int num) {
        int firstTerm = 0;
        int secondTerm = 1;
        int count = 0;

        while (count < num) {
            System.out.print(firstTerm + " ");

            int nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
            count++;
        }
    }
}