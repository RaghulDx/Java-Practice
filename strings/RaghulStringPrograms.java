package strings;

import java.util.Map;
import java.util.TreeMap;

public class RaghulStringPrograms {
    static boolean isPalindrome(String text) {
        String clean = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        for (int i = 0, j = clean.length() - 1; i < j; i++, j--)
            if (clean.charAt(i) != clean.charAt(j)) return false;
        return true;
    }

    static Map<Character, Integer> frequency(String text) {
        Map<Character, Integer> counts = new TreeMap<>();
        for (char ch : text.toCharArray()) counts.merge(ch, 1, Integer::sum);
        return counts;
    }

    static String compress(String text) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); ) {
            int end = i;
            while (end < text.length() && text.charAt(end) == text.charAt(i)) end++;
            out.append(text.charAt(i));
            if (end - i > 1) out.append(end - i);
            i = end;
        }
        return out.toString();
    }

    public static void main(String[] args) {
        System.out.println("Never odd or even: " + isPalindrome("Never odd or even"));
        System.out.println("listen/silent anagram: " + frequency("listen").equals(frequency("silent")));
        System.out.println(frequency("raghulraj"));
        System.out.println(compress("aaabccdddd"));
    }
}
