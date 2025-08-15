import java.util.Scanner;

public class BubbleSortManager {
    private int[] numbers;
    private int size;

    public BubbleSortManager(int size) {
        this.size = size;
        this.numbers = new int[size];
    }

    public void inputNumbers(Scanner input) {
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
    }

    public void sortDescending() {
        int n = numbers.length;
        boolean swapped;
        do {
            swapped = false;
            for (int i = 0; i < n - 1; i++) {
                if (numbers[i] < numbers[i + 1]) { 
                    int temp = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                    swapped = true;
                }
            }
            n--; 
        } while (swapped);
    }

    public void printSortedNumbers() {
        System.out.println();
        System.out.println("Sorted integers in descending order:");
        for (int num : numbers) {
            System.out.println(num);
        }
        System.out.println();
    }
}