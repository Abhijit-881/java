import java.util.Scanner;

public class TriplePair_sum {
    static int triplepairsum(int arr[],int target){
        int n = arr.length;
        int ans = 0 ;
        for (int i  = 0 ; i < n ; i++){
            for (int j = i+1; j < n ;j ++){
                for(int k = j+1 ; k < n ; k++){
                    if(arr[i] + arr[j] + arr[k] == target){
                        ans ++;

                    }

                }
            }
        }

        return ans ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number :- ");
        int n = sc.nextInt();
        int arr[] = new int [n];
        System.out.println("Enter " + n +" Number" );
        for(int i = 0 ; i < n; i++){
            arr[i] = sc.nextInt();

        }
        System.out.println("Enter Target :-");
        int target = sc.nextInt();
        System.out.println("The Triplet Number is " + triplepairsum(arr,target));


    }

}
