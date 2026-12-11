// Find the second-largest distinct integer in one pass.
public class SecondLargest {
    static int find(int[] values) {
        Integer largest = null, second = null;
        for (int value : values) {
            if (largest == null || value > largest) {
                second = largest;
                largest = value;
            } else if (value < largest && (second == null || value > second)) {
                second = value;
            }
        }
        if (second == null) throw new IllegalArgumentException("Need two distinct values");
        return second;
    }
    public static void main(String[] args) {
        System.out.println(find(new int[]{10, 30, 20, 30, 5}));
        System.out.println(find(new int[]{-9, -3, -6}));
    }
}
