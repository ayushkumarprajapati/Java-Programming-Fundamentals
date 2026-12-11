import java.util.LinkedHashMap;
import java.util.Map;

// Count non-space characters in encounter order.
public class CharacterFrequency {
    static Map<Character, Integer> count(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char ch : text.toCharArray()) {
            if (!Character.isWhitespace(ch)) counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }
        return counts;
    }
    public static void main(String[] args) {
        System.out.println(count("banana"));
    }
}
