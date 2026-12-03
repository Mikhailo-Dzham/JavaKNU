import java.util.StringJoiner;

class Dzham3_6 {
    public static void main(String[] args) throws Exception {
        String[] words = {"Весна", "Літо", "Осінь", "Зима"};
        StringJoiner joined = new StringJoiner(", ");
        for (int j = 0; j < words.length; j++) {
            joined.add(words[j]);
        }
        System.out.println(joined);
        for (int j = 0; j < words.length; j++) {
            System.out.printf("[%d] %s%n", j, words[j]);
        }
    }

}
