// Check if a non-negative integer reads the same backwards.
public class NumberPalindrome {
    static boolean isPalindrome(int number) {
        if (number < 0) return false;
        int remaining = number;
        long reversed = 0;
        while (remaining > 0) {
            reversed = reversed * 10 + remaining % 10;
            remaining /= 10;
        }
        return reversed == number;
    }
    public static void main(String[] args) {
        System.out.println("121: " + isPalindrome(121));
        System.out.println("123: " + isPalindrome(123));
    }
}
