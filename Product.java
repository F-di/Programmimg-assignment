import java.math.BigDecimal;
import java.math.RoundingMode;

public class Product {
    private final int id;
    private final String name;
    private final String category;
    private BigDecimal price;
    private int stock;

    public Product(int id, String name, String category,
                   BigDecimal price, int stock) {

        if (id <= 0 || name == null || name.trim().isEmpty()
                || category == null || category.trim().isEmpty()
                || price == null || price.signum() <= 0
                || stock < 0) {
            throw new IllegalArgumentException("Invalid product.");
        }

        this.id = id;
        this.name = name;
        this.category = category;
        setPrice(price);
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Invalid price.");
        }

        BigDecimal rounded = price.setScale(2, RoundingMode.HALF_UP);

        if (rounded.signum() <= 0) {
            throw new IllegalArgumentException("Price is too small.");
        }

        this.price = rounded;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }

        this.stock = stock;
    }

    public void display() {
        System.out.printf(
                "%-5d %-22s %-15s Rs. %-12s %d%n",
                id, name, category, price.toPlainString(), stock
        );
    }
}