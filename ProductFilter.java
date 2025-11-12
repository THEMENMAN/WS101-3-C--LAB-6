import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductFilter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 750.00));
        products.add(new Product("Mouse", 25.00));
        products.add(new Product("Keyboard", 45.00));
        products.add(new Product("Monitor", 120.00));
        products.add(new Product("Headset", 80.00));

        System.out.print("Enter minimum price to filter: ");
        double minPrice = scanner.nextDouble();

        long count = products.stream()
                .filter(p -> p.price > minPrice)
                .count();

        System.out.println("Number of products with price greater than " + minPrice + ": " + count);

        scanner.close();
    }
}
