import java.util.Scanner;

public class DuplicateFinderTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size = 10;

        System.out.println("This program using One Dimensional Array finds duplicate values in an array" 
        + "\nof inputted integers and strings.\n");

        DuplicateFinderManager duplicateFinder = new DuplicateFinderManager(size);

        duplicateFinder.inputNumbers(input);
        duplicateFinder.findDuplicateNumbers();

        duplicateFinder.inputStrings(input);
        duplicateFinder.findDuplicateStrings();

        input.close(); 
    }
}