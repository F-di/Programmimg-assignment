public class Main {
    public static void main(String[] args) {
        InputReader input = new InputReader();

        Inventory inventory = new Inventory();
        inventory.loadDefaults();

        ShoppingCart cart = new ShoppingCart();
        AdminPanel admin = new AdminPanel(input, inventory, cart);

        // Each menu selection triggers its registered action.
        Runnable[] actions = {
            inventory::display,
            () -> cart.addFromMenu(input, inventory),
            () -> cart.viewFromMenu(input, inventory),
            () -> cart.updateFromMenu(input),
            () -> cart.checkout(input, inventory),
            admin::open
        };

        try {
            while (true) {
                System.out.println("\n===== STUDENT STORE =====");
                System.out.println("1. View products");
                System.out.println("2. Add to cart");
                System.out.println("3. View cart");
                System.out.println("4. Update cart");
                System.out.println("5. Checkout");
                System.out.println("6. Admin panel");
                System.out.println("7. Exit");

                int choice = input.number("Choose an option: ", 1, 7);

                if (choice == 7) {
                    System.out.println("Thank you for shopping!");
                    return;
                }

                actions[choice - 1].run();
            }
        } catch (IllegalStateException e) {
            System.out.println("\nInput ended. Closing the store.");
        }
    }
}