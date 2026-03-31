public class factorialrecursion {
    int calculateFactorial(int n) {
        if (n == 1) return 1; // Base case
        return n * calculateFactorial(n - 1);
    }
        public static void main(String[] args) {
            factorialrecursion fact = new factorialrecursion();
            System.out.println("Factorial of 5: " + fact.calculateFactorial(6));
        }
    }




