import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Activities activities = new Activities();
        boolean continueProgram = true;

        while (continueProgram) {
            System.out.println("Main Menu Program");
            System.out.println("1. Basic Operators");
            System.out.println("2. Modulus Operators");
            System.out.println("3. Grades using Decision Control Structures");
            System.out.println("4. Using One Dimensional Array");
            System.out.println("5. Bubble Sort using Arrays");
            System.out.println("6. Students Grade Array");
            System.out.println("7. Multiplication Table");
            System.out.println("8. Check Inputs if Consecutive or Not");
            System.out.println("9. Merge Two Arrays");
            System.out.println("10. Exit");
            System.out.print("Choose an option: ");
            
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    activities.basicOperators();
                    break;
                case "2":
                    activities.modulusOperators();
                    break;
                case "3":
                    activities.gradesDecisionControl();
                    break;
                case "4":
                    activities.oneDimensionalArray();
                    break;
                case "5":
                    activities.bubbleSort();
                    break;
                case "6":
                    activities.studentGrades();
                    break;
                case "7":
                    activities.multiplicationTable();
                    break;
                case "8":
                    activities.checkConsecutive();
                    break;
                case "9":
                    activities.mergeTwoArrays();
                    break;
                case "10":
                    continueProgram = false;
                    break;
                default:
                    System.out.println("Invalid input. Please try again.");
            }
            
            if (continueProgram) {
                System.out.print("Do you want to continue? (Y/N): ");
                String continueChoice = scanner.nextLine();
                if (!continueChoice.toUpperCase().equals("Y")) {
                    continueProgram = false;
                }
            }
        }
        
        System.out.println("Program terminated.");
        scanner.close();
    }
}