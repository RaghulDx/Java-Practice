package arrays;

import java.util.Arrays;
import java.util.Collections;

public class RaghulArraysClass {
    public static void main(String[] args) {
        int[] runs = {64, 12, 101, 45, 7};
        int[] copy = Arrays.copyOf(runs, runs.length);
        Arrays.sort(copy);
        System.out.println("sorted " + Arrays.toString(copy) + ", 45 is at " + Arrays.binarySearch(copy, 45));
        System.out.println("same content? " + Arrays.equals(runs, copy));

        Integer[] boxed = Arrays.stream(runs).boxed().toArray(Integer[]::new);
        Arrays.sort(boxed, Collections.reverseOrder());
        System.out.println("descending " + Arrays.toString(boxed));

        int[] squares = new int[6];
        Arrays.setAll(squares, i -> i * i);
        System.out.println("squares " + Arrays.toString(squares));

        final int[] locked = {1, 2, 3};
        locked[0] = 99; // final fixes the reference, not the contents
        System.out.println("final array " + Arrays.toString(locked));
    }
}
