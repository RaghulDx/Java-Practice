package regex;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Pattern, Matcher, character classes, quantifiers, groups. */
public class RaghulRegex {
    private static final Pattern LOG = Pattern.compile("(?<time>\\d{2}:\\d{2}) (?<level>[A-Z]+) (?<message>.+)");

    public static void main(String[] args) {
        for (String line : List.of("09:15 INFO Server started", "09:20 ERROR Disk full", "broken line")) {
            Matcher m = LOG.matcher(line);
            System.out.println(m.matches() ? m.group("level") + " at " + m.group("time") + ": " + m.group("message") : "skipped: " + line);
        }

        Matcher tags = Pattern.compile("#\\w+").matcher("Learning #java and #regex today");
        while (tags.find()) System.out.println(tags.group() + " at " + tags.start());

        System.out.println("greedy:    " + "<b>one</b>".replaceFirst("<.+>", "_"));
        System.out.println("reluctant: " + "<b>one</b>".replaceFirst("<.+?>", "_"));
        System.out.println("register number valid: " + "24BCT0000".matches("\\d{2}[A-Z]{3}\\d{4}"));
        System.out.println("2026-12-26".replaceAll("(\\d+)-(\\d+)-(\\d+)", "$3/$2/$1"));
    }
}
