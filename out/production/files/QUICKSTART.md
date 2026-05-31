# QUICK START GUIDE - Hotel Menu System

## Prerequisites
- Java 17 or higher installed
- Terminal/Command Prompt access

---

## Step 1: Compile the Code

### On Windows:
```cmd
javac MenuItem.java MenuCategory.java Menu.java Order.java HotelMenuSystem.java
```

### On Mac/Linux:
```bash
javac MenuItem.java MenuCategory.java Menu.java Order.java HotelMenuSystem.java
```

Or simply:
```bash
javac *.java
```

---

## Step 2: Run the Application

### On Windows/Mac/Linux:
```bash
java HotelMenuSystem
```

---

## Step 3: Using the Application

### Main Menu Options:

**Option 1: View Full Menu**
- Displays all items organized by category
- Shows Rs format prices
- Perfect for browsing everything

**Option 2: Browse by Category**
- Select from 11 food categories
- View items in selected category only
- Great for finding specific types of dishes

**Option 3: Search Items**
- Enter item name (case-insensitive)
- Searches across all items
- Example: Type "Chicken" to find all chicken items

**Option 4: Filter by Price Range**
- Enter minimum price
- Enter maximum price
- Shows all items within that range
- Useful for budget planning

**Option 5: Create/Manage Order**
- Add items with quantities
- Remove items
- Update quantities
- View and complete order
- Each order gets unique ID

**Option 6: View Current Order**
- Shows all items in current order
- Displays quantities and subtotals
- Shows grand total

**Option 7: Exit**
- Closes the application

---

## Common Tasks

### Task 1: Find Chicken Dishes
1. Select Option 3 (Search Items)
2. Type "Chicken"
3. View all chicken items and prices

### Task 2: Find Items Under Rs100
1. Select Option 4 (Filter by Price)
2. Enter minimum: 0
3. Enter maximum: 100
4. Browse affordable items

### Task 3: Create an Order
1. Select Option 5 (Manage Order)
2. Select Option 1 (Add Item)
3. Type item name (e.g., "Chicken Noodles")
4. Enter quantity (e.g., 2)
5. Repeat to add more items
6. Select Option 4 to view order
7. Select Option 5 to complete

### Task 4: Browse Mutton Items
1. Select Option 2 (Browse by Category)
2. Select "Mutton" category
3. View all 4 mutton items

---

## Menu Categories Available

1. **Milk Shake & Ice Cream** (20 items) - Rs75-100
2. **Shakes** (5 items) - Rs80-100
3. **Falooda** (4 items) - Rs150-210
4. **Fresh Limes** (6 items) - Rs20-35
5. **Fruit Salad** (2 items) - Rs80-100
6. **Mutton** (4 items) - Rs80-190
7. **Fish** (9 items) - Rs100-180
8. **Dinner/Parotta** (21 items) - Rs15-300
9. **Chinese** (14 items) - Rs80-160
10. **Fried Rice** (10 items) - Rs80-140
11. **Noodles** (8 items) - Rs80-140

---

## Sample Order Workflow

```
STEP 1: Start Application
java HotelMenuSystem

STEP 2: Select Option 5 (Manage Order)
[OK] New order created with Order ID: 1001

STEP 3: Add Items
- Add "Chicken Noodles" x2
- Add "Fish Curry" x1
- Add "Vanilla" x3

STEP 4: View Order (Option 4)
- Shows all items with quantities
- Calculates subtotals
- Shows grand total

STEP 5: Complete Order (Option 5)
- Order marked as Completed
- Displays full order summary
- Returns to main menu

ORDER EXAMPLE:
ORDER #1001 | Time: 26-05-2026 14:30:45 | Status: Completed
=================================================================
ITEMS:
Chicken Noodles                      x2 = Rs220.00
Fish Curry                           x1 = Rs100.00
Vanilla                              x3 = Rs225.00
-----------------------------------------------------------------
                                TOTAL: Rs545.00
=================================================================
```

---

## Tips & Tricks

1. **Quick Search**: Use partial names (e.g., "Chicken" finds all chicken items)
2. **Price Browsing**: Use Option 4 to find items in your budget
3. **Order Flexibility**: You can add/remove items before completing
4. **Item Names**: Use exact names from the menu for adding to order
5. **Quantity Updates**: Select Option 3 to change quantities without re-adding

---

## Troubleshooting

### Issue: "javac: command not found"
**Solution**: Java is not installed. Download and install Java 17+ from oracle.com

### Issue: "Exception in thread main"
**Solution**: Make sure all 5 .java files are in the same directory before compiling

### Issue: Item not found when adding to order
**Solution**: Use the exact item name (case-insensitive). Try Option 3 to search first

### Issue: Can't complete order
**Solution**: Order must have at least one item. Add items first using Option 1 in order management

---

## File Structure Required

```
YourFolder/
├── MenuItem.java
├── MenuCategory.java
├── Menu.java
├── Order.java
├── HotelMenuSystem.java
└── (compiled .class files will be created here)
```

---

## Practice Exercises

1. **Exercise 1**: Find all items costing exactly Rs80
2. **Exercise 2**: Create order with items totaling Rs500
3. **Exercise 3**: Browse Fish category and find most expensive item
4. **Exercise 4**: Search for "Parotta" and add 3 of them to order
5. **Exercise 5**: Create two separate orders and complete both

---

## Keyboard Shortcuts

- **Ctrl+C**: Exit application (in terminal)
- **Up Arrow**: Recall previous commands (in some terminals)

---

## Next Steps

After getting comfortable with the basic usage:
1. Review the source code in each .java file
2. Try modifying prices or item names
3. Add new menu categories
4. Implement new features (discounts, reservations, etc.)

---

## Support

Refer to README.md for detailed documentation and code structure.

---

**Happy ordering! Enjoy exploring the menu system!**
