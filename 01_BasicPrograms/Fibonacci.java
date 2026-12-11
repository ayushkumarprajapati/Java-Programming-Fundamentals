import java.util.Arrays;

// Generate the first n Fibonacci numbers.
public class Fibonacci {
    static long[] sequence(int n) {
        if (n < 0 || n > 93) throw new IllegalArgumentException("Use 0 to 93");
        long[] values = new long[n];
        if (n > 1) values[1] = 1;
        for (int i = 2; i < n; i++) values[i] = values[i - 1] + values[i - 2];
        return values;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(sequence(8)));
    }
}
