package me.nijul.rmg;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

class Garment {

    public String id;
    public String name;
    public String description;
    public String size;
    public String color;
    public double price;
    public int stockQuantity;

    // Constructor
    public Garment(String id, String name, String description, String size, String color, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.size = size;
        this.color = color;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Update the stock quantity of the garment
    void updateStock(int quantity) {
        this.stockQuantity += quantity;
    }

    // Calculate the price after applying a discount percentage
    double calculateDiscountPrice(double discountPercentage) {
        return this.price - (this.price * discountPercentage / 100);
    }
}

class Fabric {

    public String id;
    public String type;
    public String color;
    public double pricePerMeter;

    // Constructor
    public Fabric(String id, String type, String color, double pricePerMeter) {
        this.id = id;
        this.type = type;
        this.color = color;
        this.pricePerMeter = pricePerMeter;
    }

    // Calculate the cost based on the given meters of fabric
    public double calculateCost(double meters) {
        return meters * this.pricePerMeter;
    }
}

class Supplier {

    public String id;
    public String name;
    public String contactInfo;
    private List<Fabric> suppliedFabrics;

    // Constructor
    public Supplier(String id, String name, String contactInfo) {
        this.id = id;
        this.name = name;
        this.contactInfo = contactInfo;
        this.suppliedFabrics = new ArrayList<>();
    }

    // Add a fabric to the list of supplied fabrics
    public void addFabric(Fabric fabric) {
        this.suppliedFabrics.add(fabric);
    }

    // Get the list of supplied fabrics
    public List<Fabric> getSuppliedFabrics() {
        return suppliedFabrics;
    }
}

class Order {

    public String orderId;
    public Date orderDate;
    public List<Garment> garments;
    public double totalAmount;
    private double discountPercentage;

    // Constructor
    public Order(String orderId, Date orderDate, double discountPercentage) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.garments = new ArrayList<>();
        this.discountPercentage = discountPercentage;
        this.totalAmount = 0;
    }

    // Add a garment to the order
    public void addGarment(Garment garment) {
        garments.add(garment);
    }

    // Calculate the total amount for the order based on garments added
    public double calculateTotalAmount() {
        totalAmount = garments.stream().mapToDouble(g -> g.calculateDiscountPrice(discountPercentage)).sum();
        return totalAmount;
    }

    // Print the details of the order with discount details
    void printOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);
        System.out.println("Total Amount after " + discountPercentage + "% discount: $" + totalAmount);
        System.out.println("Garments:");
        for (Garment g : garments) {
            double discountedPrice = g.calculateDiscountPrice(discountPercentage);
            System.out.println("- " + g.name + " (" + g.color + ", " + g.size + "): Original $" + g.price + ", Discounted $" + discountedPrice);
        }
    }
}

class Customer {

    public String customerId;
    public String name;
    public String email;
    public String phone;
    private List<Order> orders;

    // Constructor
    public Customer(String customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.orders = new ArrayList<>();
    }

    // Place an order and add it to the customer's order list
    public void placeOrder(Order order) {
        orders.add(order);
    }

    // View the list of all orders placed by the customer
    public List<Order> viewOrders() {
        return orders;
    }
}

class Inventory {

    public List<Garment> garments;

    // Constructor
    public Inventory() {
        this.garments = new ArrayList<>();
    }

    // Add a garment to the inventory
    public void addGarment(Garment garment) {
        garments.add(garment);
    }

    // Remove a garment from the inventory by ID
    public void removeGarment(String id) {
        garments.removeIf(g -> g.id.equals(id));
    }

    // Find a garment in the inventory by ID
    public Garment findGarment(String id) {
        for (Garment g : garments) {
            if (g.id.equals(id)) {
                return g;
            }
        }
        return null; // Return null if the garment is not found
    }
}

public class Rmg {

    // Ask again until the answer is a whole number between min and max
    static int readInt(Scanner scanner, String question, int min, int max) {
        while (true) {
            System.out.print(question);
            try {
                int number = Integer.parseInt(scanner.nextLine().trim());
                if (number >= min && number <= max) return number;
            } catch (NumberFormatException e) {
                // Not a number: the message below is shown
            }
            System.out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    // Ask again until the answer is a number between min and max
    static double readDouble(Scanner scanner, String question, double min, double max) {
        while (true) {
            System.out.print(question);
            try {
                double number = Double.parseDouble(scanner.nextLine().trim());
                if (number >= min && number <= max) return number;
            } catch (NumberFormatException e) {
                // Not a number: the message below is shown
            }
            System.out.printf("Please enter a number from %.0f to %.0f.%n", min, max);
        }
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Customer customer = new Customer("C001", "John Doe", "john@example.com", "1234567890");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nRMG Management System");
            System.out.println("1. Add Garment to Inventory");
            System.out.println("2. View Garments in Inventory");
            System.out.println("3. Add Order");
            System.out.println("4. View Customer Orders");
            System.out.println("5. Exit");
            int choice = readInt(scanner, "Select an option: ", 1, 5);

            switch (choice) {
                case 1:
                    // Add Garment to Inventory
                    System.out.print("Enter Garment ID: ");
                    String id = scanner.nextLine().trim();
                    if (id.isEmpty() || inventory.findGarment(id) != null) {
                        System.out.println("This ID is empty or already used.");
                        break;
                    }
                    System.out.print("Enter Garment Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter Size: ");
                    String size = scanner.nextLine();
                    System.out.print("Enter Color: ");
                    String color = scanner.nextLine();
                    double price = readDouble(scanner, "Enter Price: ", 0, 1_000_000);
                    int stockQuantity = readInt(scanner, "Enter Stock Quantity: ", 0, 1_000_000);

                    Garment garment = new Garment(id, name, description, size, color, price, stockQuantity);
                    inventory.addGarment(garment);
                    System.out.println("Garment added to inventory.");
                    break;

                case 2:
                    // View Garments in Inventory
                    System.out.println("Garments in Inventory:");
                    for (Garment g : inventory.garments) {
                        System.out.println("- " + g.name + " (ID: " + g.id + ", Color: " + g.color + ", Size: " + g.size + ", Stock: " + g.stockQuantity + ")");
                    }
                    break;

                case 3:
                    // Add Order with Discount Confirmation
                    System.out.print("Enter Order ID: ");
                    String orderId = scanner.nextLine();
                    double discountPercentage = readDouble(scanner, "Enter discount percentage for this order: ", 0, 100);
                    Order order = new Order(orderId, new Date(), discountPercentage);

                    while (true) {
                        System.out.print("Enter Garment ID to add to order (or type 'done' to finish): ");
                        String garmentId = scanner.nextLine().trim();
                        if (garmentId.equalsIgnoreCase("done")) break;

                        Garment garmentToAdd = inventory.findGarment(garmentId);
                        if (garmentToAdd == null || garmentToAdd.stockQuantity == 0) {
                            System.out.println("Garment not found or out of stock.");
                            continue;
                        }

                        int quantity = readInt(scanner, "Enter quantity to order: ", 1, 1_000_000);
                        if (quantity > garmentToAdd.stockQuantity) {
                            System.out.println("Not enough stock available.");
                            continue;
                        }

                        garmentToAdd.updateStock(-quantity);
                        for (int i = 0; i < quantity; i++) {
                            order.addGarment(garmentToAdd);
                        }
                        System.out.println("Garment added to order.");
                    }

                    if (order.garments.isEmpty()) {
                        System.out.println("The order is empty, so it was not placed.");
                        break;
                    }

                    order.calculateTotalAmount();
                    System.out.printf("Order Total (after %.2f%% discount): $%.2f. Confirm? (yes/no): ", discountPercentage, order.totalAmount);
                    String confirm = scanner.nextLine().trim();
                    if (confirm.equalsIgnoreCase("yes")) {
                        customer.placeOrder(order);
                        System.out.println("Order placed successfully.");
                    } else {
                        // Put every piece back into stock
                        for (Garment g : order.garments) {
                            g.updateStock(1);
                        }
                        System.out.println("Order cancelled. The items are back in stock.");
                    }
                    break;

                case 4:
                    // View Customer Orders
                    System.out.println("Customer Orders:");
                    for (Order o : customer.viewOrders()) {
                        o.printOrderDetails();
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
            }
        }
    }
}
