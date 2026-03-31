
import java.util.Scanner;

class multiplicationtable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        int i;
        for (i = 1; i <= 10; i++) {
            int mul = num * i;
            System.out.println(mul);
        }



    }
}

