import java.util.Scanner;

public class StudentGradesManager {
    private int numStudents;
    private int numActivities;
    private double[][] grades;
    private double[] averages;

    public StudentGradesManager(int numStudents, int numActivities) {
        this.numStudents = numStudents;
        this.numActivities = numActivities;
        this.grades = new double[numStudents][numActivities];
        this.averages = new double[numStudents];
    }

    public void inputGrades(Scanner scanner) {
        System.out.println("This program will input grades of three (3) assigned activities of five ");
        System.out.println("students and calculate the average grades of the activities of each of ");
        System.out.println("the five (5) students.\n");

        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < numActivities; j++) {
                System.out.print("       Enter grade of Student #" + (i + 1) + " for Activity [" + (j + 1) + "]: ");
                grades[i][j] = scanner.nextDouble();
            }
            System.out.println(); 
        }
    }

    public void calculateAverages() {
        for (int i = 0; i < numStudents; i++) {
            double total = 0;
            for (int j = 0; j < numActivities; j++) {
                total += grades[i][j];
            }
            averages[i] = total / numActivities;
        }
    }

    public void printGrades() {
        System.out.println("\n\t\t\t   STUDENT GRADES");
        System.out.printf("\n\t    Activity#1     Activity#2     Activity#3     Average\n");
        System.out.println("------------------------------------------------------------------");
        
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("Student#%d\t%.0f\t      %.0f\t     %.0f       \t  %.2f\n", 
                              (i + 1), grades[i][0], grades[i][1], grades[i][2], averages[i]);
        }
    }
}