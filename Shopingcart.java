import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class Shopingcart {
    static Scanner sc = new Scanner(System.in);
    static List<Product> products = new ArrayList<>();
    static Map<Product, Integer> cart = new HashMap<>();
    static int productCounter = 5;

    public static void main(String[] args) {
        
        products.add(new Product(1, "💻 Laptop", 50000));
        products.add(new Product(2, "📱 Phone", 20000));
        products.add(new Product(3, "🎧 Headphones", 2000));
        products.add(new Product(4, "⌚ Smartwatch", 8000));

        System.out.println(ConsoleColors.PURPLE + "✨ Welcome to JavaShop 🛍️" + ConsoleColors.RESET);

        while (true) {
            System.out.println("\n" + ConsoleColors.CYAN + "===== Select Role =====" + ConsoleColors.RESET);
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print(ConsoleColors.YELLOW + "👉 Enter choice: " + ConsoleColors.RESET);

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> adminMenu();
                case 2 -> userMenu();
                case 3 -> {
                    System.out.println(ConsoleColors.GREEN + "🙏 Thank you for visiting JavaShop!" + ConsoleColors.RESET);
                    return;
                }
                default -> System.out.println(ConsoleColors.RED + "❌ Invalid choice!" + ConsoleColors.RESET);
            }
        }
    }

    
    static void adminMenu() {
        while (true) {
            System.out.println("\n" + ConsoleColors.BLUE + "--- Admin Panel ---" + ConsoleColors.RESET);
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Back");
            System.out.print("👉 Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> viewProducts();
                case 2 -> addProduct();
                case 3 -> removeProduct();
                case 4 -> { return; }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }

    static void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter product price: ");
        double price = sc.nextDouble();
        products.add(new Product(productCounter++, name, price));
        System.out.println(ConsoleColors.GREEN + "✅ Product added successfully." + ConsoleColors.RESET);
    }

    static void removeProduct() {
        viewProducts();
        System.out.print("Enter product ID to remove: ");
        int id = sc.nextInt();
        products.removeIf(p -> p.id == id);
        System.out.println(ConsoleColors.RED + "🗑️ Product removed." + ConsoleColors.RESET);
    }

    
    static void userMenu() {
        while (true) {
            System.out.println("\n" + ConsoleColors.CYAN + "--- Customer Menu ---" + ConsoleColors.RESET);
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Back");
            System.out.print("👉 Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> viewProducts();
                case 2 -> addToCart();
                case 3 -> removeFromCart();
                case 4 -> viewCart();
                case 5 -> checkout();
                case 6 -> { return; }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }

   
    static void viewProducts() {
        System.out.println("\n" + ConsoleColors.BLUE + "--- Available Products ---" + ConsoleColors.RESET);
        for (Product p : products) {
            System.out.printf("%d. %s - ₹%.2f%n", p.id, p.name, p.price);
        }
    }

    static void addToCart() {
        viewProducts();
        System.out.print("Enter product ID: ");
        int id = sc.nextInt();
        for (Product p : products) {
            if (p.id == id) {
                cart.put(p, cart.getOrDefault(p, 0) + 1);
                System.out.println(ConsoleColors.GREEN + "✅ Added " + p.name + " to your cart." + ConsoleColors.RESET);
                return;
            }
        }
        System.out.println(ConsoleColors.RED + "❌ Product not found." + ConsoleColors.RESET);
    }

    static void removeFromCart() {
        if (cart.isEmpty()) {
            System.out.println("🛒 Your cart is empty.");
            return;
        }
        viewCart();
        System.out.print("Enter product ID to remove: ");
        int id = sc.nextInt();
        Product toRemove = null;
        for (Product p : cart.keySet()) {
            if (p.id == id) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            cart.remove(toRemove);
            System.out.println(ConsoleColors.RED + "🗑️ Removed " + toRemove.name + " from cart." + ConsoleColors.RESET);
        } else {
            System.out.println("❌ Item not found in cart.");
        }
    }

    static void viewCart() {
        System.out.println("\n" + ConsoleColors.BLUE + "--- Your Cart ---" + ConsoleColors.RESET);
        if (cart.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "🛒 Your cart is empty." + ConsoleColors.RESET);
            return;
        }
        double total = 0;
        for (var e : cart.entrySet()) {
            double cost = e.getKey().price * e.getValue();
            System.out.printf("%s x %d = ₹%.2f%n", e.getKey().name, e.getValue(), cost);
            total += cost;
        }
        System.out.println(ConsoleColors.CYAN + "💰 Cart Total: ₹" + total + ConsoleColors.RESET);
    }

    static void checkout() {
        if (cart.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "❌ Your cart is empty. Please add products first." + ConsoleColors.RESET);
            return;
        }
        viewCart();
        double total = cart.entrySet().stream().mapToDouble(e -> e.getKey().price * e.getValue()).sum();

        
        if (total > 50000) {
            System.out.println(ConsoleColors.GREEN + "🎉 Mega Offer: 20% Discount applied!" + ConsoleColors.RESET);
            total *= 0.8;
        } else if (total > 30000) {
            System.out.println(ConsoleColors.GREEN + "🎉 Special Offer: 10% Discount applied!" + ConsoleColors.RESET);
            total *= 0.9;
        }

        System.out.println(ConsoleColors.CYAN + "Final Amount Payable: ₹" + total + ConsoleColors.RESET);

        
        System.out.println("\nChoose Payment Method:");
        System.out.println("1. 💳 Card");
        System.out.println("2. 📱 UPI");
        System.out.println("3. 💵 Cash on Delivery");
        int pay = sc.nextInt();
        switch (pay) {
            case 1 -> System.out.println("✅ Payment successful via Card.");
            case 2 -> System.out.println("✅ Payment successful via UPI.");
            case 3 -> System.out.println("✅ Order placed, pay on delivery.");
            default -> System.out.println("❌ Invalid payment method.");
        }

        System.out.println(ConsoleColors.GREEN + "🛍️ Order confirmed! Thank you for shopping." + ConsoleColors.RESET);
        cart.clear();
    }
}
class ConsoleColors {
    public static final String RESET = "\033[0m";
    public static final String BLACK = "\033[0;30m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String YELLOW = "\033[0;33m";
    public static final String BLUE = "\033[0;34m";
    public static final String PURPLE = "\033[0;35m";
    public static final String CYAN = "\033[0;36m";
    public static final String WHITE = "\033[0;37m";
}