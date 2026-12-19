import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final LinkedHashMap<Integer, CartItem> items =
            new LinkedHashMap<>();

    public CartItem find(int id) {
        return items.get(id);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> all() {
        return new ArrayList<>(items.values());
    }

    public void clear() {
        items.clear();
    }

    public void remove(int id) {
        items.remove(id);
    }

    public int available(Product product) {
        CartItem item = find(product.getId());

        return product.getStock()
                - (item == null ? 0 : item.getQuantity());
    }

    public void add(Product product, int quantity) {
        if (quantity <= 0 || quantity > available(product)) {
            throw new IllegalArgumentException("Insufficient stock.");
        }

        CartItem item = find(product.getId());

        if (item == null) {
            items.put(
                    product.getId(),
                    new CartItem(product, quantity)
            );
        } else {
            item.setQuantity(item.getQuantity() + quantity);
        }
    }

    public void setQuantity(int id, int quantity) {
        CartItem item = find(id);

        if (item == null) {
            throw new IllegalArgumentException("Item not in cart.");
        }

        if (quantity == 0) {
            remove(id);
        } else {
            item.setQuantity(quantity);
        }
    }

    public void reconcile(Inventory inventory) {
        for (CartItem item : all()) {
            Product product = item.getProduct();

            if (inventory.find(product.getId()) != product
                    || product.getStock() == 0) {

                remove(product.getId());

                System.out.println(
                        product.getName() + " removed from cart."
                );

            } else if (item.getQuantity() > product.getStock()) {

                item.setQuantity(product.getStock());

                System.out.println(
                        product.getName() + " quantity reduced to "
                                + product.getStock()
                );
            }
        }
    }

    public BigDecimal subtotal() {
        BigDecimal sum = new BigDecimal("0.00");

        for (CartItem item : items.values()) {
            sum = sum.add(item.total());
        }

        return sum;
    }

    public BigDecimal discount() {
        if (subtotal().compareTo(new BigDecimal("5000.00")) >= 0) {
            return subtotal()
                    .multiply(new BigDecimal("0.10"))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        return new BigDecimal("0.00");
    }

    public BigDecimal total() {
        return subtotal().subtract(discount());
    }

    public void display() {
        System.out.println("\n===== YOUR CART =====");

        if (isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        for (CartItem item : items.values()) {
            System.out.printf(
                    "%d. %s x %d - Rs. %s%n",
                    item.getProduct().getId(),
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.total().toPlainString()
            );
        }

        System.out.println("--------------------------");
        System.out.println("Subtotal: Rs. " + subtotal());
        System.out.println("Discount: Rs. " + discount());
        System.out.println("Total: Rs. " + total());
    }

    public void addFromMenu(InputReader input, Inventory inventory) {
        inventory.display();

        Product product = inventory.select(input);

        if (product == null) {
            return;
        }

        int max = available(product);

        if (max <= 0) {
            System.out.println("No more stock available.");
            return;
        }

        int quantity = input.number(
                "Enter quantity (1-" + max + "): ",
                1, max
        );

        add(product, quantity);

        System.out.println("Product added to cart.");
    }

    public void updateFromMenu(InputReader input) {
        if (isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        display();

        CartItem item;

        while (true) {
            int id = input.number(
                    "Enter cart product ID (0 to cancel): ",
                    0, Integer.MAX_VALUE
            );

            if (id == 0) {
                return;
            }

            item = find(id);

            if (item != null) {
                break;
            }

            System.out.println("Product is not in your cart. Try again.");
        }

        int id = item.getProduct().getId();
        int oldQuantity = item.getQuantity();
        int available = available(item.getProduct());

        System.out.println("\n1. Increase quantity");
        System.out.println("2. Decrease quantity");
        System.out.println("3. Set quantity");
        System.out.println("4. Remove product");
        System.out.println("0. Cancel");

        int choice = input.number("Choose: ", 0, 4);

        switch (choice) {
            case 0:
                return;

            case 1:
                if (available <= 0) {
                    System.out.println("No more stock available.");
                    return;
                }

                int increase = input.number(
                        "Increase by: ", 1, available
                );

                setQuantity(id, oldQuantity + increase);
                break;

            case 2:
                int decrease = input.number(
                        "Decrease by: ", 1, oldQuantity
                );

                setQuantity(id, oldQuantity - decrease);
                break;

            case 3:
                int newQuantity = input.number(
                        "New quantity (0 removes): ",
                        0, item.getProduct().getStock()
                );

                setQuantity(id, newQuantity);
                break;

            case 4:
                remove(id);
                break;
        }

        System.out.println("Cart updated.");
    }

    public void checkout(InputReader input, Inventory inventory) {
        if (isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        reconcile(inventory);

        if (isEmpty()) {
            return;
        }

        display();

        if (!input.yesNo("Confirm purchase (Y/N): ")) {
            System.out.println("Checkout cancelled.");
            return;
        }

        for (CartItem item : all()) {
            Product product = item.getProduct();

            product.setStock(
                    product.getStock() - item.getQuantity()
            );
        }

        System.out.println("\n===== RECEIPT =====");

        for (CartItem item : all()) {
            System.out.println(
                    item.getProduct().getName()
                            + " x " + item.getQuantity()
                            + " = Rs. " + item.total()
            );
        }

        System.out.println("Subtotal: Rs. " + subtotal());
        System.out.println("Discount: Rs. " + discount());
        System.out.println("Amount paid: Rs. " + total());

        clear();

        System.out.println("Purchase complete!");
    }
}