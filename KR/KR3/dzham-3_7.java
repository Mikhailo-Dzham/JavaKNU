import java.util.Scanner;

class Dzham3_7 {
    public static void main(String[] args) throws Exception {
        int lines = 0;
        long symbols = 0;
        long words = 0;
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String line = input.nextLine();
            lines++;
            boolean inWord = false;
            for (int c : line.codePoints().toArray()) {
                symbols++;
                boolean letter = !Character.isWhitespace(c);
                if (letter && !inWord) {
                    words++;
                }
                inWord = letter;
            }
        }
        System.out.printf("Символів: %d%nСлів: %d%nРядків: %d%n", symbols, words, lines);
    }

}
