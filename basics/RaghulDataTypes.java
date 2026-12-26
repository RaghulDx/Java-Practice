package basics;

public class RaghulDataTypes {
    static int visits; // fields get default values, local variables do not

    public static void main(String[] args) {
        byte floors = 12;
        short pages = 740;
        int population = 7_100_000;
        long starsCounted = 9_000_000_000L;
        float rating = 4.6f;
        double distanceKm = 346.75;
        char grade = 'S';
        boolean open = true;

        System.out.println("byte " + floors + ", short " + pages + ", int " + population + ", long " + starsCounted);
        System.out.println("float " + rating + ", double " + distanceKm + ", char " + grade + ", boolean " + open);
        System.out.println("default int field: " + visits);

        System.out.println("int range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("overflow wraps: " + (Integer.MAX_VALUE + 1));
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));
    }
}
