package generics;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/** Generic class, bounded types, wildcards and type erasure. */
public class RaghulGenerics {
    static class RingBuffer<T> {
        private final Object[] slots;
        private int head, size;

        RingBuffer(int capacity) { slots = new Object[capacity]; }

        void add(T item) { // overwrites the oldest item when full
            slots[(head + size) % slots.length] = item;
            if (size < slots.length) size++;
            else head = (head + 1) % slots.length;
        }

        @SuppressWarnings("unchecked")
        T poll() {
            if (size == 0) throw new NoSuchElementException();
            T item = (T) slots[head];
            head = (head + 1) % slots.length;
            size--;
            return item;
        }
    }

    static <T extends Comparable<T>> T middle(T a, T b, T c) {
        if (a.compareTo(b) > 0) return middle(b, a, c);
        if (b.compareTo(c) <= 0) return b;
        return a.compareTo(c) > 0 ? a : c;
    }

    static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) total += n.doubleValue();
        return total;
    }

    static void fill(List<? super Integer> target) { for (int i = 1; i <= 3; i++) target.add(i); }

    public static void main(String[] args) {
        RingBuffer<String> recent = new RingBuffer<>(2);
        recent.add("one");
        recent.add("two");
        recent.add("three");
        System.out.println(recent.poll() + ", " + recent.poll());
        System.out.println(middle(9, 2, 5) + " " + middle("pear", "apple", "mango"));

        List<Number> numbers = new ArrayList<>(List.of(0.5));
        fill(numbers);
        System.out.println(numbers + " sum " + sum(numbers));
        System.out.println("erased to one class: " + (new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass()));
    }
}
