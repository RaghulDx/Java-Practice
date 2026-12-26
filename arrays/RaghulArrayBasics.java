package arrays;

import java.util.Arrays;

public class RaghulArrayBasics {
    static void rotateRight(int[] values, int by) {
        by %= values.length;
        reverse(values, 0, values.length - 1);
        reverse(values, 0, by - 1);
        reverse(values, by, values.length - 1);
    }

    static void reverse(int[] values, int from, int to) {
        while (from < to) {
            int held = values[from];
            values[from++] = values[to];
            values[to--] = held;
        }
    }

    public static void main(String[] args) {
        int[] temps = {31, 29, 35, 33, 38, 30};
        int max = temps[0], sum = 0;
        for (int t : temps) {
            max = Math.max(max, t);
            sum += t;
        }
        System.out.printf("max %d, average %.2f%n", max, (double) sum / temps.length);
        rotateRight(temps, 2);
        System.out.println("rotated by 2: " + Arrays.toString(temps));
    }
}
