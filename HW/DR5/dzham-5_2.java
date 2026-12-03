import java.util.regex.Pattern;

class Dzham5_2 {
    public static void main(String[] args) {
        String word = args.length == 0 ? "java" : args[0];
        String text = "Я вивчаю Java. Слово JavaScript має довшу назву.";
        if (args.length > 1) {
            text = String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length));
        }

        String expression = "(?<![\\p{L}\\p{M}\\p{N}_])" + Pattern.quote(word) +
                "(?![\\p{L}\\p{M}\\p{N}_])";
        boolean exact = !word.isBlank() && Pattern.compile(expression).matcher(text).find();
        boolean ignoreCase = !word.isBlank() && Pattern.compile(expression,
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE).matcher(text).find();
        System.out.println("З урахуванням регістру: " + (exact ? "так" : "ні"));
        System.out.println("Без урахування регістру: " + (ignoreCase ? "так" : "ні"));
    }
}
