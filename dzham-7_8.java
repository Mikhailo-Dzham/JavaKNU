import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;

class Dzham7_8 {
    public static void main(String[] args) throws Exception {
        String text = Files.readString(Path.of("input02.txt")).toLowerCase(Locale.ROOT);
        var matcher = Pattern.compile("[\\p{L}\\p{M}\\p{N}]+(?:['’][\\p{L}\\p{M}\\p{N}]+)*").matcher(text);
        Map<String, Integer> counts = new HashMap<>();
        int total = 0;
        while (matcher.find()) {
            String word = matcher.group();
            counts.put(word, counts.getOrDefault(word, 0) + 1);
            total++;
        }
        for (String word : args) {
            int count = counts.getOrDefault(word.toLowerCase(Locale.ROOT), 0);
            double frequency = total == 0 ? 0 : (double) count / total;
            System.out.printf(Locale.ROOT, "%s: %.6f%n", word, frequency);
        }
    }

}
