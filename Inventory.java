import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Collection;
import java.util.Collections;

public class Inventory {
    private final LinkedHashMap<Integer, Product> products =
            new LinkedHashMap<>();

    public void loadDefaults() {
        add(new Product(
                101, "Wireless Mouse", "Accessories",
                new BigDecimal("1850.00"), 12
        ));

        add(new Product(
                102, "USB-C Cable", "Accessories",
                new BigDecimal("650.00"), 20
        ));

        add(new Product(
                103, "Notebook", "Stationery",
                new BigDecimal("280.00"), 30
        ));

        add(new Product(
                104, "Laptop Stand", "Accessories",
                new BigDecimal("2450.00"), 8
        ));

        add(new Product(
                105, "Water Bottle", "Lifestyle",
                new BigDecimal("950.00"), 15
        ));

        add(new Product(
                106, "Desk Lamp", "Lifestyle",
                new BigDecimal("3200.00"), 6
        ));
    }

    public Product find(int id) {
        return products.get(id);
    }

    public void add(Product product) {
        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException("Duplicate product ID.");
        }

        products.put(product.getId(), product);
    }

    public void remove(int id) {
        products.remove(id);
    }

    public Collection<Product> all() {
        return Collections.unmodifiableCollection(products.values());
    }

    public void display() {
        System.out.println("\n===== INVENTORY =====");

        System.out.printf(
                "%-5s %-22s %-15s %-16s %s%n",
                "ID", "Product", "Category", "Price", "Stock"
        );

        if (products.isEmpty()) {
            System.out.println("No products available.");
        }

        for (Product product : products.values()) {
            product.display();
        }
    }

    public Product select(InputReader input) {
        while (true) {
            int id = input.number(
                    "Enter product ID (0 to cancel): ",
                    0, Integer.MAX_VALUE
            );

            if (id == 0) {
                return null;
            }

            Product product = find(id);

            if (product != null) {
                return product;
            }

            System.out.println("Product not found. Try again.");
        }
    }
}