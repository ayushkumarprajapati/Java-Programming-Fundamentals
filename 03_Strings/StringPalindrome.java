import java.util.Locale;

// Check a palindrome ignoring ASCII punctuation and case.
public class StringPalindrome {
    static boolean isPalindrome(String text) {
        String clean = text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("Never odd or even"));
        System.out.println(isPalindrome("Java"));
    }
}
