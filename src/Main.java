import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number :");
        int num1 = sc.nextInt();
        System.out.println("Enter Second Number : ");
        int num2 = sc.nextInt();
        int ans = num1 - num2 ;
        int ans2 = num1 * num2;
        int ans3 = num1 / num2;
        System.out.println(ans);
        System.out.println(ans2);
        System.out.println(ans3);
        sc.close();




    }

}