import java.util.Scanner;
public class WordCounterTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WordCounter counter = new WordCounter();
        char continueChoice;
        
        System.out.println("This program will count all words in a sentence (string).");
        do {
            System.out.print("\n     Input the sentence    \t     : ");
            String sentence = scanner.nextLine();
            int wordCount = counter.countWords(sentence);
            System.out.println("     Number of words in the sentence : " + wordCount);
            System.out.print("\nInput another sentence [Y/N]? ");
            continueChoice = scanner.next().toUpperCase().charAt(0);
            scanner.nextLine(); 
        } while (continueChoice == 'Y');
        
        System.out.println("\nProgram terminated . . .");
        scanner.close();
    }
}