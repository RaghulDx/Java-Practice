package strings;

public class RaghulStringBasics {
    public static void main(String[] args) {
        String a = "chennai", b = "chennai", c = new String("chennai");
        System.out.println("a == b: " + (a == b) + " (shared pool object)");
        System.out.println("a == c: " + (a == c) + ", a.equals(c): " + a.equals(c));
        System.out.println("a == c.intern(): " + (a == c.intern()));

        String route = "  Vellore -> Katpadi -> Chennai  ";
        String[] stops = route.trim().split("\\s*->\\s*");
        System.out.println(stops.length + " stops, last is " + stops[stops.length - 1].toUpperCase());
        System.out.println(String.join(", ", stops));
        System.out.println("indexOf Kat: " + route.indexOf("Kat") + ", contains Salem: " + route.contains("Salem"));

        a.concat(" city"); // result ignored: strings never change
        System.out.println(a);
    }
}
