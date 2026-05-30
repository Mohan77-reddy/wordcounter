import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        // Using BufferedReader for faster I/O processing on CodeChef
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        try {
            System.out.println("Enter the text to count words (or press Enter to exit):");
            String input = reader.readLine();
            
            // Check if input is null or completely empty/whitespace
            if (input == null || input.trim().isEmpty()) {
                System.out.println("Word Count: 0");
                System.out.println("Character Count (with spaces): 0");
                System.out.println("Character Count (without spaces): 0");
                return;
            }
            
            // Clean the string by trimming outer whitespace
            String trimmedInput = input.trim();
            
            // Split by any number of consecutive whitespace characters (spaces, tabs, newlines)
            String[] words = trimmedInput.split("\\s+");
            
            // Calculate character counts
            int totalCharsWithSpaces = input.length();
            int totalCharsWithoutSpaces = input.replace(" ", "").length();
            
            // Display Results
            System.out.println("\n--- Counter Results ---");
            System.out.println("Word Count: " + words.length);
            System.out.println("Character Count (with spaces): " + totalCharsWithSpaces);
            System.out.println("Character Count (without spaces): " + totalCharsWithoutSpaces);
            
        } catch (IOException e) {
            System.out.println("An error occurred while reading input.");
        }
    }
}