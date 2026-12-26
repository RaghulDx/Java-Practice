package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.*;

/** Lambdas, built-in functional interfaces, method references, Optional. */
public class RaghulLambdas {
    static Optional<String> firstLong(List<String> words, int length) {
        for (String w : words) if (w.length() >= length) return Optional.of(w);
        return Optional.empty();
    }

    public static void main(String[] args) {
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> big = n -> n > 50;
        System.out.println("64 even and big: " + even.and(big).test(64) + ", 7 odd: " + even.negate().test(7));

        Function<String, String> clean = String::strip;
        System.out.println(clean.andThen(String::toUpperCase).apply("  java  "));

        Supplier<List<String>> maker = ArrayList::new; // constructor reference
        List<String> names = maker.get();
        Consumer<String> save = names::add;            // bound method reference
        save.andThen(n -> System.out.println("saved " + n)).accept("Raghul");

        BinaryOperator<Integer> add = Integer::sum;
        System.out.println(add.apply(19, 23));

        List<String> words = List.of("tea", "coffee");
        System.out.println(firstLong(words, 5).map(String::length).orElse(0));
        System.out.println(firstLong(words, 10).orElse("nothing found"));
    }
}
