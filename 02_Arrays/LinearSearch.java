// Find the first index of a target value.
public class LinearSearch {
    static int search(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] values = {8, 3, 12, 5};
        System.out.println(search(values, 12));
        System.out.println(search(values, 99));
    }
}
