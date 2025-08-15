import java.util.Scanner;

public class TimeConverterTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TimeConverterManager timeConverter = new TimeConverterManager();

        System.out.println("This program converts input time in Seconds to its equivalent in Hours, Minutes, and Seconds");
        System.out.print("\n   Input time in seconds           : ");
        int seconds = scanner.nextInt();

        timeConverter.setTotalSeconds(seconds);

        System.out.println("\n   The inputted time equivalent to : " + timeConverter.getFormattedTimeConversion());

        scanner.close();
    }
}