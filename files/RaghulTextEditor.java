package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Mini project: line editor. Usage: java files/RaghulTextEditor.java notes.txt */
public class RaghulTextEditor {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length > 0 ? args[0] : "notes.txt");
        List<String> lines = Files.exists(path) ? new ArrayList<>(Files.readAllLines(path)) : new ArrayList<>();
        System.out.println("Commands: add TEXT | del N | find TEXT | show | save | quit");
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String[] parts = in.nextLine().split(" ", 2);
            String rest = parts.length > 1 ? parts[1] : "";
            switch (parts[0]) {
                case "add" -> lines.add(rest);
                case "del" -> {
                    try {
                        lines.remove(Integer.parseInt(rest) - 1);
                    } catch (NumberFormatException | IndexOutOfBoundsException e) {
                        System.out.println("No such line");
                    }
                }
                case "find" -> print(lines, rest);
                case "show" -> print(lines, "");
                case "save" -> {
                    Files.write(path, lines);
                    System.out.println("Saved " + lines.size() + " lines");
                }
                case "quit" -> { return; }
                default -> System.out.println("Unknown command");
            }
        }
    }

    private static void print(List<String> lines, String filter) {
        for (int i = 0; i < lines.size(); i++)
            if (lines.get(i).contains(filter)) System.out.println((i + 1) + ": " + lines.get(i));
    }
}
