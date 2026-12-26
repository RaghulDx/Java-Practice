package basics;

public class RaghulTypeCasting {
    public static void main(String[] args) {
        int marks = 457;
        double widened = marks;             // implicit
        int percent = (int) (widened / 5);  // explicit, drops the fraction
        System.out.println("average " + widened / 5 + " -> " + percent);
        System.out.println("rounded: " + Math.round(widened / 5));
        System.out.println("(byte) 300 = " + (byte) 300);
        System.out.println("(char) ('a' + 3) = " + (char) ('a' + 3));

        Object value = "text";
        if (value instanceof String s) System.out.println("safe cast, length " + s.length());
    }
}
