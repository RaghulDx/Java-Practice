package oop;

/** Classes, constructors, this, encapsulation and Object methods. */
public class RaghulClassesObjects {
    static class Phone {
        private final String model;
        private int battery;

        Phone(String model) { this(model, 100); } // calls the other constructor

        Phone(String model, int battery) {
            this.model = model;
            setBattery(battery);
        }

        int getBattery() { return battery; }

        void setBattery(int battery) {
            if (battery < 0 || battery > 100) throw new IllegalArgumentException("battery must be 0-100");
            this.battery = battery;
        }

        @Override public String toString() { return model + " (" + battery + "%)"; }
        @Override public boolean equals(Object o) { return o instanceof Phone p && p.model.equals(model); }
        @Override public int hashCode() { return model.hashCode(); }
    }

    public static void main(String[] args) {
        Phone full = new Phone("R1"), low = new Phone("R1", 15);
        System.out.println(full + ", " + low + ", equal: " + full.equals(low));
        try {
            low.setBattery(140);
        } catch (IllegalArgumentException e) {
            System.out.println("rejected: " + e.getMessage());
        }
    }
}
