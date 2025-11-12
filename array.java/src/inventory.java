import java.util.Scanner; // for user input

// ============================
// Main Class: inventory.java
// ============================
public class inventory {

    // ============================
    // Inner Class: Item
    // Represents one product in inventory
    // ============================
    static class Item {
        // --- Private attributes (Encapsulation) ---
        private String name;
        private int itemID;
        private int quantity;
        private double price;
        private static int totalItems = 0; // static variable to track total items created

        // --- Constructor ---
        public Item(String name, int itemID, int quantity, double price) {
            this.name = name;
            this.itemID = itemID;
            this.quantity = quantity;
            this.price = price;
            totalItems++; // increment static counter when a new item is created
        }

        // --- Getters and Setters ---
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getItemID() { return itemID; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        // --- Static getter for total items ---
        public static int getTotalItems() { return totalItems; }

        // --- Calculate total value of this item ---
        public double getTotalValue() {
            return quantity * price;
        }

        // --- Check if stock is low (less than 5) ---
        public boolean isLowStock() {
            return quantity < 5;
        }

        // --- String representation for easy printing ---
        @Override
        public String toString() {
            return String.format(
                    "Item[ID=%d, Name=%s, Qty=%d, Price=%.2f, Value=%.2f]",
                    itemID, name, quantity, price, getTotalValue()
            );
        }
    }

    // ============================
    // Inner Class: Inventory
    // Manages an array of Item objects
    // ============================
    static class Inventory {
        // --- Private fields ---
        private Item[] items;                 // array of Item objects
        private int itemCount;                // how many items are stored
        private static final int INITIAL_CAPACITY = 10; // starting array size

        // --- Constructor initializes the array ---
        public Inventory() {
            items = new Item[INITIAL_CAPACITY];
            itemCount = 0;
        }

        // --- Add new item to inventory ---
        public void addItem(Item item) {
            // Resize array if needed
            if (itemCount >= items.length) {
                resizeArray();
            }
            items[itemCount++] = item; // add item and increase count
        }

        // --- Private helper method for dynamic resizing ---
        private void resizeArray() {
            Item[] newItems = new Item[items.length * 2]; // double the size
            System.arraycopy(items, 0, newItems, 0, itemCount); // copy old items
            items = newItems;
        }

        // --- Search item by ID ---
        public Item findItemByID(int id) {
            for (int i = 0; i < itemCount; i++) {
                if (items[i].getItemID() == id) {
                    return items[i];
                }
            }
            return null; // not found
        }

        // --- Search item by name (case-insensitive) ---
        public Item findItemByName(String name) {
            for (int i = 0; i < itemCount; i++) {
                if (items[i].getName().equalsIgnoreCase(name)) {
                    return items[i];
                }
            }
            return null; // not found
        }

        // --- Update item quantity (positive = restock, negative = sell) ---
        public boolean updateQuantity(int id, int change) {
            Item item = findItemByID(id);
            if (item != null) {
                int newQty = item.getQuantity() + change;
                if (newQty < 0) newQty = 0; // prevent negative stock
                item.setQuantity(newQty);
                return true;
            }
            return false; // item not found
        }

        // --- Display all items in the inventory ---
        public void displayAllItems() {
            if (itemCount == 0) {
                System.out.println("Inventory is empty.");
                return;
            }
            for (int i = 0; i < itemCount; i++) {
                System.out.println(items[i]);
            }
        }

        // --- Display items that are low in stock (quantity < 5) ---
        public void showLowStock() {
            boolean found = false;
            for (int i = 0; i < itemCount; i++) {
                if (items[i].isLowStock()) {
                    if (!found) {
                        System.out.println("Low stock items (Qty < 5):");
                        found = true;
                    }
                    System.out.println(items[i]);
                }
            }
            if (!found)
                System.out.println("No low stock items.");
        }

        // --- Calculate total value of all items ---
        public double calculateTotalValue() {
            double sum = 0;
            for (int i = 0; i < itemCount; i++) {
                sum += items[i].getTotalValue();
            }
            return sum;
        }

        // --- Generate detailed inventory report ---
        public void generateReport() {
            System.out.println("\n===== INVENTORY REPORT =====");
            displayAllItems();
            System.out.println("------------------------------");
            System.out.printf("Total Inventory Value: %.2f%n", calculateTotalValue());
            System.out.println("Total Items Created: " + Item.getTotalItems());
            System.out.println("==============================");
        }
    }

    // ============================
    // MAIN PROGRAM (Menu System)
    // ============================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory(); // create inventory object
        int choice;

        // --- Menu loop ---
        do {
            System.out.println("\n===== INVENTORY MENU =====");
            System.out.println("1. Add Item");
            System.out.println("2. Update Quantity");
            System.out.println("3. Search Item by ID");
            System.out.println("4. Search Item by Name");
            System.out.println("5. Display All Items");
            System.out.println("6. Show Low Stock Items");
            System.out.println("7. Calculate Total Inventory Value");
            System.out.println("8. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); // user input

            // --- Handle menu choices ---
            switch (choice) {
                case 1 -> {
                    // Add a new item
                    System.out.print("Enter item name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter item ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    inventory.addItem(new Item(name, id, qty, price));
                    System.out.println("Item added successfully!");
                }

                case 2 -> {
                    // Update item quantity
                    System.out.print("Enter item ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity change (positive=add, negative=sell): ");
                    int change = sc.nextInt();
                    if (inventory.updateQuantity(id, change))
                        System.out.println("Quantity updated!");
                    else
                        System.out.println("Item not found.");
                }

                case 3 -> {
                    // Search item by ID
                    System.out.print("Enter item ID: ");
                    int id = sc.nextInt();
                    Item item = inventory.findItemByID(id);
                    System.out.println(item != null ? item : "Item not found.");
                }

                case 4 -> {
                    // Search item by name
                    System.out.print("Enter item name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    Item item = inventory.findItemByName(name);
                    System.out.println(item != null ? item : "Item not found.");
                }

                case 5 -> {
                    // Display all items
                    inventory.displayAllItems();
                }

                case 6 -> {
                    // Show low stock items
                    inventory.showLowStock();
                }

                case 7 -> {
                    // Show total inventory value
                    System.out.printf("Total inventory value: %.2f%n",
                            inventory.calculateTotalValue());
                }

                case 8 -> {
                    // Generate full report
                    inventory.generateReport();
                }

                case 0 -> System.out.println("Exiting... Goodbye!"); // Exit program

                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0); // loop until user exits

        sc.close(); // close scanner
    }
}
