package dzham.console;

import dzham.flowers.DzhamBouquet410;
import java.util.Scanner;

class Dzham4_10 {
    public static void main(String[] args) {
        DzhamBouquet410 bouquet = new DzhamBouquet410(20);
        System.out.println("Букет із пакуванням: " + bouquet.price() + " грн");
        System.out.println("За свіжістю:");
        bouquet.showByFreshness();
        System.out.println("Введіть межі довжини стебла або завершіть введення.");
        Scanner input = new Scanner(System.in);
        if (input.hasNextInt()) {
            int from = input.nextInt();
            int to = input.nextInt();
            System.out.println("У заданому діапазоні:");
            bouquet.showByLength(from, to);
        }
    }
}
