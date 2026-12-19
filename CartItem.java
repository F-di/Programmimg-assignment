import java.math.BigDecimal;

public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        setQuantity(quantity);
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0 || quantity > product.getStock()) {
            throw new IllegalArgumentException("Invalid quantity.");
        }

        this.quantity = quantity;
    }

    public BigDecimal total() {
        return product.getPrice()
                .multiply(BigDecimal.valueOf(quantity));
    }
}