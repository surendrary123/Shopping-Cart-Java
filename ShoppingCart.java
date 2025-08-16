import java.text.NumberFormat;
import java.util.*;

class Item {
    String name;
    double price;

    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Cart {
    List<Item> items = new ArrayList<>();
    NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN")); // ₹ formatting

    void addItem(Item item) {
        items.add(item);
        System.out.println(item.name + " added to cart. Price: " + formatter.format(item.price));
    }

    void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        double total = 0;
        System.out.println("\n--- Your Cart ---");
        for (Item item : items) {
            System.out.println(item.name + " - " + formatter.format(item.price));
            total += item.price;
        }
        System.out.println("Total Amount: " + formatter.format(total));

        if (total > 2000) {
            double discount = 0.10 * total;
            System.out.println("🎉 You are eligible for a discount of " + formatter.format(discount) + "!");
        } else {
            System.out.println("💡 Add items worth " + formatter.format(2000 - total) + " more to get 10% OFF!");
        }
    }

    void checkout() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty. Nothing to checkout!");
            return;
        }
        double total = 0;
        for (Item item : items) {
            total += item.price;
        }
        double discount = (total > 2000) ? 0.10 * total : 0; // 10% discount for orders above 2000
        double finalAmount = total - discount;

        System.out.println("\n--- Checkout ---");
        System.out.println("Total: " + formatter.format(total));
        System.out.println("Discount: " + formatter.format(discount));
        System.out.println("Final Amount: " + formatter.format(finalAmount));
        System.out.println("Thank you for shopping with us!");
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();

        Map<Integer, Item> storeItems = new HashMap<>();
        storeItems.put(1, new Item("Shirt", 1200));
        storeItems.put(2, new Item("Jeans", 1800));
        storeItems.put(3, new Item("Shoes", 2500));
        storeItems.put(4, new Item("Cap", 500));
        storeItems.put(5, new Item("Watch", 3500));
        storeItems.put(6, new Item("Sunglasses", 1500));
        storeItems.put(7, new Item("Backpack", 2200));
        storeItems.put(8, new Item("Wallet", 800));
        storeItems.put(9, new Item("Jacket", 4000));
        storeItems.put(10, new Item("Belt", 700));

        while (true) {
            System.out.println("\n--- Shopping Menu ---");
            System.out.println("1. View Items");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.println("💡 Offer: Get 10% OFF on orders above ₹2000!");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Items:");
                    for (Map.Entry<Integer, Item> entry : storeItems.entrySet()) {
                        System.out.println(entry.getKey() + ". " + entry.getValue().name + " - " +
                                cart.formatter.format(entry.getValue().price));
                    }
                    break;

                case 2:
                    System.out.print("Enter item number to add: ");
                    int itemNo = sc.nextInt();
                    if (storeItems.containsKey(itemNo)) {
                        cart.addItem(storeItems.get(itemNo));
                    } else {
                        System.out.println("Invalid item number!");
                    }
                    break;

                case 3:
                    cart.viewCart();
                    break;

                case 4:
                    cart.checkout();
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
