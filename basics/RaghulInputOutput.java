package basics;

import java.util.Scanner;

/** Reads "item price quantity" lines until "done" and prints a bill. */
public class RaghulInputOutput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double total = 0;
        System.out.println("Enter: item price quantity (or done)");
        while (in.hasNext()) {
            String item = in.next();
            if (item.equalsIgnoreCase("done")) break;
            double cost = in.nextDouble() * in.nextInt();
            total += cost;
            System.out.printf("%-12s %10.2f%n", item, cost);
        }
        System.out.printf("%-12s %10.2f%n", "TOTAL", total);
    }
}
