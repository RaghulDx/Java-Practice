package basics;

public class RaghulOperators {
    static boolean check(String label, boolean result) {
        System.out.println("  evaluated " + label);
        return result;
    }

    public static void main(String[] args) {
        int seconds = 9_875;
        System.out.printf("%d s = %dh %dm %ds%n", seconds, seconds / 3600, seconds % 3600 / 60, seconds % 60);

        System.out.println("&& stops early:");
        System.out.println(check("left", false) && check("right", true));

        int READ = 1, WRITE = 2, RUN = 4;
        int permission = READ | RUN;
        System.out.println("can write? " + ((permission & WRITE) != 0));
        permission ^= WRITE;
        System.out.println("after toggle? " + ((permission & WRITE) != 0));

        System.out.println("-16 >> 2 = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28));
        int n = 5;
        int before = n++;
        int after = ++n;
        System.out.println("n++ gave " + before + ", ++n gave " + after);
    }
}
