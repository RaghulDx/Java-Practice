package exceptions;

public class RaghulExceptionBasics {
    static String classify(String input) {
        try {
            int value = Integer.parseInt(input.strip());
            return "100 / " + value + " = " + 100 / value;
        } catch (NumberFormatException e) {
            return "not a number";
        } catch (ArithmeticException | NullPointerException e) {
            return e.getClass().getSimpleName();
        } finally {
            System.out.print("[checked] "); // runs even though every path returns
        }
    }

    static class Resource implements AutoCloseable {
        private final String name;
        Resource(String name) {
            this.name = name;
            System.out.println("open " + name);
        }
        @Override public void close() { System.out.println("close " + name); }
    }

    public static void main(String[] args) {
        for (String input : new String[]{" 8 ", "0", "eight", null}) System.out.println(classify(input));

        try (Resource a = new Resource("A"); Resource b = new Resource("B")) {
            throw new IllegalStateException("failed inside");
        } catch (IllegalStateException e) {
            System.out.println("caught after closing: " + e.getMessage());
        }
    }
}
