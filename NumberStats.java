import java.util.Scanner;

public class NumberStats {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean repeat = true;
            boolean firstRun = true;

            while (repeat) {
                if (firstRun) {
                    System.out.println("This program stores an array of fifteen inputted numbers and display" +
                            " \nOn the screen the number of Even and Odd numbers, their respective " +
                            "\nSum and Average, Second Largest number, and Second Smallest value.");
                    System.out.println();
                    firstRun = false;
                }

                int[] numbers = new int[15];

                // Input 15 numbers
                for (int i = 0; i < 15; i++) {
                    System.out.print("       Input Number[" + i + "]: ");
                    numbers[i] = scanner.nextInt();
                }

                // Calculate even and odd stats
                int evenCount = 0;
                int oddCount = 0;
                int evenSum = 0;
                int oddSum = 0;

                for (int number : numbers) {
                    if (number % 2 == 0) {
                        evenCount++;
                        evenSum += number;
                    } else {
                        oddCount++;
                        oddSum += number;
                    }
                }

                double evenAverage = (evenCount > 0) ? (double) evenSum / evenCount : 0;
                double oddAverage = (oddCount > 0) ? (double) oddSum / oddCount : 0;

                // Find second largest and second smallest
                int secondLargest = findSecondLargest(numbers);
                int secondSmallest = findSecondSmallest(numbers);

                // Display results
                System.out.println("\nTotal Number of Even Numbers : " + evenCount);
                System.out.println("The Sum of Even numbers      : " + evenSum);
                System.out.printf("The Average of Even numbers  : %.2f\n", evenAverage);

                System.out.println("\nTotal Number of Odd Numbers  : " + oddCount);
                System.out.println("The Sum of Odd Numbers       : " + oddSum);
                System.out.printf("The Average of Odd Numbers   : %.2f\n", oddAverage);

                System.out.println("\nSecond Largest Number        : " + secondLargest);
                System.out.println("Second Smallest Number       : " + secondSmallest);
                System.out.println();
                System.out.print("Input Another? [Y/N] : ");
                String response = scanner.next();

                if (response.equalsIgnoreCase("N")) {
                    System.out.println("\nProgram Terminated...");
                    repeat = false;
                } else {
                    System.out.println(); // Add a newline after Y
                    repeat = true;
                }
            }
        }
    }

    // Find the second largest number in an array
    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        return secondMax;
    }

    // Find the second smallest number in an array
    public static int findSecondSmallest(int[] arr) {
        if (arr.length < 2) {
            return Integer.MAX_VALUE;
        }

        int min = arr[0];
        int secondMin = Integer.MAX_VALUE;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } else if (arr[i] < secondMin && arr[i] != min) {
                secondMin = arr[i];
            }
        }

        return secondMin;
    }
}