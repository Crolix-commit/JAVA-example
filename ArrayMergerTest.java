import java.util.Scanner;
public class ArrayMergerTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Arraymerger arrayMerger = new Arraymerger();  
        String continueInput;

        System.out.println("This program takes two arrays as input and merges them into a third array.");

        do {
            System.out.print("\n      Enter the First Array Limit: ");
            int n = scanner.nextInt();
            System.out.println();
            int[] firstArray = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("              Enter FirstArrayElement[" + i + "] : ");
                firstArray[i] = scanner.nextInt();
            }

            System.out.print("\n      Enter the Second Array Limit: ");
            int m = scanner.nextInt();
            System.out.println();
            int[] secondArray = new int[m];
            for (int i = 0; i < m; i++) {
                System.out.print("              Enter SecondArrayElement[" + i + "] : ");
                secondArray[i] = scanner.nextInt();
            }

            System.out.println("\n      Merging Arrays . . .");
            arrayMerger.ArrayMerge(firstArray, secondArray);

            System.out.print("\n      Input Another? [Y/N]: ");
            continueInput = scanner.next();

        } while (continueInput.equalsIgnoreCase("Y"));
        System.out.println("\n      Program Terminated...");
        scanner.close();
    }
}
