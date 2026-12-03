import java.util.*;

class Dzham4_9 {
    public static void main(String[] args) throws Exception {
        Text text = new Text("На березі");
        text.add(sentence("Чути", "море"));
        text.add(sentence("Сонце", "сходить"));
        text.printTitle();
        text.print();
    }

    static Sentence sentence(String... words) {
        Word[] content = Arrays.stream(words).map(Word::new).toArray(Word[]::new);
        return new Sentence(content);
    }

    record Word(String value) {}

    record Sentence(Word... words) {
        String content() {
            StringJoiner line = new StringJoiner(" ");
            for (Word word : words) {
                line.add(word.value());
            }
            return line + ".";
        }
    }

    static class Text {
        private final String title;
        private final List<Sentence> sentences = new ArrayList<>();

        Text(String title) {
            this.title = title;
        }

        void add(Sentence sentence) {
            sentences.add(sentence);
        }

        void printTitle() {
            System.out.println(title);
        }

        void print() {
            for (Sentence sentence : sentences) {
                System.out.println(sentence.content());
            }
        }
    }
}
