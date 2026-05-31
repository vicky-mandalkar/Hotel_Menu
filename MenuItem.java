/**
 * MenuItem class represents an individual menu item with its properties
 */
public class MenuItem {
    private String itemName;
    private double price;
    private String category;
    private String description;

    /**
     * Constructor for MenuItem
     */
    public MenuItem(String itemName, double price, String category, String description) {
        this.itemName = itemName;
        this.price = price;
        this.category = category;
        this.description = description;
    }

    /**
     * Constructor with minimal parameters
     */
    public MenuItem(String itemName, double price, String category) {
        this(itemName, price, category, "");
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return String.format("%-40s %s Rs%-8.2f", itemName, 
                            description.isEmpty() ? "" : "(" + description + ")", 
                            price);
    }

    public String toSimpleString() {
        return String.format("%-35s Rs%.2f", itemName, price);
    }
}
