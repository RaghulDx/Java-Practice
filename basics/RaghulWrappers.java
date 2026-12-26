package basics;

public class RaghulWrappers {
    public static void main(String[] args) {
        Integer boxed = 42;      // autoboxing
        int plain = boxed;       // unboxing
        System.out.println("sum: " + (boxed + plain));

        int parsed = Integer.parseInt("1100", 2);
        System.out.println("binary 1100 = " + parsed + ", hex = " + Integer.toHexString(parsed));

        Integer a = 1000, b = 1000;
        System.out.println("equals: " + a.equals(b) + " (compare wrappers with equals, not ==)");
        System.out.println("isDigit('7'): " + Character.isDigit('7'));
    }
}
