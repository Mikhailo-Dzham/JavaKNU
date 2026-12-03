import java.math.BigInteger;
import java.util.Scanner;

class Dzham2_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть ціле додатне число і байт (0–255 або 0b...).");
        BigInteger number = input.nextBigInteger();
        String token = input.next();
        String pattern;

        if (token.matches("0[bB][01]{1,8}")) {
            pattern = token.substring(2);
        } else if (token.matches("[0-9]{1,3}") && Integer.parseInt(token) <= 255) {
            pattern = Integer.toBinaryString(Integer.parseInt(token));
        } else {
            System.out.println("Некоректний байт.");
            return;
        }

        if (number.signum() <= 0) {
            System.out.println("Число має бути додатним.");
            return;
        }

        String bits = number.toString(2);
        int count = 0;
        for (int i = 0; i <= bits.length() - pattern.length(); i++) {
            if (bits.startsWith(pattern, i)) {
                count++;
            }
        }
        System.out.println("Кількість входжень: " + count);
    }
}
