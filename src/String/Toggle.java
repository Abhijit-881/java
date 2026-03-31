package String;


import java.util.Scanner;

public class Toggle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input line from user
        StringBuilder str = new StringBuilder(sc.nextLine());

        // Print the original input (optional)
        System.out.println("Original: " + str);

        // Loop through each character in the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Skip spaces
            if (ch == ' ') continue;

            // Convert character to ASCII value
            int ascii = (int) ch;

            // Check if character is lowercase
            boolean isCapital = true; // Assume it's uppercase

            if (ascii >= 97) isCapital = false; // If ascii >= 97, it's lowercase

            // Toggle the case
            if (isCapital) {
                ascii += 32;  // Capital to small
            } else {
                ascii -= 32;  // Small to capital
            }

            // Set the new character in the StringBuilder
            str.setCharAt(i, (char) ascii);
        }

        // Print the toggled result
        System.out.println("Toggled: " + str);
    }
}
