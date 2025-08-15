import java.util.Scanner;

public class DuplicateFinderManager {
    private int[] numbers;
    private String[] letters;
    private int size;

    public DuplicateFinderManager(int size) {
        this.size = size;
        this.numbers = new int[size];
        this.letters = new String[size];
    }
    public void inputNumbers(Scanner input) {
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Number [" + i + "]: ");
            numbers[i] = input.nextInt();
        }
    }
    public void findDuplicateNumbers() {
        System.out.println(); 
        for (int i = 0; i < size; i++) {
            boolean isDuplicate = false;
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] == numbers[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate) {
                System.out.println("Duplicate Integer Element: " + numbers[i]);
                System.out.println();
            }
        }
    }
    public void inputStrings(Scanner input) {
        for (int i = 0; i < size; i++) {
            System.out.print("Enter 3-letter String [" + i + "]: ");
            letters[i] = input.next();
        }
    }
    public void findDuplicateStrings() {
        System.out.println();
        for (int i = 0; i < size; i++) {
            boolean isDuplicate = false;
            for (int j = i + 1; j < size; j++) {
                if (letters[i].equals(letters[j])) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate) {
                System.out.println("Duplicate String Element: " + letters[i]);
                System.out.println();
            }
        }
    }
}