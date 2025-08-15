import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Parallelogram {

    public static void main(String[] args) throws IOException {

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        // Getting input
        System.out.print("Enter Length of S1 (cm.): ");
        double s1 = Double.parseDouble(reader.readLine());

        System.out.print("Enter Length of S2 (cm.): ");
        double s2 = Double.parseDouble(reader.readLine());

        // Calculating area
        double area = s1 * s2;

        // Convert area to different units
        double areaSqM = area / 10000;
        double areaSqIn = area * 0.155;
        double areaSqFt = area * 0.00107639;

        // Convert height to different units
        double heightM = s2 / 100;
        double heightIn = s2 * 0.393701;
        double heightFt = s2 * 0.0328084;

        // Formatting the output to match the layout
        System.out.println();
        System.out.printf("%-23s : %-10.5f sq. cm.\n", "                   Area", area);
        System.out.printf("%-23s : %-10.5f sq. m.\n", "", areaSqM);
        System.out.printf("%-23s : %-10.5f sq. in.\n", "", areaSqIn);
        System.out.printf("%-23s : %-10.5f sq. ft.\n", "", areaSqFt);
        System.out.println();
        System.out.printf("%-23s : %-10.5f cm.\n", "                 Height", s2);
        System.out.printf("%-23s : %-10.5f m.\n", "", heightM);
        System.out.printf("%-23s : %-10.5f in.\n", "", heightIn);
        System.out.printf("%-23s : %-10.5f ft.\n", "", heightFt);

    }
}
