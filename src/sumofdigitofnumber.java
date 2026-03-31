import java.util.Scanner;

public class sumofdigitofnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
       int sum = 0;
       while(num!=0){
          int digit = num % 10;//Get the last digit
          sum +=digit; //Add it to the sum
          num /=10; //Remove the last digit
       }
        System.out.println(sum);
    }
}
