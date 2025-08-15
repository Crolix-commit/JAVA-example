import java.util.Scanner;

public class GradeConverterTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeConverterManager gradeConverter = new GradeConverterManager();

        System.out.print("Enter grade in percentage: ");
        int gradePercentage = scanner.nextInt();

        gradeConverter.setGradePercentage(gradePercentage);

        System.out.println("A program to input grade in percentage (%) \nand output its numerical equivalent and remarks");
        System.out.println();
        System.out.println("   Input Grade in Percentage (%) : " + gradePercentage);
        
        if (gradeConverter.isValidGrade()) {
            double numericalEquivalent = gradeConverter.calculateNumericalEquivalent();
            String remarks = gradeConverter.getRemarks();
            
            System.out.println("   Equivalent Numerical Grade    : " + numericalEquivalent);
            System.out.println("   Remarks                       : " + remarks);
        } else {
            System.out.println("   Equivalent Numerical Grade    : None");
            System.out.println("   Remarks                       : Invalid Input Grade");
        }

        scanner.close();
    }
}