

import java.util.Scanner;

public class factorialnum {
    public static void main(String[] args) {
        Scanner at = new Scanner(System.in);
        System.out.println("Enter the Number :");
        int num = at.nextInt();
        int i;
        int fact = 1;
        for(i=1 ; i<=num; i++) {
            fact = fact * i;
            System.out.println(fact);
        }

    }
}

