import java.util.Scanner;

public class FirstRepeatingNumber {

    static int firstRepeatingNumber(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // <-- fixed j < n and j++
                if (arr[i] == arr[j]) {
                    return arr[i]; // found the repeating number
                }
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :-");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter " + n + " numbers :-");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = firstRepeatingNumber(arr);
        if (result == -1) {
            System.out.println("No repeating numbers found.");
        } else {
            System.out.println("First repeating number is: " + result);
        }
    }
}

