import java.util.HashSet;
import java.util.Set;

// Use a set to detect and remove duplicate values.
public class HashSetDemo {
    public static void main(String[] args) {
        Set<Integer> values = new HashSet<>();
        for (int value : new int[]{2, 4, 2, 6, 4}) values.add(value);
        System.out.println("Unique values: " + values.size());
        System.out.println("Contains 4: " + values.contains(4));
    }
}
