import java.util.Scanner;
import java.util.regex.Pattern;

class Dzham5_7 {
    public static void main(String[] args) throws Exception {
        String text = new Scanner(System.in).nextLine();
        String pattern = "(?U)\\b(small|large)\\b";
        var matcher = Pattern.compile(pattern).matcher(text);
        StringBuilder updated = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(updated, "very " + matcher.group());
        }
        matcher.appendTail(updated);
        System.out.println(updated);
    }

}
