import java.util.Scanner;

public class StudentGradesTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create StudentGradesManager with 5 students and 3 activities
        StudentGradesManager gradesManager = new StudentGradesManager(5, 3);
        
        // Input grades
        gradesManager.inputGrades(scanner);
        
        // Calculate averages
        gradesManager.calculateAverages();
        
        // Print grades
        gradesManager.printGrades();
        
        // Close scanner
        scanner.close();
    }
}