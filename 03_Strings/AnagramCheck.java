import java.util.Arrays;
import java.util.Locale;

// Compare two strings after sorting normalized characters.
public class AnagramCheck {
    static boolean areAnagrams(String first, String second) {
        char[] a = first.toLowerCase(Locale.ROOT).replaceAll("\\s+", "").toCharArray();
        char[] b = second.toLowerCase(Locale.ROOT).replaceAll("\\s+", "").toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
    public static void main(String[] args) {
        System.out.println(areAnagrams("Listen", "Silent"));
        System.out.println(areAnagrams("Java", "Python"));
    }
}
