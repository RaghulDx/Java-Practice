package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Comparable for the natural order, Comparator for every other order. */
public class RaghulSorting {
    record Movie(String name, int year, double score) implements Comparable<Movie> {
        @Override public int compareTo(Movie other) { return Integer.compare(year, other.year); }
    }

    public static void main(String[] args) {
        List<Movie> shelf = new ArrayList<>(List.of(
            new Movie("Paper Moonrise", 2019, 7.9), new Movie("Third Platform", 2011, 8.4), new Movie("Salt Lines", 2023, 7.9)));
        Collections.sort(shelf);
        System.out.println("by year: " + shelf);
        shelf.sort(Comparator.comparingDouble(Movie::score).reversed().thenComparing(Movie::name));
        System.out.println("by score, name: " + shelf);
    }
}
