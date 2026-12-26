package arrays;

import java.util.Scanner;

/** Mini project: two players enter cell numbers 1-9. */
public class RaghulTicTacToe {
    private static final int[][] LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}
    };

    static boolean wins(char[] cells, char player) {
        for (int[] line : LINES)
            if (cells[line[0]] == player && cells[line[1]] == player && cells[line[2]] == player) return true;
        return false;
    }

    static void show(char[] cells) {
        for (int i = 0; i < 9; i++) System.out.print(cells[i] + (i % 3 == 2 ? "\n" : " | "));
    }

    public static void main(String[] args) {
        char[] cells = "123456789".toCharArray();
        Scanner in = new Scanner(System.in);
        char player = 'X';
        int moves = 0;
        while (moves < 9) {
            show(cells);
            System.out.print(player + " to move: ");
            if (!in.hasNextInt()) return;
            int cell = in.nextInt() - 1;
            if (cell < 0 || cell > 8 || !Character.isDigit(cells[cell])) {
                System.out.println("Not available, try again");
                continue;
            }
            cells[cell] = player;
            moves++;
            if (wins(cells, player)) {
                show(cells);
                System.out.println(player + " wins!");
                return;
            }
            player = player == 'X' ? 'O' : 'X';
        }
        show(cells);
        System.out.println("Draw");
    }
}
