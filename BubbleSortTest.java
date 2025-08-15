import java.util.Scanner;

public class BubbleSortTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size = 10;
        char another;

        System.out.println("This is a Java program that implements the Bubble Sort to sort ten (10) inputted integers in descending order.");
        
        do {
            BubbleSortManager sortManager = new BubbleSortManager(size);
            
            sortManager.inputNumbers(input);
            sortManager.sortDescending();
            sortManager.printSortedNumbers();
            
            System.out.print("Input Another? [Y/N]: ");
            another = input.next().toUpperCase().charAt(0);
        } while (another == 'Y');

        System.out.println("Program Terminated.");
        input.close();
    }
}