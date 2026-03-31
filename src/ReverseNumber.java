
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int rev = 0;

        while (num > 0) {
            rev = rev * 10 + num % 10; // Get last digit and add to rev
            num = num / 10; // Remove last digit
        }

        System.out.println("Reversed number: " + rev);
        scanner.close();
    }
}

