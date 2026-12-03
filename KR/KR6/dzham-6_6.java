import java.nio.file.*;
import java.io.*;

class Dzham6_6 {
    public static void main(String[] args) throws Exception {
        convert(Path.of("input01.txt"), Path.of("output-6_6.txt"));
    }

    static void convert(Path source, Path target) throws IOException {
        StringBuilder result = new StringBuilder();
        for (char c : Files.readString(source).toCharArray()) {
            switch (c) {
                case '0' -> result.append('1');
                case '1' -> result.append('0');
                default -> result.append(c);
            }
        }
        Files.writeString(target, result);
    }
}
