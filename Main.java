public class Main {
    public static void main(String[] args) {
        InputReader input = new InputReader();

        Inventory inventory = new Inventory();
        inventory.loadDefaults();

        ShoppingCart cart = new ShoppingCart();
        AdminPanel admin = new AdminPanel(input, inventory, cart);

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

                switch (choice) {
                    case 1:
                        inventory.display();
                        break;

                    case 2:
                        cart.addFromMenu(input, inventory);
                        break;

                    case 3:
                        cart.display();
                        break;

                    case 4:
                        cart.updateFromMenu(input);
                        break;

                    case 5:
                        cart.checkout(input, inventory);
                        break;

                    case 6:
                        admin.open();
                        break;

                    case 7:
                        System.out.println("Thank you for shopping!");
                        return;
                }
            }
        } catch (IllegalStateException e) {
            System.out.println("\nInput ended. Closing the store.");
        }
    }
}