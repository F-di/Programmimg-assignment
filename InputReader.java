import java.util.Scanner;
import java.math.BigDecimal;

public class InputReader {
    private final Scanner scanner = new Scanner(System.in);

    public String line(String prompt) {
        System.out.print(prompt);

        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input ended.");
        }

        return scanner.nextLine().trim();
    }

    public String required(String prompt) {
        while (true) {
            String value = line(prompt);

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    public int number(String prompt, int min, int max) {
        while (true) {
            String value = line(prompt);

            try {
                int number = Integer.parseInt(value);

                if (number >= min && number <= max) {
                    return number;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
                continue;
            }

            System.out.println(
                    "Enter a number between " + min + " and " + max + "."
            );
        }
    }

    public BigDecimal price(String prompt) {
        while (true) {
            String value = line(prompt);

            if (value.matches("[0-9]{1,9}([.][0-9]{1,2})?")) {
                BigDecimal price = new BigDecimal(value);

                if (price.signum() > 0) {
                    return price.setScale(2);
                }
            }

            System.out.println(
                    "Enter a positive price with up to two decimal places."
            );
        }
    }

    public boolean yesNo(String prompt) {
        while (true) {
            String answer = line(prompt);

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}