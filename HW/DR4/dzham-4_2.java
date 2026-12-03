import java.util.Objects;
import java.util.function.Predicate;

class Dzham4_2 {
    public static void main(String[] args) {
        Product[] products = {
            new Product(1, "Молоко", "100000000001", "Левада", 49.50, 7, 12),
            new Product(2, "Молоко", "100000000002", "Луг", 67.00, 14, 8),
            new Product(3, "Сир", "100000000003", "Левада", 105.00, 45, 5),
            new Product(4, "Йогурт", "100000000004", "Луг", 42.00, 21, 18)
        };

        String name = args.length > 0 ? args[0] : "Молоко";
        double price = args.length > 1 ? Double.parseDouble(args[1]) : 60;
        int days = args.length > 2 ? Integer.parseInt(args[2]) : 14;
        Catalog catalog = new Catalog(products);
        catalog.show("а) Заданого найменування", product -> product.getName().equalsIgnoreCase(name));
        catalog.show("б) Заданого найменування в межах ціни",
                product -> product.getName().equalsIgnoreCase(name) && product.getPrice() <= price);
        catalog.show("в) Термін зберігання довший за заданий", product -> product.getStorageDays() > days);
    }

    static class Catalog {
        private final Product[] products;

        Catalog(Product[] products) {
            this.products = products.clone();
        }

        void show(String title, Predicate<Product> condition) {
            System.out.println(title);
            boolean found = false;
            for (Product product : products) {
                if (condition.test(product)) {
                    System.out.println(product);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Немає.");
            }
        }
    }

    static class Product {
        private int id;
        private String name;
        private String upc;
        private String maker;
        private double price;
        private int storageDays;
        private int quantity;

        Product(int id, String name, String upc, String maker, double price, int storageDays, int quantity) {
            this.id = id;
            this.name = name;
            this.upc = upc;
            this.maker = maker;
            this.price = price;
            this.storageDays = storageDays;
            this.quantity = quantity;
        }

        Product(int id, String name, String upc, String maker) {
            this(id, name, upc, maker, 0, 0, 0);
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getUpc() { return upc; }
        public void setUpc(String upc) { this.upc = upc; }

        public String getMaker() { return maker; }
        public void setMaker(String maker) { this.maker = maker; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public int getStorageDays() { return storageDays; }
        public void setStorageDays(int storageDays) { this.storageDays = storageDays; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        @Override
        public boolean equals(Object object) {
            return object instanceof Product product &&
                    id == product.id && Objects.equals(name, product.name) &&
                    Objects.equals(upc, product.upc) && Objects.equals(maker, product.maker) &&
                    Double.compare(price, product.price) == 0 &&
                    storageDays == product.storageDays && quantity == product.quantity;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name, upc, maker, price, storageDays, quantity);
        }

        @Override
        public String toString() {
            return id + ". " + name + ", UPC " + upc + ", " + maker +
                    ", " + price + " грн, " + storageDays + " днів, " + quantity + " шт.";
        }
    }
}
