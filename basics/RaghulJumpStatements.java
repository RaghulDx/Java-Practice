package basics;

public class RaghulJumpStatements {
    public static void main(String[] args) {
        // First pair of different numbers whose product is a perfect square above 100.
        search:
        for (int a = 2; ; a++) {
            for (int b = 2; b < a; b++) {
                int product = a * b;
                if (product <= 100) continue;
                int root = (int) Math.sqrt(product);
                if (root * root == product) {
                    System.out.println(a + " x " + b + " = " + root + " squared");
                    break search;
                }
            }
        }
    }
}
