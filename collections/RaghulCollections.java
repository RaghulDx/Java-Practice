package collections;

import java.util.*;

/** List, Set, Queue, Deque, Map, iterators and the Collections class. */
public class RaghulCollections {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>(List.of("revise", "code", "sleep", "code"));
        tasks.add(1, "eat");
        ListIterator<String> cursor = tasks.listIterator();
        while (cursor.hasNext()) {
            String task = cursor.next();
            if (task.equals("sleep")) cursor.remove(); // safe removal while iterating
            else cursor.set(task.toUpperCase());
        }
        System.out.println("list " + tasks + ", CODE appears " + Collections.frequency(tasks, "CODE") + " times");

        System.out.println("linked set " + new LinkedHashSet<>(tasks) + ", sorted set " + new TreeSet<>(tasks));

        Queue<Integer> urgent = new PriorityQueue<>(Comparator.reverseOrder());
        Collections.addAll(urgent, 3, 9, 5);
        System.out.println("highest priority " + urgent.poll());

        Deque<String> undo = new ArrayDeque<>();
        undo.push("typed a");
        undo.push("typed b");
        System.out.println("undo " + undo.pop());

        TreeMap<Integer, String> grades = new TreeMap<>(Map.of(90, "S", 80, "A", 70, "B", 0, "F"));
        for (int mark : new int[]{95, 83, 42}) System.out.println(mark + " -> " + grades.floorEntry(mark).getValue());
    }
}
