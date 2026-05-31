import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Order class represents a customer order
 */
public class Order {
    private int orderId;
    private List<OrderItem> orderItems;
    private LocalDateTime orderTime;
    private String status;
    private double totalAmount;
    private static int orderCounter = 1000;

    /**
     * Inner class to represent an item in an order
     */
    public static class OrderItem {
        private MenuItem item;
        private int quantity;

        public OrderItem(MenuItem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        public MenuItem getItem() {
            return item;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return item.getPrice() * quantity;
        }

        public String toString() {
            return String.format("%-40s x%d = Rs%.2f", 
                    item.getItemName(), quantity, getSubtotal());
        }
    }

    /**
     * Constructor for Order
     */
    public Order() {
        this.orderId = ++orderCounter;
        this.orderItems = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
        this.status = "Pending";
        this.totalAmount = 0.0;
    }

    /**
     * Add an item to the order
     */
    public void addItem(MenuItem item, int quantity) {
        for (OrderItem orderItem : orderItems) {
            if (orderItem.getItem().getItemName().equals(item.getItemName())) {
                orderItem.setQuantity(orderItem.getQuantity() + quantity);
                calculateTotal();
                return;
            }
        }
        orderItems.add(new OrderItem(item, quantity));
        calculateTotal();
    }

    /**
     * Remove an item from the order
     */
    public boolean removeItem(String itemName) {
        boolean removed = orderItems.removeIf(item -> 
            item.getItem().getItemName().equalsIgnoreCase(itemName));
        if (removed) {
            calculateTotal();
        }
        return removed;
    }

    /**
     * Update quantity of an item
     */
    public boolean updateItemQuantity(String itemName, int newQuantity) {
        if (newQuantity <= 0) {
            return removeItem(itemName);
        }

        for (OrderItem orderItem : orderItems) {
            if (orderItem.getItem().getItemName().equalsIgnoreCase(itemName)) {
                orderItem.setQuantity(newQuantity);
                calculateTotal();
                return true;
            }
        }
        return false;
    }

    /**
     * Calculate total amount
     */
    private void calculateTotal() {
        totalAmount = orderItems.stream()
                               .mapToDouble(OrderItem::getSubtotal)
                               .sum();
    }

    /**
     * Get total amount
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Get order items
     */
    public List<OrderItem> getOrderItems() {
        return new ArrayList<>(orderItems);
    }

    /**
     * Get order ID
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Get order status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Set order status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Get order time
     */
    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    /**
     * Display order details
     */
    public void displayOrder() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(String.format("ORDER #%d | Time: %s | Status: %s", 
                orderId, 
                orderTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")),
                status));
        System.out.println("=".repeat(70));
        
        if (orderItems.isEmpty()) {
            System.out.println("No items in order");
        } else {
            System.out.println("ITEMS:");
            System.out.println("-".repeat(70));
            for (OrderItem orderItem : orderItems) {
                System.out.println(orderItem.toString());
            }
            System.out.println("-".repeat(70));
            System.out.println(String.format("%-40s TOTAL: Rs%.2f", "", totalAmount));
        }
        System.out.println("=".repeat(70) + "\n");
    }

    /**
     * Get number of items in order
     */
    public int getItemCount() {
        return orderItems.stream()
                        .mapToInt(OrderItem::getQuantity)
                        .sum();
    }

    /**
     * Clear the order
     */
    public void clearOrder() {
        orderItems.clear();
        totalAmount = 0.0;
    }
}
