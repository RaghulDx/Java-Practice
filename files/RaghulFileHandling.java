package files;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

/** File, FileReader/Writer, BufferedReader/Writer and FileDescriptor. */
public class RaghulFileHandling {
    public static void main(String[] args) throws IOException {
        Path folder = Files.createTempDirectory("raghul");
        File file = folder.resolve("scores.csv").toFile();

        try (BufferedWriter out = new BufferedWriter(new FileWriter(file))) {
            out.write("asha,72");
            out.newLine();
            out.write("vikram,88");
            out.newLine();
        }
        try (Writer out = new FileWriter(file, true)) { // append
            out.write("nila,91\n");
        }

        int total = 0, lines = 0;
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            for (String line; (line = in.readLine()) != null; lines++) total += Integer.parseInt(line.split(",")[1]);
        }
        System.out.println(file.getName() + ": " + file.length() + " bytes, " + lines + " lines, average " + (double) total / lines);

        try (FileOutputStream out = new FileOutputStream(file, true)) {
            FileDescriptor descriptor = out.getFD();
            descriptor.sync(); // force data to disk
            System.out.println("descriptor valid: " + descriptor.valid());
        }
        System.out.println("deleted: " + (file.delete() && folder.toFile().delete()));
    }
}
