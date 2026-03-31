public class Maxvalue{
    public static void main(String[] args) {
        int arr[]= {4,7,6,9};
        int ans = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > ans ){
                ans = arr[i];

            }
        }
        System.out.println(ans);
    }
}
