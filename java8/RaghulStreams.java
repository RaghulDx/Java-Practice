package java8;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RaghulStreams {
    record Order(String city, String item, int quantity, double price) {
        double total() { return quantity * price; }
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("Chennai", "Lamp", 2, 450), new Order("Vellore", "Desk", 1, 3200),
            new Order("Chennai", "Chair", 4, 900), new Order("Vellore", "Lamp", 3, 450));

        System.out.println("revenue: " + orders.stream().mapToDouble(Order::total).sum());

        Map<String, Double> byCity = orders.stream()
            .collect(Collectors.groupingBy(Order::city, TreeMap::new, Collectors.summingDouble(Order::total)));
        System.out.println("by city: " + byCity);

        System.out.println("items: " + orders.stream().map(Order::item).distinct().sorted().collect(Collectors.joining(", ")));
        System.out.println("bulk or not: " + orders.stream()
            .collect(Collectors.partitioningBy(o -> o.quantity() > 2, Collectors.counting())));

        System.out.println("primes: " + IntStream.rangeClosed(2, 40)
            .filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0))
            .boxed().toList());
    }
}
