import java.util.Scanner;

class Dzham5_6 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        StringBuilder first = new StringBuilder();
        StringBuilder second = new StringBuilder();
        StringBuilder third = new StringBuilder();
        for (int j = 0; j < text.length(); j++) {
            char c = text.charAt(j);
            if (c < '0' || c > '9') {
                first.append(c);
                if (c == '+' || c == '-') {
                    first.append(c);
                }
            }
            if (c != '+' || j + 1 == text.length() || !asciiDigit(text.charAt(j + 1))) {
                second.append(c);
            }
            if (c != 'в' || j == 0 || text.charAt(j - 1) != 'с') {
                third.append(c);
            }
        }
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
        System.out.println(text.replace("ph", "f"));
        System.out.println(text.replaceAll(" {2,}", " "));
    }

    static boolean asciiDigit(char c) {
        return c >= '0' && c <= '9';
    }
}
