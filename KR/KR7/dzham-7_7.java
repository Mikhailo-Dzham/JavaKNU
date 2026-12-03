import java.nio.file.*;
import java.util.*;

class Dzham7_7 {
    public static void main(String[] args) throws Exception {
        ArrayList<String> lines = new ArrayList<>();
        try (var reader = Files.newBufferedReader(Path.of("input01.txt"))) {
            for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                lines.add(line);
            }
        }
        Collections.sort(lines);
        lines.forEach(System.out::println);
    }

}
