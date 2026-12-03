import java.util.Scanner;

class Dzham1_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x = Double.parseDouble(input.next().replace(',', '.'));
        System.out.println("1: " + first(x));
        System.out.println("2: " + second(x));
        System.out.println("3: " + third(x));
        System.out.println("4: " + fourth(x));
        System.out.println("5: " + second(2 * x));
        System.out.println("6: " + sixth(x));
    }

    static double first(double x) {
        double value = x * x + 1;
        return value * value;
    }

    static double second(double x) {
        return x * (x + 1) * (x * x + 1) + 1;
    }

    static double third(double x) {
        double value = x + 1;
        double square = value * value;
        return square * square * value;
    }

    static double fourth(double x) {
        double cube = x * x * x;
        return cube * (cube * cube + 1) + 1;
    }

    static double sixth(double x) {
        double square = x * x;
        return x * (square * (square + 1) + 1);
    }
}
