import java.util.Scanner;
import java.util.regex.Pattern;

class Dzham5_8 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println(add(input.nextLine(), input.nextLine()));
    }

    static int add(String a, String b) {
        return Math.addExact(parse(a), parse(b));
    }

    static int parse(String text) {
        int sum = 0;
        int value = 0;
        for (char c : text.toCharArray()) {
            if (c >= '0' && c <= '9') {
                value = Math.addExact(Math.multiplyExact(value, 10), c - '0');
            } else {
                sum = Math.addExact(sum, value);
                value = 0;
            }
        }
        return Math.addExact(sum, value);
    }
}
