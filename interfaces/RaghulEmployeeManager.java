package interfaces;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/** Mini project: manage staff who are paid in different ways. */
public class RaghulEmployeeManager {
    interface Payable { double monthlyPay(); }

    static abstract class Employee implements Payable {
        final int id;
        final String name;
        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
        @Override public String toString() { return String.format("#%d %-8s %10.2f", id, name, monthlyPay()); }
    }

    static class Salaried extends Employee {
        private final double yearly;
        Salaried(int id, String name, double yearly) {
            super(id, name);
            this.yearly = yearly;
        }
        public double monthlyPay() { return yearly / 12; }
    }

    static class Hourly extends Employee {
        private final double rate;
        private final int hours;
        Hourly(int id, String name, double rate, int hours) {
            super(id, name);
            this.rate = rate;
            this.hours = hours;
        }
        public double monthlyPay() {
            int extra = Math.max(0, hours - 160);
            return rate * (hours - extra) + rate * 1.5 * extra;
        }
    }

    private final Map<Integer, Employee> staff = new LinkedHashMap<>();

    void add(Employee e) {
        if (staff.putIfAbsent(e.id, e) != null) throw new IllegalArgumentException("Duplicate id " + e.id);
    }

    boolean remove(int id) { return staff.remove(id) != null; }

    void report() {
        staff.values().stream().sorted(Comparator.comparingDouble(Employee::monthlyPay).reversed()).forEach(System.out::println);
        System.out.printf("Payroll: %.2f%n", staff.values().stream().mapToDouble(Employee::monthlyPay).sum());
    }

    public static void main(String[] args) {
        RaghulEmployeeManager manager = new RaghulEmployeeManager();
        manager.add(new Salaried(1, "Meena", 960_000));
        manager.add(new Hourly(2, "Arun", 400, 172));
        manager.add(new Hourly(3, "Divya", 350, 120));
        manager.report();
        System.out.println("removed 3: " + manager.remove(3));
        manager.report();
    }
}
