package oop;

/** Inheritance, super, abstraction and runtime polymorphism. */
public class RaghulInheritance {
    static abstract class Vehicle {
        protected final String plate;
        Vehicle(String plate) { this.plate = plate; }
        abstract double toll(int km);
        String receipt(int km) { return String.format("%s pays %.2f", plate, toll(km)); }
    }

    static class Car extends Vehicle {
        Car(String plate) { super(plate); }
        @Override double toll(int km) { return km * 1.5; }
    }

    static class Truck extends Vehicle {
        private final double tonnes;
        Truck(String plate, double tonnes) {
            super(plate);
            this.tonnes = tonnes;
        }
        @Override double toll(int km) { return km * (2 + tonnes * 0.4); }
        @Override String receipt(int km) { return super.receipt(km) + " for " + tonnes + " t"; }
    }

    public static void main(String[] args) {
        Vehicle[] queue = {new Car("CAR-1"), new Truck("TRUCK-9", 8)};
        for (Vehicle v : queue) System.out.println(v.receipt(60)); // picks the method by actual type
    }
}
