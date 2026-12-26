package methods;

public class RaghulOverloadingVarargs {
    static double area(double radius) { return Math.PI * radius * radius; }
    static double area(double width, double height) { return width * height; }

    static double area(double a, double b, double c) {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    static int largest(int first, int... rest) {
        int best = first;
        for (int n : rest) best = Math.max(best, n);
        return best;
    }

    public static void main(String[] args) {
        System.out.printf("circle %.2f, rectangle %.2f, triangle %.2f%n", area(3), area(3, 4), area(3, 4, 5));
        System.out.println(largest(8) + " " + largest(8, 31, 12));
    }
}
