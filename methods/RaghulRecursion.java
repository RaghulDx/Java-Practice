package methods;

public class RaghulRecursion {
    static long power(long base, int exponent) {
        if (exponent == 0) return 1;
        long half = power(base, exponent / 2);
        return exponent % 2 == 0 ? half * half : half * half * base;
    }

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    static void subsets(String letters, int index, String chosen) {
        if (index == letters.length()) {
            System.out.print("{" + chosen + "} ");
            return;
        }
        subsets(letters, index + 1, chosen);
        subsets(letters, index + 1, chosen + letters.charAt(index));
    }

    public static void main(String[] args) {
        System.out.println("3^13 = " + power(3, 13));
        System.out.println("gcd(252, 198) = " + gcd(252, 198));
        subsets("RDX", 0, "");
        System.out.println();
    }
}
