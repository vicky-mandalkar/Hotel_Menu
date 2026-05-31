import java.util.*;

/**
 * HotelMenuSystem - Main application for managing hotel menu and orders
 */
public class HotelMenuSystem {
    private Menu menu;
    private Scanner scanner;
    private Order currentOrder;

    public HotelMenuSystem(String hotelName) {
        this.menu = new Menu(hotelName);
        this.scanner = new Scanner(System.in);
        this.currentOrder = null;
    }

    /**
     * Initialize the menu with sample data from the uploaded menu card
     */
    private void initializeMenu() {
        menu.addCategory("Milk Shake & Ice Cream");
        addItemsToCategory("Milk Shake & Ice Cream", new String[][]{
            {"Vanilla", "75"}, {"Strawberry", "75"}, {"Chocolate", "80"},
            {"Butter Scotch", "80"}, {"Pista", "80"}, {"Spanish Delite", "80"},
            {"Black Currant", "80"}, {"Cherry", "80"}, {"Cashew", "80"},
            {"Fig Fruit", "100"}, {"Kashmiri", "85"}, {"Onion", "80"},
            {"Saudi", "80"}, {"Thandai", "80"}, {"Mango Shake", "80"},
            {"Papaya", "80"}, {"Pineapple", "90"}, {"Chikku", "80"},
            {"Aanar", "80"}, {"Tender Coconut", "80"}
        });

        menu.addCategory("Shakes");
        addItemsToCategory("Shakes", new String[][]{
            {"Semam", "80"}, {"Badam Shake", "100"}, {"Oreo Shake", "80"},
            {"Coco Milk Nuts", "80"}, {"Til Tsk", "80"}
        });

        menu.addCategory("Falooda");
        addItemsToCategory("Falooda", new String[][]{
            {"Royal Falooda", "150"}, {"Peta Falooda", "160"},
            {"Butter Falooda", "170"}, {"MGS Special Falooda", "210"}
        });

        menu.addCategory("Fresh Limes");
        addItemsToCategory("Fresh Limes", new String[][]{
            {"Fresh Limes", "20"}, {"Ginger Limes", "20"}, {"Mint Limes", "35"},
            {"Soda Limes", "25"}, {"Grapes Limes", "30"}, {"Curry leaves limes", "35"}
        });

        menu.addCategory("Fruit Salad");
        addItemsToCategory("Fruit Salad", new String[][]{
            {"Fruits Salad Pudding", "100"}, {"Dry Fruits Salad", "80"}
        });

        menu.addCategory("Mutton");
        addItemsToCategory("Mutton", new String[][]{
            {"Mutton Chops", "190"}, {"Mutton Chawal", "190"},
            {"Mutton Fry", "120"}, {"Mutton Doll Fry", "80"}
        });

        menu.addCategory("Fish");
        addItemsToCategory("Fish", new String[][]{
            {"Fish Fry", "100"}, {"Fish Curry", "100"}, {"Fish 65", "100"},
            {"Fish Masala", "120"}, {"Chilli Fish", "130"}, {"Prawns Fry", "180"},
            {"Prawns Masala", "180"}, {"Prawns Curry", "180"}, {"Chilli Prawns", "180"}
        });

        menu.addCategory("Dinner");
        addItemsToCategory("Dinner", new String[][]{
            {"Parotta", "15"}, {"Veechu Parotta", "25"}, {"Open Veechu Parotta", "25"},
            {"Veechu Egg Parotta", "80"}, {"Piece Parotta", "25"}, {"Kothu Parotta", "70"},
            {"Mutton Kaima Parotta", "180"}, {"Chicken Kaima Parotta", "170"},
            {"Mutton Muttabok Parotta", "180"}, {"Chicken Muttabok Parotta", "170"},
            {"Oil Parotta", "25"}, {"Without Oil Parotta", "20"}, {"Panchy Parotta", "25"},
            {"Sweet Parotta", "30"}, {"Banana Leaf Mutton Parotta", "210"},
            {"Banana Leaf Chicken Parotta", "170"}, {"Chappathi", "40"},
            {"Chicken Dum Paratta", "300"}, {"Mushroom Dosa", "120"},
            {"Chicken Dosa", "130"}, {"Mutton Dosa", "160"}
        });

        menu.addCategory("Chinese");
        addItemsToCategory("Chinese", new String[][]{
            {"Idiyappom / Paya", "80"}, {"Appam / Chicken Gravy", "135"},
            {"Veg Manchuriyan", "100"}, {"Gobi Manchuriyan", "90"},
            {"Chilli Gobi Manchuriyan", "90"}, {"Mushroom Gravy", "120"},
            {"Mushroom Manchurian", "120"}, {"Crispy Veg", "120"},
            {"Szechwan Chicken", "160"}, {"Chilli Chicken", "120"},
            {"Ginger Chicken", "140"}, {"Dragon Chicken", "150"},
            {"Shawrma Roll", "80"}, {"Shawarma Plate", "110"}
        });

        menu.addCategory("Fried Rice");
        addItemsToCategory("Fried Rice", new String[][]{
            {"Veg Fried rice", "80"}, {"Egg Fried Rice", "90"},
            {"Chicken Fried Rice", "120"}, {"Mushroom Fried Rice", "100"},
            {"Paneer Fried Rice", "110"}, {"Mixed Fried Rice", "140"},
            {"Schezwan Chicken Fried Rice", "140"}, {"schezwan Veg Fried Rice", "100"},
            {"Taiwanese Chicken Fried Rice", "130"}, {"Taiwanese Veg Fried Rice", "110"}
        });

        menu.addCategory("Noodles");
        addItemsToCategory("Noodles", new String[][]{
            {"Chicken Noodles", "110"}, {"Veg Noodles", "80"},
            {"Egg Noodles", "90"}, {"Mixed Noodles", "130"},
            {"Schezwan Chicken Noodles", "140"}, {"Schezwan Veg Noodles", "110"},
            {"Taiwanese Chicken Noodles", "140"}, {"Taiwanese Veg Noodles", "100"}
        });

        System.out.println("[OK] Menu initialized with " + menu.getTotalItems() + 
                          " items across " + menu.getCategoryCount() + " categories.\n");
    }

    private void addItemsToCategory(String categoryName, String[][] items) {
        for (String[] item : items) {
            menu.addItemToCategory(categoryName, 
                new MenuItem(item[0], Double.parseDouble(item[1]), categoryName));
        }
    }

    public void start() {
        System.out.println("\n+========================================+");
        System.out.println("|  WELCOME TO HOTEL MENU SYSTEM         |");
        System.out.println("|  " + menu.getHotelName());
        System.out.println("+========================================+\n");

        initializeMenu();

        boolean running = true;
        while (running) {
            displayMainMenu();
            System.out.print("\nEnter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    menu.displayFullMenu();
                    break;
                case "2":
                    displayCategoryMenu();
                    break;
                case "3":
                    searchMenu();
                    break;
                case "4":
                    filterByPrice();
                    break;
                case "5":
                    manageOrder();
                    break;
                case "6":
                    viewCurrentOrder();
                    break;
                case "7":
                    running = false;
                    System.out.println("\nThank you for using Hotel Menu System!\n");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private void displayMainMenu() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("MAIN MENU");
        System.out.println("-".repeat(50));
        System.out.println("1. View Full Menu");
        System.out.println("2. Browse by Category");
        System.out.println("3. Search Items");
        System.out.println("4. Filter by Price Range");
        System.out.println("5. Create/Manage Order");
        System.out.println("6. View Current Order");
        System.out.println("7. Exit");
        System.out.println("-".repeat(50));
    }

    private void displayCategoryMenu() {
        List<MenuCategory> categories = menu.getAllCategories();
        System.out.println("\n" + "-".repeat(50));
        System.out.println("CATEGORIES");
        System.out.println("-".repeat(50));

        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getCategoryName() + 
                             " (" + categories.get(i).getItemCount() + " items)");
        }
        System.out.println("0. Back to Main Menu");
        System.out.println("-".repeat(50));

        System.out.print("Select a category: ");
        try {
            int categoryChoice = Integer.parseInt(scanner.nextLine().trim());
            if (categoryChoice == 0) {
                return;
            }
            if (categoryChoice > 0 && categoryChoice <= categories.size()) {
                categories.get(categoryChoice - 1).displayCategory();
            } else {
                System.out.println("Invalid selection!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    private void searchMenu() {
        System.out.print("\nEnter item name to search: ");
        String searchTerm = scanner.nextLine().trim();

        List<MenuItem> results = menu.searchItemsByKeyword(searchTerm);
        if (results.isEmpty()) {
            System.out.println("No items found matching: " + searchTerm);
        } else {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("SEARCH RESULTS FOR: " + searchTerm.toUpperCase());
            System.out.println("=".repeat(60));
            for (MenuItem item : results) {
                System.out.println(item.toSimpleString());
            }
        }
    }

    private void filterByPrice() {
        System.out.print("Enter minimum price: ");
        double minPrice = getDoubleInput();

        System.out.print("Enter maximum price: ");
        double maxPrice = getDoubleInput();

        List<MenuItem> results = menu.getItemsByPriceRange(minPrice, maxPrice);
        if (results.isEmpty()) {
            System.out.println("\nNo items found in price range Rs" + minPrice + 
                             " - Rs" + maxPrice);
        } else {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("ITEMS IN PRICE RANGE: Rs" + minPrice + " - Rs" + maxPrice);
            System.out.println("=".repeat(60));
            for (MenuItem item : results) {
                System.out.println(item.toSimpleString());
            }
        }
    }

    private void manageOrder() {
        if (currentOrder == null) {
            currentOrder = new Order();
            System.out.println("\n[OK] New order created with Order ID: " + 
                             currentOrder.getOrderId());
        }

        boolean orderingMode = true;
        while (orderingMode) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("ORDER MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add Item to Order");
            System.out.println("2. Remove Item from Order");
            System.out.println("3. Update Item Quantity");
            System.out.println("4. View Current Order");
            System.out.println("5. Complete Order");
            System.out.println("6. Cancel Order");
            System.out.println("7. Back to Main Menu");
            System.out.println("-".repeat(50));

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addItemToOrder();
                    break;
                case "2":
                    removeItemFromOrder();
                    break;
                case "3":
                    updateItemQuantity();
                    break;
                case "4":
                    currentOrder.displayOrder();
                    break;
                case "5":
                    completeOrder();
                    orderingMode = false;
                    break;
                case "6":
                    currentOrder.clearOrder();
                    currentOrder = null;
                    System.out.println("Order cancelled!");
                    orderingMode = false;
                    break;
                case "7":
                    orderingMode = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addItemToOrder() {
        System.out.print("Enter item name: ");
        String itemName = scanner.nextLine().trim();

        MenuItem item = menu.searchItem(itemName);
        if (item == null) {
            System.out.println("Item not found!");
            return;
        }

        System.out.println("Item found: " + item.toSimpleString());
        System.out.print("Enter quantity: ");
        int quantity = getIntInput();

        if (quantity > 0) {
            currentOrder.addItem(item, quantity);
            System.out.println("[OK] Item added to order!");
        } else {
            System.out.println("Invalid quantity!");
        }
    }

    private void removeItemFromOrder() {
        if (currentOrder.getOrderItems().isEmpty()) {
            System.out.println("Order is empty!");
            return;
        }

        System.out.print("Enter item name to remove: ");
        String itemName = scanner.nextLine().trim();

        if (currentOrder.removeItem(itemName)) {
            System.out.println("[OK] Item removed from order!");
        } else {
            System.out.println("Item not found in order!");
        }
    }

    private void updateItemQuantity() {
        if (currentOrder.getOrderItems().isEmpty()) {
            System.out.println("Order is empty!");
            return;
        }

        System.out.print("Enter item name: ");
        String itemName = scanner.nextLine().trim();

        System.out.print("Enter new quantity: ");
        int quantity = getIntInput();

        if (currentOrder.updateItemQuantity(itemName, quantity)) {
            System.out.println("[OK] Quantity updated!");
        } else {
            System.out.println("Item not found in order!");
        }
    }

    private void completeOrder() {
        if (currentOrder.getOrderItems().isEmpty()) {
            System.out.println("Cannot complete empty order!");
            return;
        }

        currentOrder.setStatus("Completed");
        currentOrder.displayOrder();
        System.out.println("[OK] Order completed successfully!");
        currentOrder = null;
    }

    private void viewCurrentOrder() {
        if (currentOrder == null) {
            System.out.println("No current order!");
        } else {
            currentOrder.displayOrder();
        }
    }

    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        HotelMenuSystem system = new HotelMenuSystem("Grand Hotel");
        system.start();
    }
}
