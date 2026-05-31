# Hotel Menu Card Management System

A complete Java application for managing hotel menus, browsing items, and creating customer orders. Built based on the menu card image provided, with support for multiple categories, price filtering, and order management.

---

## Features

### 1. **Menu Management**
- Browse complete menu organized by categories
- View all 10 categories with 140+ menu items
- Search for specific items by name
- Filter items by price range

### 2. **Categories Included**
- Milk Shake & Ice Cream (20 items)
- Shakes (5 items)
- Falooda (4 items)
- Fresh Limes (6 items)
- Fruit Salad (2 items)
- Mutton (4 items)
- Fish (9 items)
- Dinner/Parotta (21 items)
- Chinese (14 items)
- Fried Rice (10 items)
- Noodles (8 items)

### 3. **Order Management**
- Create multiple orders
- Add items with quantities
- Remove items from orders
- Update item quantities
- View order details with total price
- Complete or cancel orders
- Track order ID and timestamp

### 4. **User-Friendly Interface**
- Interactive menu-driven system
- Clear navigation options
- Real-time feedback for actions
- Formatted output for easy reading

---

## Project Structure

### Classes

#### **1. MenuItem.java**
Represents a single menu item with:
- Item name
- Price (in Rupees)
- Category
- Optional description

Methods:
- `getters/setters` - Access item properties
- `toSimpleString()` - Formatted item display
- `toString()` - Detailed item information

#### **2. MenuCategory.java**
Groups menu items by category with:
- Category name
- List of MenuItem objects

Methods:
- `addItem()` - Add item to category
- `removeItem()` - Remove item by name
- `getItemByName()` - Search for specific item
- `displayCategory()` - Pretty-print category
- `getItemCount()` - Get number of items

#### **3. Menu.java**
Master menu manager with:
- Hotel name
- Multiple MenuCategory objects
- Category ordering

Methods:
- `addCategory()` - Create new category
- `addItemToCategory()` - Add item to category
- `searchItem()` - Find item across all categories
- `searchItemsByKeyword()` - Keyword-based search
- `getItemsByPriceRange()` - Price filtering
- `displayFullMenu()` - Display entire menu
- `getTotalItems()` - Item count

#### **4. Order.java**
Manages customer orders with:
- Order ID (auto-generated from 1001 onwards)
- List of OrderItem objects
- Order timestamp
- Order status (Pending/Completed)
- Total amount calculation

Inner Class: `OrderItem`
- MenuItem reference
- Quantity
- Subtotal calculation

Methods:
- `addItem()` - Add/update item in order
- `removeItem()` - Remove item by name
- `updateItemQuantity()` - Change item quantity
- `displayOrder()` - Pretty-print order
- `getTotalAmount()` - Get order total
- `getItemCount()` - Get total quantity

#### **5. HotelMenuSystem.java**
Main application class with:
- Menu and Order management
- User interface
- Input validation

Methods:
- `start()` - Launch application
- `displayMainMenu()` - Show main options
- `displayCategoryMenu()` - Browse categories
- `searchMenu()` - Search functionality
- `filterByPrice()` - Price range filtering
- `manageOrder()` - Order management interface
- `addItemToOrder()` - Add item to current order
- `removeItemFromOrder()` - Remove item from order
- `updateItemQuantity()` - Modify quantity
- `completeOrder()` - Finalize order
- `viewCurrentOrder()` - Display current order

---

## How to Compile

```bash
javac MenuItem.java
javac MenuCategory.java
javac Menu.java
javac Order.java
javac HotelMenuSystem.java
```

Or compile all at once:
```bash
javac *.java
```

---

## How to Run

```bash
java HotelMenuSystem
```

---

## Usage Example

### 1. View Full Menu
```
Select Option 1 to display complete menu
organized by categories with item names and prices
```

### 2. Search for an Item
```
Select Option 3 -> Enter search term (e.g., "Chicken")
Shows all matching items across all categories
```

### 3. Filter by Price
```
Select Option 4 -> Enter min price -> Enter max price
Displays all items within the specified range
```

### 4. Create an Order
```
Select Option 5 -> Choose "Add Item to Order"
Enter item name -> Enter quantity
Item is added to current order
```

### 5. Complete Order
```
Select Option 5 -> "View Current Order" to see all items
Select "Complete Order" to finalize
Order shows total amount and gets a unique Order ID
```

---

## Sample Menu Items

### Milk Shake & Ice Cream
- Vanilla: Rs75
- Chocolate: Rs80
- Kashmiri: Rs85
- Pineapple: Rs90

### Fish
- Fish Fry: Rs100
- Fish Curry: Rs100
- Fish Masala: Rs120
- Chilli Fish: Rs130
- Prawns Fry: Rs180

### Dinner/Parotta
- Parotta: Rs15
- Kothu Parotta: Rs70
- Mutton Kaima Parotta: Rs180
- Chicken Dum Paratta: Rs300

### Chinese
- Veg Manchuriyan: Rs100
- Crispy Veg: Rs120
- Chilli Chicken: Rs120
- Dragon Chicken: Rs150
- Shawarma Plate: Rs110

---

## Key Features Explained

### 1. Menu Initialization
The system automatically initializes with all 140+ items from the hotel menu card on startup.

### 2. Search Functionality
- Case-insensitive search
- Matches partial item names
- Works across all categories

### 3. Price Filtering
- Enter minimum and maximum prices
- Returns all items within range
- Useful for budget-conscious customers

### 4. Order Management
- Each order gets a unique ID (auto-increment from 1001)
- Timestamp automatically recorded
- Running total updated as items added/removed
- Prevent duplicate items - quantities updated instead

### 5. User Interface
- Clear prompts and menus
- Formatted tables for easy reading
- Status messages for all actions
- Input validation with error handling

---

## Technical Details

### Java Version
- Java 17+ compatible
- Uses modern Java features (streams, lambdas)

### Key Libraries Used
- `java.util.*` - Collections, Scanner
- `java.time.*` - Date/time handling
- `java.time.format.*` - Date formatting

### Object-Oriented Design
- Encapsulation: Private fields with public methods
- Composition: Order contains OrderItems, Menu contains Categories
- Abstraction: Complex logic hidden in methods
- Single Responsibility: Each class has focused purpose

---

## Future Enhancements

Possible additions:
1. **Database Integration** - Persist menu and orders to database
2. **File I/O** - Save/load menus from files
3. **Customer Profiles** - Track customer orders history
4. **Discounts & Offers** - Apply promotional discounts
5. **Item Ratings** - Customer reviews and ratings
6. **Inventory Management** - Track item availability
7. **GUI Interface** - Swing or JavaFX interface
8. **Multi-language Support** - Hindi, Telugu support
9. **Payment Integration** - Online payment processing
10. **Billing System** - Generate invoices and receipts

---

## Sample Output

```
+========================================+
|  WELCOME TO HOTEL MENU SYSTEM         |
|  Grand Hotel
+========================================+

[OK] Menu initialized with 140 items across 11 categories.

--------------------------------------------------
MAIN MENU
--------------------------------------------------
1. View Full Menu
2. Browse by Category
3. Search Items
4. Filter by Price Range
5. Create/Manage Order
6. View Current Order
7. Exit
--------------------------------------------------

Enter your choice: 1

==============================================================================
                            GRAND HOTEL MENU
==============================================================================

============================================================
        MILK SHAKE & ICE CREAM
============================================================
Vanilla                                    Rs75.00
Strawberry                                 Rs75.00
Chocolate                                  Rs80.00
...
```

---

## Error Handling

The application includes:
- Input validation for numbers
- Exception handling for invalid choices
- Clear error messages for user guidance
- Graceful handling of edge cases (empty orders, etc.)

---

## Files Included

1. **MenuItem.java** - Menu item class
2. **MenuCategory.java** - Category management
3. **Menu.java** - Master menu controller
4. **Order.java** - Order management
5. **HotelMenuSystem.java** - Main application
6. **Compiled .class files** - Ready to run

---

## License & Usage

This is a demonstration project created for educational purposes. 
Feel free to modify and extend it for your needs.

---

## Contact & Support

For questions or modifications, refer to the code comments and structure.
Each class is thoroughly documented with JavaDoc comments.

---

## Version History

- **v1.0** - Initial release with full menu system and order management

---

**Enjoy managing your hotel menu!**
"# Hotel_Menu" 
