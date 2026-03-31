public class ArrayExample {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
    }

    void sumofArray() {
        int arr[] = {4, 5, 7};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            System.out.println(sum);
        }
    }
}
