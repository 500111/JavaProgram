import java.util.Scanner;

public class PizzaOrder {

    static final double TAX_RATE = 0.08;

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to Mike and Diane's Pizza!");

        boolean discount = false;
        String firstName = getFirstName(keyboard);
        if (firstName.equalsIgnoreCase("Mike") || firstName.equalsIgnoreCase("Diane")) {
            discount = true;
        }

        int inches = getPizzaSize(keyboard);
        double cost = getBasePrice(inches);

        String crust = getCrustChoice(keyboard);

        String toppings = "Cheese ";
        int numberOfToppings = getToppings(keyboard, toppings);
        cost += numberOfToppings * 1.25;

        cost = applyDiscount(cost, discount);

        printOrderSummary(inches, crust, toppings);

        printFinalCost(cost);

        keyboard.close();
    }

    public static String getFirstName(Scanner keyboard) {
        System.out.print("Enter your first name: ");
        return keyboard.nextLine();
    }

    public static int getPizzaSize(Scanner keyboard) {
        System.out.println("\nPizza Size (inches)   Cost");
        System.out.println("        10            $10.99");
        System.out.println("        12            $12.99");
        System.out.println("        14            $14.99");
        System.out.println("        16            $16.99");
        System.out.print("Enter size (10, 12, 14, 16): ");
        int size = keyboard.nextInt();
        keyboard.nextLine();
        return size;
    }

    public static double getBasePrice(int inches) {
        switch (inches) {
            case 10: return 10.99;
            case 12: return 12.99;
            case 14: return 14.99;
            case 16: return 16.99;
            default:
                System.out.println("Invalid size, default 12 inch pizza.");
                return 12.99;
        }
    }

    public static String getCrustChoice(Scanner keyboard) {
        System.out.print("\nChoose crust (H)Hand-tossed, (T)Thin, (D)Deep-dish: ");
        char c = keyboard.nextLine().charAt(0);
        switch (c) {
            case 'H': case 'h': return "Hand-tossed";
            case 'T': case 't': return "Thin-crust";
            case 'D': case 'd': return "Deep-dish";
            default:
                System.out.println("Invalid choice, default Hand-tossed.");
                return "Hand-tossed";
        }
    }

    public static int getToppings(Scanner keyboard, String toppings) {
        int count = 0;
        System.out.println("\nAll pizzas come with cheese.");
        System.out.println("Additional toppings $1.25 each (Pepperoni, Sausage, Onion, Mushroom)");

        String[] options = {"Pepperoni", "Sausage", "Onion", "Mushroom"};
        for (String opt : options) {
            System.out.print("Do you want " + opt + "? (Y/N): ");
            char choice = keyboard.nextLine().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                toppings += opt + " ";
                count++;
            }
        }
        return count;
    }

    public static double applyDiscount(double cost, boolean discount) {
        if (discount) {
            System.out.println("\nCongratulations! You get a $2.00 discount.");
            cost -= 2.00;
        }
        return cost;
    }

    public static void printOrderSummary(int inches, String crust, String toppings) {
        System.out.println("\nYour order:");
        System.out.println(inches + " inch pizza");
        System.out.println(crust + " crust");
        System.out.println("Toppings: " + toppings);
    }

    public static void printFinalCost(double cost) {
        double tax = cost * TAX_RATE;
        double total = cost + tax;
        System.out.printf("Subtotal: $%.2f\n", cost);
        System.out.printf("Tax: $%.2f\n", tax);
        System.out.printf("Total: $%.2f\n", total);
        System.out.println("Your order will be ready in 30 minutes.");
    }
}
