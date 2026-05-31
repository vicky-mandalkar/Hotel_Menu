import java.util.*;

/**
 * Menu class manages the entire hotel menu with multiple categories
 */
public class
Menu {
    private String hotelName;
    private Map<String, MenuCategory> categories;
    private List<String> categoryOrder;

    /**
     * Constructor for Menu
     */
    public Menu(String hotelName) {
        this.hotelName = hotelName;
        this.categories = new LinkedHashMap<>();
        this.categoryOrder = new ArrayList<>();
    }

    /**
     * Add a new category to the menu
     */
    public void addCategory(String categoryName) {
        if (!categories.containsKey(categoryName.toLowerCase())) {
            categories.put(categoryName.toLowerCase(), new MenuCategory(categoryName));
            categoryOrder.add(categoryName.toLowerCase());
        }
    }

    /**
     * Add an item to a specific category
     */
    public void addItemToCategory(String categoryName, MenuItem item) {
        String key = categoryName.toLowerCase();
        if (!categories.containsKey(key)) {
            addCategory(categoryName);
        }
        categories.get(key).addItem(item);
    }

    /**
     * Remove an item from a category
     */
    public boolean removeItemFromCategory(String categoryName, String itemName) {
        String key = categoryName.toLowerCase();
        if (categories.containsKey(key)) {
            return categories.get(key).removeItem(itemName);
        }
        return false;
    }

    /**
     * Get a category by name
     */
    public MenuCategory getCategory(String categoryName) {
        return categories.get(categoryName.toLowerCase());
    }

    /**
     * Get all categories
     */
    public List<MenuCategory> getAllCategories() {
        List<MenuCategory> result = new ArrayList<>();
        for (String key : categoryOrder) {
            result.add(categories.get(key));
        }
        return result;
    }

    /**
     * Get an item by its name from any category
     */
    public MenuItem searchItem(String itemName) {
        for (MenuCategory category : categories.values()) {
            MenuItem item = category.getItemByName(itemName);
            if (item != null) {
                return item;
            }
        }
        return null;
    }

    /**
     * Search items by keyword
     */
    public List<MenuItem> searchItemsByKeyword(String keyword) {
        List<MenuItem> results = new ArrayList<>();
        String searchTerm = keyword.toLowerCase();
        
        for (MenuCategory category : categories.values()) {
            for (MenuItem item : category.getItems()) {
                if (item.getItemName().toLowerCase().contains(searchTerm)) {
                    results.add(item);
                }
            }
        }
        return results;
    }

    /**
     * Get items within a price range
     */
    public List<MenuItem> getItemsByPriceRange(double minPrice, double maxPrice) {
        List<MenuItem> results = new ArrayList<>();
        
        for (MenuCategory category : categories.values()) {
            for (MenuItem item : category.getItems()) {
                if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                    results.add(item);
                }
            }
        }
        return results;
    }

    /**
     * Get the total number of items
     */
    public int getTotalItems() {
        return categories.values().stream()
                        .mapToInt(MenuCategory::getItemCount)
                        .sum();
    }

    /**
     * Display the entire menu
     */
    public void displayFullMenu() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(String.format("%35s MENU", hotelName.toUpperCase()));
        System.out.println("=".repeat(70));
        
        for (MenuCategory category : getAllCategories()) {
            category.displayCategory();
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println(String.format("Total Items in Menu: %d", getTotalItems()));
        System.out.println("=".repeat(70) + "\n");
    }

    /**
     * Display menu in detailed format
     */
    public void displayMenuDetailed() {
        System.out.println("\n" + "#".repeat(70));
        System.out.println(String.format("%20s DETAILED MENU - %s", "", hotelName.toUpperCase()));
        System.out.println("#".repeat(70));
        
        for (MenuCategory category : getAllCategories()) {
            category.displayCategoryDetailed();
        }
        
        System.out.println("\n" + "#".repeat(70) + "\n");
    }

    /**
     * Get hotel name
     */
    public String getHotelName() {
        return hotelName;
    }

    /**
     * Get number of categories
     */
    public int getCategoryCount() {
        return categories.size();
    }
}
