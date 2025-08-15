import java.io.BufferedReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsolidatedProgram {

    public static void basicOperators(BufferedReader reader) throws IOException {
        double S1 = 0, S2 = 0;

        // User Input for S1 with error handling
        while (true) {
            try {
                System.out.printf("Enter Length of S1 (cm.): ");
                S1 = Double.parseDouble(reader.readLine());
                if (S1 <= 0) throw new IllegalArgumentException("Length must be positive.");
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. " + e.getMessage());
            }
        }
        // User Input for S2 with error handling
        while (true) {
            try {
                System.out.printf("Enter Length of S2 (cm.): ");
                S2 = Double.parseDouble(reader.readLine());
                if (S2 <= 0) throw new IllegalArgumentException("Length must be positive.");
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. " + e.getMessage());
            }
        }
        
        // Clear the console (May not work for some system)
        System.out.print("\033[H\033[2J");
        System.out.flush();
        
        // Calculating and displaying the Area in different units
        System.out.println();
        System.out.printf("                    Area : %.3f sq. cm.\n", S1 * S2);
        System.out.printf("                         : %.3f sq. m.\n", (S1 * S2) / 10000);
        System.out.printf("                         : %.3f sq. in.\n", (S1 * S2) * 0.155);
        System.out.printf("                         : %.3f sq. ft.\n", (S1 * S2) * 0.00107639);
        System.out.println();

        // Calculating and displaying the Height in different units
        System.out.printf("                  Height : %.3f cm.\n", S2);
        System.out.printf("                         : %.3f m.\n", S2 / 100);
        System.out.printf("                         : %.3f in.\n", S2 * 0.393701);
        System.out.printf("                         : %.3f ft.\n", S2 * 0.0328084);
    }

    public static void modulusOperators(BufferedReader reader) throws IOException {
        System.out.printf("This program converts input time in Seconds to its equivalent in Hours, Minutes, and Seconds\n");
        System.out.println();       
        long time = 0; 
        // Input for Time with error handling
        while (true) {
            try { System.out.printf("     Input time in seconds              :  ");
                String input = reader.readLine(); // Read input as a String
                time = Long.parseLong(input); // Convert the input to a long
                if (time <= 0) throw new IllegalArgumentException("Time must be positive.");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println("An error occurred while reading input."); } }            
        // Using modulus operator to calculate hours, minutes, and seconds
        long hours = time / 3600;
        long minutes = (time % 3600) / 60;
        long seconds = time % 60;      
        // Output the converted results
        System.out.printf("\n     The inputted time is equivalent to :  %d Hours, %d Minutes, %d Seconds\n", 
                          hours, minutes, seconds);
    }

    public static void gradesEvaluation(Scanner scanner) {
        String gradeInput = "";	
        System.out.printf("A program to input grades in percentage (%%)\n"
                + "and output its numerical equivalent and remarks\n\n");
        System.out.printf("     Input Grade in Percentage (%%)   : ");
        gradeInput = scanner.nextLine();
          
        try { double grade = Double.parseDouble(gradeInput);    
            if (grade >= 97 && grade <= 100) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 1.00);
                System.out.printf("\n     Remarks                         : Excellent");
            } else if (grade >= 94 && grade <= 96) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 1.25);
                System.out.printf("\n     Remarks                         : Excellent");
            } else if (grade >= 91 && grade <= 93) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 1.50);
                System.out.printf("\n     Remarks                         : Very Good");                
            } else if (grade >= 88 && grade <= 90) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 1.75);
                System.out.printf("\n     Remarks                         : Very Good");
            } else if (grade >= 85 && grade <= 87) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 2.00);
                System.out.printf("\n     Remarks                         : Good");
            } else if (grade >= 83 && grade <= 84) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 2.25);
                System.out.printf("\n     Remarks                         : Good");
            } else if (grade >= 80 && grade <= 82) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 2.50);
                System.out.printf("\n     Remarks                         : Fair");
            } else if (grade >= 78 && grade <= 79) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 2.75);
                System.out.printf("\n     Remarks                         : Fair");
            } else if (grade >= 75 && grade <= 77) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 3.00);
                System.out.printf("\n     Remarks                         : Passed");
            } else if (grade >= 70 && grade <= 74) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 4.00);
                System.out.printf("\n     Remarks                         : Conditional");
            } else if (grade >= 50 && grade <= 69) { 
                System.out.printf("\n     Equivalent Numerical Grade      : %.2f\n", 5.00);
                System.out.printf("\n     Remarks                         : Failed");
             // Handles input outside the range
            } else { System.out.printf("\n     Equivalent Numerical Grade      : None\n");
                System.out.printf("\n     Remarks                         : Invalid Input Grade"); }
        } catch (NumberFormatException e) {
            // Handle invalid input
            System.out.printf("\n     Equivalent Numerical Grade      : None\n");
            System.out.printf("\n     Remarks                         : Invalid Input Grade");
        }
    }

    public static void numberAnalysis(Scanner scanner) {
        System.out.print("This program using Decision and Repetition Control Structures displays how many digit/s inputted\n"
                + "by the user, the equivalent inputted number in words, and in Roman Numerals.\n");
        int number = -1;
        boolean validInput = false;
        while (!validInput) {
            System.out.print("\n     Enter Integer Number: ");
            try { number = scanner.nextInt();
                if (number < 0 || number > 99999) {
                    System.out.println("\n     You entered an INVALID INPUT."
                            + "\n          ...." + "\n          ....");
                } else { validInput = true; }
            } catch (InputMismatchException e) {
                System.out.println("\n     You entered an INVALID INPUT."
                        + "\n     ...." + "\n     ....");
                scanner.next(); // clear invalid input
            }
        }
        int numDigits = String.valueOf(number).length();
        if (numDigits == 1) {
            System.out.println("\n     You entered a one digit number.");
        } else if (numDigits == 2) {
            System.out.println("\n     You entered a two digit number.");
        } else if (numDigits == 3) {
            System.out.println("\n     You entered a three digit number.");
        } else if (numDigits == 4) {
            System.out.println("\n     You entered a four digit number.");
        } else if (numDigits == 5) {
            System.out.println("\n     You entered a five digit number.");
        }
        System.out.println("     The Number is " + number);
        if (number == 0) {
            System.out.println("     Number in words    : zero"
                    + "\n     In Roman Numerals  : 0");
        } else {    
            String words = "";
            int tempNumber = number; // Convert number to words
            if (tempNumber >= 20000) {
                if (tempNumber / 10000 == 2) words += "Twenty ";
                if (tempNumber / 10000 == 3) words += "Thirty ";
                if (tempNumber / 10000 == 4) words += "Forty ";
                if (tempNumber / 10000 == 5) words += "Fifty ";
                if (tempNumber / 10000 == 6) words += "Sixty ";
                if (tempNumber / 10000 == 7) words += "Seventy ";
                if (tempNumber / 10000 == 8) words += "Eighty ";
                if (tempNumber / 10000 == 9) words += "Ninety ";
                tempNumber %= 10000;
                int Index1Digit = (number / 1000) % 10; 
                if (Index1Digit == 0) words += "Thousand "; //Adds Thousands if index 1 is 0
            }
            // Handle numbers from 10,000 to 19,999
            if (tempNumber >= 10000) {
                if (tempNumber / 1000 == 10) words += "Ten Thousand ";
                if (tempNumber / 1000 == 11) words += "Eleven Thousand ";
                if (tempNumber / 1000 == 12) words += "Twelve Thousand ";
                if (tempNumber / 1000 == 13) words += "Thirteen Thousand ";
                if (tempNumber / 1000 == 14) words += "Fourteen Thousand ";
                if (tempNumber / 1000 == 15) words += "Fifteen Thousand ";
                if (tempNumber / 1000 == 16) words += "Sixteen Thousand ";
                if (tempNumber / 1000 == 17) words += "Seventeen Thousand ";
                if (tempNumber / 1000 == 18) words += "Eighteen Thousand ";
                if (tempNumber / 1000 == 19) words += "Nineteen Thousand ";
                tempNumber %= 1000;
            }
            // Handle thousands
            if (tempNumber >= 1000) {
                if (tempNumber / 1000 == 1) words += "One Thousand ";
                if (tempNumber / 1000 == 2) words += "Two Thousand ";
                if (tempNumber / 1000 == 3) words += "Three Thousand ";
                if (tempNumber / 1000 == 4) words += "Four Thousand ";
                if (tempNumber / 1000 == 5) words += "Five Thousand ";
                if (tempNumber / 1000 == 6) words += "Six Thousand ";
                if (tempNumber / 1000 == 7) words += "Seven Thousand ";
                if (tempNumber / 1000 == 8) words += "Eight Thousand ";
                if (tempNumber / 1000 == 9) words += "Nine Thousand ";
                tempNumber %= 1000;
            }
            // Handle hundreds
            if (tempNumber >= 100) {
                if (tempNumber / 100 == 1) words += "One Hundred ";
                if (tempNumber / 100 == 2) words += "Two Hundred ";
                if (tempNumber / 100 == 3) words += "Three Hundred ";
                if (tempNumber / 100 == 4) words += "Four Hundred ";
                if (tempNumber / 100 == 5) words += "Five Hundred ";
                if (tempNumber / 100 == 6) words += "Six Hundred ";
                if (tempNumber / 100 == 7) words += "Seven Hundred ";
                if (tempNumber / 100 == 8) words += "Eight Hundred ";
                if (tempNumber / 100 == 9) words += "Nine Hundred ";
                tempNumber %= 100;
            }
            // Handle tens
            if (tempNumber >= 20) {
                if (tempNumber / 10 == 2) words += "Twenty ";
                if (tempNumber / 10 == 3) words += "Thirty ";
                if (tempNumber / 10 == 4) words += "Forty ";
                if (tempNumber / 10 == 5) words += "Fifty ";
                if (tempNumber / 10 == 6) words += "Sixty ";
                if (tempNumber / 10 == 7) words += "Seventy ";
                if (tempNumber / 10 == 8) words += "Eighty ";
                if (tempNumber / 10 == 9) words += "Ninety ";
                tempNumber %= 10;
            }
            // Handle teens
            if (tempNumber >= 10) {
                if (tempNumber == 10) words += "Ten ";
                if (tempNumber == 11) words += "Eleven ";
                if (tempNumber == 12) words += "Twelve ";
                if (tempNumber == 13) words += "Thirteen ";
                if (tempNumber == 14) words += "Fourteen ";
                if (tempNumber == 15) words += "Fifteen ";
                if (tempNumber == 16) words += "Sixteen ";
                if (tempNumber == 17) words += "Seventeen ";
                if (tempNumber == 18) words += "Eighteen ";
                if (tempNumber == 19) words += "Nineteen ";
                tempNumber = 0;
            }
            // Handle ones
            if (tempNumber > 0) {
                if (tempNumber == 1) words += "One";
                if (tempNumber == 2) words += "Two";
                if (tempNumber == 3) words += "Three";
                if (tempNumber == 4) words += "Four";
                if (tempNumber == 5) words += "Five";
                if (tempNumber == 6) words += "Six";
                if (tempNumber == 7) words += "Seven";
                if (tempNumber == 8) words += "Eight";
                if (tempNumber == 9) words += "Nine";
            }
            System.out.println("     The Number in words : " + words.trim());
        }
        // Convert number to Roman numerals
        if (number >= 1 && number <= 3999) {
            String roman = "";
            int tempNumber = number;
            while (tempNumber >= 1000) { roman += "M"; 
                   tempNumber -= 1000; }
            if (tempNumber >= 900) { roman += "CM"; 
                tempNumber -= 900;} 
            if (tempNumber >= 500) { roman += "D";
                tempNumber -= 500; }
            if (tempNumber >= 400) { roman += "CD";
                tempNumber -= 400; }
            while (tempNumber >= 100) { roman += "C";
                tempNumber -= 100; }
            if (tempNumber >= 90) { roman += "XC";
                tempNumber -= 90; }
            if (tempNumber >= 50) { roman += "L";
                tempNumber -= 50; }
            if (tempNumber >= 40) { roman += "XL";
                tempNumber -= 40; }
            while (tempNumber >= 10) { roman += "X";
                tempNumber -= 10; }
            if (tempNumber == 9) { roman += "IX";
                tempNumber -= 9; }
            if (tempNumber >= 5) { roman += "V";
                tempNumber -= 5; }
            if (tempNumber == 4) { roman += "IV";
                tempNumber -= 4; }
            while (tempNumber >= 1) { roman += "I";
                tempNumber -= 1;
            }
            System.out.println("     In Roman Numerals   : " + roman);
        } else if (number > 3999) {
            System.out.println("     In Roman Numerals   : OUT OF RANGE");
        }
    }

    public static void duplicateCheck(Scanner scanner) {
        int[] numbers = new int[10];
        String[] strings = new String[10];
        System.out.println("This program using One Dimensional Array finds duplicate values in an array of inputted integers and strings.");
        for (int i = 0; i < 10; i++) {
            System.out.print("\nEnter Number [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }
        System.out.println();
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println("Duplicate Numeric Element: " + numbers[i]);
                    break;
                }
            }
        }
        scanner.nextLine();
        for (int i = 0; i < 10; i++) {
            System.out.print("\nEnter Letters [" + i + "]: ");
            strings[i] = scanner.nextLine();
        }
        System.out.println();
        for (int i = 0; i < strings.length; i++) {
            for (int j = i + 1; j < strings.length; j++) {
                if (strings[i].equals(strings[j])) {
                    System.out.println("Duplicate String Element: " + strings[i]);
                    break;
                }
            }
        }
    }

    public static void bubbleSort(Scanner scanner) {
        int[] numbers = new int[10]; 
        System.out.println("This is a Java program that implements the Bubble Sort to sort ten (10) \n"
                + "inputted integers in descending order.\n");
        int i = 0;
        while (i < 10) {
            System.out.print("\tEnter Number " + (i + 1) + " : ");
            numbers[i] = scanner.nextInt();
            i++;
        }
        int outer = 0;
        while (outer < numbers.length - 1) {
            int inner = 0;
            while (inner < numbers.length - outer - 1) {
                if (numbers[inner] < numbers[inner + 1]) {
                    int temp = numbers[inner];
                    numbers[inner] = numbers[inner + 1];
                    numbers[inner + 1] = temp;
                }
                inner++;
            }
            outer++;
        }
        System.out.println("\nSorted integers in descending order:");
        i = 0;
        while (i < numbers.length) {
            System.out.println("\t" + numbers[i]);
            i++;
        }
    }

    public static void studentGrades(Scanner scanner) {
        int numStudents = 5;
        int numActivities = 3;
        double[][] grades = new double[numStudents][numActivities];
        System.out.println("This program will input grades of three (3) assigned activities of five"
                            + "\nstudents and calculate the average grades of the activities of each of"
                            + "\nthe five (5) students.");
        System.out.println("");
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < numActivities; j++) {
                System.out.printf("\tEnter grade of Student #%d for Activity [%d]: ", i + 1, j + 1);
                grades[i][j] = scanner.nextDouble();
            }
            System.out.println("");
        }
        System.out.println("");
        System.out.println("\n                          STUDENT GRADES\n");
        System.out.println("            Activity#1   Activity#2   Activity#3    Average ");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < numStudents; i++) {
            double sum = 0;
            System.out.printf("Student#%d    ", i + 1);
            for (int j = 0; j < numActivities; j++) {
                System.out.printf("  %.0f         ", grades[i][j]);
                sum += grades[i][j];
            }
            double average = sum / numActivities;
            System.out.printf(" %.2f\n", average);
        }
    }

    public static void multiplicationTable() {
        int[][] table = new int[12][12];
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        System.out.println();
        System.out.println("                                   MULTIPLICATION TABLE                               ");
        System.out.println();
        System.out.print("   ┌──────┬");
        for (int j = 1; j < 12; j++) {
            System.out.print("──────┬");
        }
        System.out.println("──────┐");
        System.out.print("   │      │");
        for (int j = 1; j <= 12; j++) {
            System.out.printf("%4d  │", j);
        }
        System.out.println();
        System.out.print("   ├──────┼");
        for (int j = 1; j < 12; j++) {
            System.out.print("──────┼");
        }
        System.out.println("──────┤");
        for (int i = 0; i < 12; i++) {
            System.out.printf("   │%4d  │", i + 1);
            for (int j = 0; j < 12; j++) {
                System.out.printf("%4d  │", table[i][j]);
            }
            System.out.println();
            if (i < 11) {
                System.out.print("   ├──────┼");
                for (int j = 1; j < 12; j++) {
                    System.out.print("──────┼");
                }   
                System.out.println("──────┤");
            }
        }
        System.out.print("   └──────┴");
        for (int j = 1; j < 12; j++) {
            System.out.print("──────┴");
        }
        System.out.println("──────┘");
        System.out.println();
    }

    public static void checkConsecutiveNumbers(Scanner scanner) {
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        if (Math.abs(a - b) == 1) {
            System.out.println("The numbers are consecutive.");
        } else {
            System.out.println("The numbers are not consecutive.");
        }
    }

    public static void countWordsInSentence(Scanner scanner) {
        System.out.println("This program will count all words in a sentence (string).");
        System.out.print("\tInput the sentence             : ");
        scanner.nextLine(); // Consume any leftover newline
        String sentence = scanner.nextLine();
        String[] words = sentence.trim().split("\\s+");
        int wordCount = words.length;
        System.out.print("\tNumber of words in the sentence: " + wordCount);
    }

    public static void mergeArrays(Scanner scanner) {
        System.out.println("This program takes two arrays as input and merges them into a third array. \n");
        System.out.print("Enter the First Array Limit: ");
        int size1 = scanner.nextInt();
        int[] array1 = new int[size1];
        System.out.println("");
        for (int i = 0; i < size1; i++) {
            System.out.print("\tEnter FirstArrayElement[" + i + "]    : ");
            array1[i] = scanner.nextInt();
        }
        System.out.print("\nEnter Second Array Limit: ");
        int size2 = scanner.nextInt();
        int[] array2 = new int[size2];
        System.out.println("");
        for (int i = 0; i < size2; i++) {
            System.out.print("\tEnter SecondArrayElement[" + i + "]   : ");
            array2[i] = scanner.nextInt();
        }
        int[] mergedArray = new int[size1 + size2];
        System.arraycopy(array1, 0, mergedArray, 0, size1);
        System.arraycopy(array2, 0, mergedArray, size1, size2);
        System.out.println("\nMerge two Array Elements . . .\n");
        for (int i = 0; i < mergedArray.length; i++) {
            if (i < size1) {
                System.out.printf("\tFirstArrayElement[%d]\t      : %d\n", i, mergedArray[i]);
            } else {
                System.out.printf("\tSecondArrayElement[%d]\t      : %d\n", i - size1, mergedArray[i]);
            }
        }
    }
}