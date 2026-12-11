import java.util.ArrayList;
import java.util.List;

// Add, update and remove elements from a dynamic list.
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Aman");
        names.add("Neha");
        names.add("Riya");
        names.set(1, "Kiran");
        names.remove("Aman");
        System.out.println(names);
    }
}
