import java.util.*;

/**
 * MenuCategory class represents a category of menu items
 */
public class MenuCategory {
    private String categoryName;
    private List<MenuItem> items;

    /**
     * Constructor for MenuCategory
     */
    public MenuCategory(String categoryName) {
        this.categoryName = categoryName;
        this.items = new ArrayList<>();
    }

    /**
     * Add an item to the category
     */
    public void addItem(MenuItem item) {
        items.add(item);
    }

    /**
     * Remove an item from the category
     */
    public boolean removeItem(String itemName) {
        return items.removeIf(item -> item.getItemName().equalsIgnoreCase(itemName));
    }

    /**
     * Get all items in the category
     */
    public List<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Get a specific item by name
     */
    public MenuItem getItemByName(String itemName) {
        return items.stream()
                   .filter(item -> item.getItemName().equalsIgnoreCase(itemName))
                   .findFirst()
                   .orElse(null);
    }

    /**
     * Get the number of items in the category
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Get category name
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Display category and all its items
     */
    public void displayCategory() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("        " + categoryName.toUpperCase());
        System.out.println("=".repeat(60));
        for (MenuItem item : items) {
            System.out.println(item.toSimpleString());
        }
    }

    /**
     * Display category in detailed format
     */
    public void displayCategoryDetailed() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("  " + categoryName);
        System.out.println("-".repeat(60));
        for (MenuItem item : items) {
            System.out.println("  " + item.toSimpleString());
        }
    }
}
