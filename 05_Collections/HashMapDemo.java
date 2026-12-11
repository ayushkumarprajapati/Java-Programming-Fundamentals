import java.util.HashMap;
import java.util.Map;

// Store and retrieve key-value pairs.
public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Aman", 80);
        marks.put("Neha", 92);
        marks.put("Aman", 85);
        System.out.println(marks.get("Aman"));
        System.out.println(marks.getOrDefault("Riya", 0));
        System.out.println(marks.size());
    }
}
