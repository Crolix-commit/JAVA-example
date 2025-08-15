import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        ConsolidatedProgram program = new ConsolidatedProgram();
        Scanner scanner = new Scanner(System.in);
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        boolean continueProgram = true;
        do {
            System.out.println("\t\tMain Menu Program");
            System.out.println("\t1. Basic Operators");
            System.out.println("\t2. Modulus Operators");
            System.out.println("\t3. Grades using Decision Control Structures");
            System.out.println("\t4. Using Decision and Repetitive Control Structures");
            System.out.println("\t5. Using One Dimensional Array");
            System.out.println("\t6. Bubble Sort using Arrays");
            System.out.println("\t7. Students Grade (2D Array)");
            System.out.println("\t8. Multiplication Table");
            System.out.println("\t9. Method to Check Inputs If Consecutive or Not");
            System.out.println("\t10. Count Number of Words in a sentence");
            System.out.println("\t11. Merge Two Arrays");
            System.out.print("\tEnter Number of Activity: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            try {
                switch (choice) {
                    case 1 -> program.basicOperators(reader);
                    case 2 -> program.modulusOperators(reader);
                    case 3 -> program.gradesEvaluation(scanner);
                    case 4 -> program.numberAnalysis(scanner);
                    case 5 -> program.duplicateCheck(scanner);
                    case 6 -> program.bubbleSort(scanner);
                    case 7 -> program.studentGrades(scanner);
                    case 8 -> program.multiplicationTable();
                    case 9 -> program.checkConsecutiveNumbers(scanner);
                    case 10 -> program.countWordsInSentence(scanner);
                    case 11 -> program.mergeArrays(scanner);
                    default -> System.out.println("Invalid choice!");
                }
            } catch (IOException e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
            System.out.print("Input another Method [Y/N]? ");
            String response = scanner.nextLine().trim().toUpperCase();
            continueProgram = response.equals("Y");
        } while (continueProgram);
        System.out.println("Program terminated . . .");
        scanner.close();
        try {
            reader.close();
        } catch (IOException e) {
            System.out.println("Error closing BufferedReader: " + e.getMessage());
        }
    }
}