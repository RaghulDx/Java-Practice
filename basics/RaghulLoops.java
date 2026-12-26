package basics;

public class RaghulLoops {
    public static void main(String[] args) {
        System.out.println("Diamond:");
        int size = 4;
        for (int row = -size + 1; row < size; row++) {
            int gap = Math.abs(row);
            System.out.println(" ".repeat(gap) + "* ".repeat(size - gap));
        }

        int number = 27, steps = 0;
        while (number != 1) {
            number = number % 2 == 0 ? number / 2 : 3 * number + 1;
            steps++;
        }
        System.out.println("27 reaches 1 in " + steps + " Collatz steps");

        int left = 90210, digits = 0;
        do {
            digits++;
            left /= 10;
        } while (left > 0);
        System.out.println("90210 has " + digits + " digits");
    }
}
