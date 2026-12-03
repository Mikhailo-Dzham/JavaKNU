import java.util.Scanner;

class Dzham2_3 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        if (n < 1 || k < 0 || k > n) {
            return;
        }
        System.out.println("Перестановки:");
        printPermutations(new int[n], 0);
        System.out.println("Комбінації:");
        combinations(new int[k], 0, 1, n);
    }
    static void printPermutations(int[] order, int depth) {
        if (depth == order.length) {
            print(order);
            return;
        }
        for (int n = 1; n <= order.length; n++) {
            boolean used = false;
            for (int j = 0; j < depth; j++) {
                used |= order[j] == n;
            }
            if (!used) {
                order[depth] = n;
                printPermutations(order, depth + 1);
            }
        }
    }

    static void combinations(int[] values, int depth, int start, int n) {
        if (depth == values.length) {
            print(values);
            return;
        }
        for (int value = start; value <= n - values.length + depth + 1; value++) {
            values[depth] = value;
            combinations(values, depth + 1, value + 1, n);
        }
    }

    static void print(int[] values) {
        StringBuilder line = new StringBuilder();
        for (int value : values) {
            if (line.length() > 0) {
                line.append(' ');
            }
            line.append(value);
        }
        System.out.println(line);
    }
}
