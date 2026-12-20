import java.math.BigDecimal;

public class AdminPanel {
    private final InputReader input;
    private final Inventory inventory;
    private final ShoppingCart cart;

    public AdminPanel(InputReader input,
                      Inventory inventory,
                      ShoppingCart cart) {

        this.input = input;
        this.inventory = inventory;
        this.cart = cart;
    }

    public void open() {
        while (true) {
            String password = input.line(
                    "Enter admin password (0 to cancel): "
            );

            if (password.equals("0")) {
                return;
            }

            if (password.equals("admin123")) {
                break;
            }

            System.out.println("Incorrect password. Try again.");
        }

        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. View inventory");
            System.out.println("2. Add product");
            System.out.println("3. Add stock");
            System.out.println("4. Set stock");
            System.out.println("5. Update price");
            System.out.println("6. Remove product");
            System.out.println("7. Return to main menu");

            int choice = input.number("Choose: ", 1, 7);

            switch (choice) {
                case 1:
                    inventory.display();
                    break;

                case 2:
                    addProduct();
                    break;

                case 3:
                    addStock();
                    break;

                case 4:
                    setStock();
                    break;

                case 5:
                    updatePrice();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    return;
            }

            cart.reconcile(inventory);
        }
    }

    private void addProduct() {
        int id;

        while (true) {
            id = input.number(
                    "Enter new product ID: ",
                    1, Integer.MAX_VALUE
            );

            if (inventory.find(id) == null) {
                break;
            }

            System.out.println("ID already exists. Try again.");
        }

        String name = input.required("Enter product name: ");
        String category = input.required("Enter category: ");
        BigDecimal price = input.price("Enter price: ");

        int stock = input.number(
                "Enter opening stock: ",
                0, Integer.MAX_VALUE
        );

        Product product = new Product(
                id, name, category, price, stock
        );

        inventory.add(product);

        System.out.println("Product added successfully.");
    }

    private void addStock() {
        inventory.display();

        Product product = inventory.select(input);

        if (product == null) {
            return;
        }

        int limit = Integer.MAX_VALUE - product.getStock();

        if (limit == 0) {
            System.out.println("Stock is already at the maximum.");
            return;
        }

        int amount = input.number("Units to add: ", 1, limit);

        product.setStock(product.getStock() + amount);

        System.out.println(product.getName() + " stock: " + product.getStock());
    }

    private void setStock() {
        inventory.display();

        Product product = inventory.select(input);

        if (product == null) {
            return;
        }

        int stock = input.number(
                "Enter new stock: ",
                0, Integer.MAX_VALUE
        );

        product.setStock(stock);

        System.out.println(product.getName() + " stock: " + product.getStock());
    }

    private void updatePrice() {
        inventory.display();

        Product product = inventory.select(input);

        if (product == null) {
            return;
        }

        BigDecimal price = input.price("Enter new price: ");

        product.setPrice(price);

        System.out.println("Price updated successfully.");
    }

    private void removeProduct() {
        inventory.display();

        Product product = inventory.select(input);

        if (product == null) {
            return;
        }

        if (input.yesNo("Remove product (Y/N): ")) {
            inventory.remove(product.getId());

            System.out.println("Product removed successfully.");
        } else {
            System.out.println("Removal cancelled.");
        }
    }
}