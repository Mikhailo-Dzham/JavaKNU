import java.util.Arrays;
import java.util.Scanner;

class Dzham3_8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть n і елементи матриці.");
        int n = input.nextInt();
        if (n < 1) {
            return;
        }

        int[][] matrix = new int[n][n];
        for (int[] row : matrix) {
            for (int j = 0; j < n; j++) {
                row[j] = input.nextInt();
            }
        }

        System.out.println("Упорядковані рядки:");
        for (int[] row : matrix) {
            int[] sorted = row.clone();
            Arrays.sort(sorted);
            System.out.println(Arrays.toString(sorted));
        }

        int[] column = new int[n];
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) {
                column[i] = matrix[i][j];
            }
            Arrays.sort(column);
            for (int i = 0; i < n; i++) {
                matrix[i][j] = column[i];
            }
        }

        System.out.println("Упорядковані стовпці:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
