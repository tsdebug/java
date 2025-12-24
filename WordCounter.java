import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input sentence from the user
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        // Remove leading/trailing spaces and check if sentence is not empty
        if (sentence.trim().isEmpty()) {
            System.out.println("The number of words is: 0");
        } else {
            // Split sentence by one or more spaces
            String[] words = sentence.trim().split("\\s+");
            System.out.println("The number of words is: " + words.length);
        }

        scanner.close();
    }
}