package String;
import java.util.*;

public class Anagrams {

    public static boolean Anagram(String s1, String s2) {
        // Remove newlines and convert to lowercase (case-insensitive)
        s1 = s1.replaceAll("\n", " ").toLowerCase();
        s2 = s2.replaceAll("\n", " ").toLowerCase();

        // Check length first
        if (s1.length() != s2.length()) {
            return false;
        }

        // Convert to char arrays and sort
        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);

        // Compare sorted arrays
        return Arrays.equals(a1, a2);
    }

    public static void main(String[] args) {
        System.out.println(Anagram("Listen", "Silent")); // Should print: true
        System.out.println(Anagram("Hello", "Olelh"));   // Should print: true
        System.out.println(Anagram("Test", "Taste"));    // Should print: false
    }
}
