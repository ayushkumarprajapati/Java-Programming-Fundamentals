// Check whether an integer is prime.
public class PrimeNumber {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int number = 29;
        System.out.println(number + " is prime: " + isPrime(number));
        System.out.println("1 is prime: " + isPrime(1));
    }
}
