// Calculate factorial using a loop.
public class Factorial {
    static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("Use 0 to 20");
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }
    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.println("0! = " + factorial(0));
    }
}
