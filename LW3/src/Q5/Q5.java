
package Q5;

import java.util.Scanner;
import java.util.ArrayList;

public class Q5 {
    static class OrderItem {
        String name;
        double price;
        int quantity;

        OrderItem(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double getSubtotal() {
            return price * quantity;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<OrderItem> orders = new ArrayList<>();

        String[][] entrees = {{"1", "Tofu Burger", "3.49"}, {"2", "Cajun Chicken", "4.59"},
                {"3", "Buffalo Wings", "3.99"}, {"4", "Rainbow Fillet", "2.99"}};
        String[][] sides = {{"1", "Rice Cracker", "0.79"}, {"2", "No-Salt Fries", "0.69"},
                {"3", "Zucchini", "1.09"}, {"4", "Brown Rice", "0.59"}};
        String[][] drinks = {{"1", "Cafe Mocha", "1.99"}, {"2", "Cafe Latte", "1.90"},
                {"3", "Espresso", "2.49"}, {"4", "Oolong Tea", "0.99"}};

        while (true) {
            System.out.println("\n=== MENU CATEGORIES ===");
            System.out.println("1. Entree");
            System.out.println("2. Side Dish");
            System.out.println("3. Drink");
            System.out.println("4. Exit and Print Order");
            System.out.print("Choose a category: ");
            int choice = scanner.nextInt();

            if (choice == 4) break;

            String[][] selectedMenu = null;
            String categoryName = "";

            switch (choice) {
                case 1:
                    selectedMenu = entrees;
                    categoryName = "Entree";
                    break;
                case 2:
                    selectedMenu = sides;
                    categoryName = "Side Dish";
                    break;
                case 3:
                    selectedMenu = drinks;
                    categoryName = "Drink";
                    break;
                default:
                    System.out.println("Invalid choice");
                    continue;
            }

            System.out.println("\n--- " + categoryName + " ---");
            for (String[] item : selectedMenu) {
                System.out.println(item[0] + ". " + item[1] + " - $" + item[2]);
            }

            System.out.print("Enter item ID to order: ");
            String id = scanner.next();
            System.out.print("Enter quantity: ");
            int qty = scanner.nextInt();

            for (String[] item : selectedMenu) {
                if (item[0].equals(id)) {
                    orders.add(new OrderItem(item[1], Double.parseDouble(item[2]), qty));
                    System.out.println("Added " + qty + " x " + item[1]);
                    break;
                }
            }
        }

        System.out.println("\n=== ORDER SUMMARY ===");
        double total = 0;
        for (OrderItem item : orders) {
            double subtotal = item.getSubtotal();
            System.out.printf("%s x%d - $%.2f each = $%.2f%n", item.name, item.quantity, item.price, subtotal);
            total += subtotal;
        }
        System.out.printf("GRAND TOTAL: $%.2f%n", total);
        scanner.close();
    }
}