import java.util.Scanner;
import java.math.BigInteger;

class Dzham2_4 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            System.out.println("Число не натуральне!");
            return;
        }
        int n = in.nextInt();
        if (n < 0) {
            System.out.println("Число не натуральне!");
            return;
        }
        System.out.println("Цикл: " + iterative(n));
        System.out.println("Рекурсія: " + recursive(n));
    }

    static BigInteger iterative(int n) {
        BigInteger product = BigInteger.ONE;
        while (n > 1) {
            product = product.multiply(BigInteger.valueOf(n--));
        }
        return product;
    }

    static BigInteger recursive(int n) {
        return range(2, n);
    }

    static BigInteger range(int from, int to) {
        if (from > to) {
            return BigInteger.ONE;
        }
        if (from == to) {
            return BigInteger.valueOf(from);
        }
        int middle = from + (to - from) / 2;
        return range(from, middle).multiply(range(middle + 1, to));
    }
}
