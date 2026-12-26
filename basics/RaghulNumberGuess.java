package basics;

import java.util.Random;
import java.util.Scanner;

/** Mini project: guess the number with warmer/colder hints. */
public class RaghulNumberGuess {
    public static void main(String[] args) {
        int secret = new Random().nextInt(1, 101);
        int previousGap = -1;
        Scanner in = new Scanner(System.in);

        for (int turnsLeft = 7; turnsLeft > 0; turnsLeft--) {
            System.out.print("Guess 1-100 (" + turnsLeft + " left): ");
            if (!in.hasNextInt()) break;
            int gap = Math.abs(secret - in.nextInt());
            if (gap == 0) {
                System.out.println("Correct!");
                return;
            }
            if (previousGap < 0) System.out.println(gap <= 10 ? "Hot start" : "Cold start");
            else System.out.println(gap < previousGap ? "Warmer" : gap > previousGap ? "Colder" : "Same distance");
            previousGap = gap;
        }
        System.out.println("The number was " + secret);
    }
}
