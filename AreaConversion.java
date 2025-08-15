import java.util.Scanner;

public class AreaConversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user input for S1 and S2
        System.out.print("Enter Length of S1 (cm): ");
        double s1 = scanner.nextDouble();

        System.out.print("Enter Height of S2 (cm): ");
        double s2 = scanner.nextDouble();

        // Calculate the area in square cm (S1 * S2)
        double areaCm2 = s1 * s2;
        double areaM2 = areaCm2 / 10000; // convert to square meters
        double areaIn2 = areaCm2 / 6.4516; // convert to square inches
        double areaFt2 = areaCm2 / 929.0304; // convert to square feet
        
        double hcm = s2;
        double hm = hcm/100;
        double hin = hcm/2.54;
        double hft = hcm/30.48;

        
        String output = "Enter the lenght of S1 (cm): " + s1 + "\n" + "Enter the lenght of S1 (cm): " + s2 + "\n" + "\t\t" + "      Area: " + areaCm2+ " sq.cm" + "\n" + "\t\t\t" + "     " + areaM2 + " sq.m"+"\n" + "\t\t\t" + "     " +areaIn2 + " sq.in" + "\n" + "\t\t\t" + "     " + areaFt2 + " sq.ft" +"\n"+ "\t\t" + "    Height: "+ hcm + " cm" + "\n" + "\t\t\t" + "     " + hm +" m" + "\n" + "\t\t\t" + "     " + hin +" in" + "\n" + "\t\t\t" + "     " + hft + " ft";
        System.out.println(output);
 
        scanner.close();
    }
}
