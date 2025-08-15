import java.util.Scanner;

public class MainMenuProgram {
    private static Scanner scanner = new Scanner(System.in);

    // Utility method for consistent input
    private static int getValidChoice(int min, int max) {
        while (true) {
            try {
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Invalid choice. Please try again.");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear buffer
            }
        }
    }

    // 1. Basic Operators Program
    private static void basicOperatorsProgram() {
        System.out.println("\n--- Basic Operators Program ---");
        Calculator calculator = new Calculator();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        calculator.setNumbers(num1, num2);

        System.out.println("\nCalculation Results:");
        System.out.printf("Addition       : %.2f\n", calculator.add());
        System.out.printf("Subtraction    : %.2f\n", calculator.subtract());
        System.out.printf("Multiplication : %.2f\n", calculator.multiply());
        System.out.printf("Division       : %.2f\n", calculator.divide());
    }

    // 2. Modulus Operators Program
    private static void modulusOperatorsProgram() {
        System.out.println("\n--- Modulus Operators Program ---");
        ModulusCalculator calculator = new ModulusCalculator();

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        calculator.setNumbers(num1, num2);

        System.out.println("\nModulus Calculation Results:");
        System.out.printf("Modulus Result : %d\n", calculator.calculateModulus());
        System.out.printf("Remainder      : %d\n", calculator.calculateRemainder());
    }

    // 3. Grades Program
    private static void gradesProgram() {
        System.out.println("\n--- Grades Program ---");
        GradeConverterManager gradeConverter = new GradeConverterManager();

        System.out.print("Enter student's numerical grade: ");
        double grade = scanner.nextDouble();

        gradeConverter.setGrade(grade);

        System.out.println("\nGrade Details:");
        System.out.println("Numerical Grade: " + grade);
        System.out.println("Letter Grade   : " + gradeConverter.getLetterGrade());
        System.out.println("Remarks        : " + gradeConverter.getRemarks());
    }

    // 4. Decision and Repetitive Structures Program
    private static void decisionRepetitiveProgram() {
        System.out.println("\n--- Decision and Repetitive Structures Program ---");
        AgeEligibilityChecker checker = new AgeEligibilityChecker();

        System.out.print("Enter number of people to check: ");
        int count = scanner.nextInt();

        for (int i = 1; i <= count; i++) {
            System.out.printf("\nPerson %d:\n", i);
            System.out.print("Enter age: ");
            int age = scanner.nextInt();

            checker.checkEligibility(age);
        }
    }

    // 5. One Dimensional Array Program
    private static void oneDimensionalArrayProgram() {
        System.out.println("\n--- One Dimensional Array Program ---");
        ArrayManager arrayManager = new ArrayManager(5);

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.printf("Number %d: ", i + 1);
            arrayManager.addElement(scanner.nextInt());
        }

        System.out.println("\nArray Details:");
        System.out.println("Original Array: " + arrayManager.getArrayAsString());
        System.out.println("Sum of Elements: " + arrayManager.calculateSum());
        System.out.println("Average: " + arrayManager.calculateAverage());
    }

    // 6. Bubble Sort Program
    private static void bubbleSortProgram() {
        System.out.println("\n--- Bubble Sort Program ---");
        BubbleSorter sorter = new BubbleSorter();

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        sorter.bubbleSort(arr);

        System.out.println("\nSorted Array: " + sorter.getArrayAsString());
    }

    // 7. Students Grade 2D Array Program
    private static void studentsGradeProgram() {
        System.out.println("\n--- Students Grade 2D Array Program ---");
        StudentGradeManager gradeManager = new StudentGradeManager(3, 3);

        gradeManager.inputGrades(scanner);
        gradeManager.displayResults();
    }

    // 8. Multiplication Table Program
    private static void multiplicationTableProgram() {
        System.out.println("\n--- Multiplication Table Program ---");
        MultiplicationTableGenerator generator = new MultiplicationTableGenerator();

        System.out.print("Enter number for multiplication table: ");
        int number = scanner.nextInt();

        generator.generateTable(number);
    }

    // 9. Consecutive Numbers Check Program
    private static void consecutiveNumbersProgram() {
        System.out.println("\n--- Consecutive Numbers Check Program ---");
        ConsecutiveNumberChecker checker = new ConsecutiveNumberChecker();

        System.out.print("Enter three numbers (space-separated): ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        boolean result = checker.areConsecutive(a, b, c);
        System.out.println("Are numbers consecutive? " + result);
    }

    // 10. Word Count Program
    private static void wordCountProgram() {
        System.out.println("\n--- Word Count Program ---");
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        WordCounter counter = new WordCounter();
        int wordCount = counter.countWords(sentence);

        System.out.println("Number of words: " + wordCount);
    }

    // 11. Merge Arrays Program
    private static void mergeArraysProgram() {
        System.out.println("\n--- Merge Arrays Program ---");
        ArrayMerger merger = new ArrayMerger();

        System.out.print("Enter size of first array: ");
        int size1 = scanner.nextInt();
        int[] arr1 = new int[size1];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < size1; i++) {
            arr1[i] = scanner.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int size2 = scanner.nextInt();
        int[] arr2 = new int[size2];

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < size2; i++) {
            arr2[i] = scanner.nextInt();
        }

        int[] mergedArray = merger.mergeArrays(arr1, arr2);
        System.out.print("Merged Array: ");
        for (int num : mergedArray) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Main Menu Method
    public static void display ```java
MainMenu() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Basic Operators");
            System.out.println("2. Modulus Operators");
            System.out.println("3. Grades using Decision Control Structures");
            System.out.println("4. Using Decision and Repetitive Control Structures");
            System.out.println("5. Using One Dimensional Array");
            System.out.println("6. Bubble Sort using Arrays");
            System.out.println("7. Students Grade (2D Array)");
            System.out.println("8. Multiplication Table");
            System.out.println("9. Method to Check Inputs If Consecutive or Not");
            System.out.println("10. Count Number of Words in a sentence");
            System.out.println("11. Merge Two Arrays");
            System.out.println("Enter Number of Activity: ");

            int choice = getValidChoice(1, 11);
            switch (choice) {
                case 1:
                    basicOperatorsProgram();
                    break;
                case 2:
                    modulusOperatorsProgram();
                    break;
                case 3:
                    gradesProgram();
                    break;
                case 4:
                    decisionRepetitiveProgram();
                    break;
                case 5:
                    oneDimensionalArrayProgram();
                    break;
                case 6:
                    bubbleSortProgram();
                    break;
                case 7:
                    studentsGradeProgram();
                    break;
                case 8:
                    multiplicationTableProgram();
                    break;
                case 9:
                    consecutiveNumbersProgram();
                    break;
                case 10:
                    wordCountProgram();
                    break;
                case 11:
                    mergeArraysProgram();
                    break;
            }

            System.out.print("Input another Method [Y/N]? ");
            char anotherMethod = scanner.next().charAt(0);
            if (Character.toUpperCase(anotherMethod) != 'Y') {
                System.out.println("Program terminated . . .");
                break;
            }
        }
    }

    public static void main(String[] args) {
        displayMainMenu();
    }
}
``` ```java
// Additional classes used in the Main Menu Program

class Calculator {
    private double num1;
    private double num2;

    public void setNumbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }

    public double multiply() {
        return num1 * num2;
    }

    public double divide() {
        if (num2 != 0) {
            return num1 / num2;
        } else {
            throw new ArithmeticException("Division by zero");
        }
    }
}

class ModulusCalculator {
    private int num1;
    private int num2;

    public void setNumbers(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int calculateModulus() {
        return num1 % num2;
    }

    public int calculateRemainder() {
        return num1 - (num1 / num2) * num2;
    }
}

class GradeConverterManager {
    private double grade;

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getLetterGrade() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    public String getRemarks() {
        return grade >= 60 ? "Passed" : "Failed";
    }
}

class AgeEligibilityChecker {
    public void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
    }
}

class ArrayManager {
    private int[] array;
    private int index = 0;

    public ArrayManager(int size) {
        array = new int[size];
    }

    public void addElement(int element) {
        if (index < array.length) {
            array[index++] = element;
        }
    }

    public String getArrayAsString() {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }

    public int calculateSum() {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    public double calculateAverage() {
        return (double) calculateSum() / array.length;
    }
}

class BubbleSorter {
    public void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public String getArrayAsString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }
}

class StudentGradeManager {
    private int[][] grades;
    private int students;
    private int subjects;

    public StudentGradeManager(int students, int subjects) {
        this.students = students;
        this.subjects = subjects;
        grades = new int[students][subjects];
    }

    public void inputGrades(Scanner scanner) {
        for (int i = 0; i < students; i++) {
            System.out.printf("Enter grades for student %d:\n", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.printf("Subject %d: ", j + 1);
                grades[i][j] = scanner.nextInt();
            }
        }
    }

    public void displayResults() {
        System.out.println("\n--- Student Grades ---");
        for (int i = 0; i < students; i++) {
            System.out.printf("Student %d Grades: ", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }
    }
}

 ```java
class MultiplicationTableGenerator {
    public void generateTable(int number) {
        System.out.println("\n--- Multiplication Table for " + number + " ---");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", number, i, number * i);
        }
    }
}

class ConsecutiveNumberChecker {
    public boolean areConsecutive(int a, int b, int c) {
        int[] numbers = {a, b, c};
        Arrays.sort(numbers);
        return (numbers[1] - numbers[0] == 1) && (numbers[2] - numbers[1] == 1);
    }
}

class WordCounter {
    public int countWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return 0;
        }
        String[] words = sentence.trim().split("\\s+");
        return words.length;
    }
}

class ArrayMerger {
    public int[] mergeArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, mergedArray, 0, arr1.length);
        System.arraycopy(arr2, 0, mergedArray, arr1.length, arr2.length);
        return mergedArray;
    }
}
``` ```java
// Additional classes used in the Main Menu Program

class Calculator {
    private double num1;
    private double num2;

    public void setNumbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }

    public double multiply() {
        return num1 * num2;
    }

    public double divide() {
        if (num2 != 0) {
            return num1 / num2;
        } else {
            throw new ArithmeticException("Division by zero");
        }
    }
}

class ModulusCalculator {
    private int num1;
    private int num2;

    public void setNumbers(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int calculateModulus() {
        return num1 % num2;
    }

    public int calculateRemainder() {
        return num1 - (num1 / num2) * num2;
    }
}

class GradeConverterManager {
    private double grade;

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getLetterGrade() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    public String getRemarks() {
        return grade >= 60 ? "Passed" : "Failed";
    }
}

class AgeEligibilityChecker {
    public void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
    }
}

class ArrayManager {
    private int[] array;
    private int index = 0;

    public ArrayManager(int size) {
        array = new int[size];
    }

    public void addElement(int element) {
        if (index < array.length) {
            array[index++] = element;
        }
    }

    public String getArrayAsString() {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }

    public int calculateSum() {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    public double calculateAverage() {
        return (double) calculateSum() / array.length;
    }
}

class BubbleSorter {
    public void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public String getArrayAsString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }
}

class StudentGradeManager {
    private int[][] grades;
    private int students;
    private int subjects;

    public StudentGradeManager(int students, int subjects) {
        this.students = students;
        this.subjects = subjects;
        grades = new int[students][subjects];
    }

    public void inputGrades(Scanner scanner) {
        for (int i = 0; i < students; i++) {
            System.out.printf("Enter grades for student %d:\n", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.printf("Subject %d: ", j + 1);
                grades[i][j] = scanner.nextInt();
            }
        }
    }

    public void displayResults() {
        System.out.println("\n--- Student Grades ---");
        for (int i = 0; i < students; i++) {
            System.out.printf("Student %d Grades: ", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }
    }
}

 ```java
class MultiplicationTableGenerator {
    public void generateTable(int number) {
        System.out.println("\n--- Multiplication Table for " + number + " ---");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", number, i, number * i);
        }
    }
}

class ConsecutiveNumberChecker {
    public boolean areConsecutive(int a, int b, int c) {
        int[] numbers = {a, b, c};
        Arrays.sort(numbers);
        return (numbers[1] - numbers[0] == 1) && (numbers[2] - numbers[1] == 1);
    }
}

class WordCounter {
    public int countWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return 0;
        }
        String[] words = sentence.trim().split("\\s+");
        return words.length;
    }
}

class ArrayMerger {
    public int[] mergeArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, mergedArray, 0, arr1.length);
        System.arraycopy(arr2, 0, mergedArray, arr1.length, arr2.length);
        return mergedArray;
    }
}
``` ```java
// Additional classes used in the Main Menu Program

class Calculator {
    private double num1;
    private double num2;

    public void setNumbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }

    public double multiply() {
        return num1 * num2;
    }

    public double divide() {
        if (num2 != 0) {
            return num1 / num2;
        } else {
            throw new ArithmeticException("Division by zero");
        }
    }
}

class ModulusCalculator {
    private int num1;
    private int num2;

    public void setNumbers(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int calculateModulus() {
        return num1 % num2;
    }

    public int calculateRemainder() {
        return num1 - (num1 / num2) * num2;
    }
}

class GradeConverterManager {
    private double grade;

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getLetterGrade() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    public String getRemarks() {
        return grade >= 60 ? "Passed" : "Failed";
    }
}

class AgeEligibilityChecker {
    public void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
    }
}

class ArrayManager {
    private int[] array;
    private int index = 0;

    public ArrayManager(int size) {
        array = new int[size];
    }

    public void addElement(int element) {
        if (index < array.length) {
            array[index++] = element;
        }
    }

    public String getArrayAsString() {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }

    public int calculateSum() {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    public double calculateAverage() {
        return (double) calculateSum() / array.length;
    }
}

class BubbleSorter {
    public void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public String getArrayAsString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }
}

class StudentGradeManager {
    private int[][] grades;
    private int students;
    private int subjects;

    public StudentGradeManager(int students, int subjects) {
        this.students = students;
        this.subjects = subjects;
        grades = new int[students][subjects];
    }

    public void inputGrades(Scanner scanner) {
        for (int i = 0; i < students; i++) {
            System.out.printf("Enter grades for student %d:\n", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.printf("Subject %d: ", j + 1);
                grades[i][j] = scanner.nextInt();
            }
        }
    }

    public void displayResults() {
        System.out.println("\n--- Student Grades ---");
        for (int i = 0; i < students; i++) {
            System.out.printf("Student %d Grades: ", i + 1);
            for (int j = 0; j < subjects; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }
    }
}
