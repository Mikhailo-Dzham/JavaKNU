import java.util.Locale;
import java.util.Scanner;

class Dzham1_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();

        printDigits(a);
        printDigits(b);
        long sum = (long) a + b;
        if (a == 0 || b == 0 || sum == 0) {
            System.out.println("Середнє гармонічне не визначене.");
        } else {
            double mean = 2.0 * a * b / sum;
            System.out.printf(Locale.ROOT, "Середнє гармонічне: %.2f%n", mean);
        }
    }

    static void printDigits(int number) {
        long magnitude = Math.abs((long) number);
        int usingString = Long.toString(magnitude).length();
        int usingLog = magnitude == 0 ? 1 : (int) Math.log10(magnitude) + 1;
        System.out.printf("%d: рядок — %d, логарифм — %d%n", number, usingString, usingLog);
    }
}
