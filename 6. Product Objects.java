import java.util.*;
import java.util.stream.Collectors;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductStreamExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Phone", 35000.00));
        products.add(new Product("Charger", 850.00));
        products.add(new Product("Laptop", 65000.00));
        products.add(new Product("Smartwatch", 7500.00));
        products.add(new Product("Tablet", 22000.00));

        System.out.print("Enter minimum price to filter: ");
        double minPrice = scanner.nextDouble();

        List<Product> expensive = products.stream()
                .filter(p -> p.price > minPrice)
                .collect(Collectors.toList());

        System.out.println("\nProducts priced above " + minPrice + ":");
        expensive.forEach(p -> System.out.println(p.name + " - ₱" + p.price));

        System.out.println("\nTotal expensive products: " + expensive.size());
        scanner.close();
    }
}
