import java.util.ArrayList;

/**
 * The Inventory class manages the player's inventory, including food items, gift items, and wrenches.
 * It provides methods to add, remove, and retrieve items from the inventory.
 * 
 * @author Arjun Krishnatry
 */
public class Inventory {
    private ArrayList<String> foodItems; // List of food items in the inventory
    private ArrayList<String> giftItems; // List of gift items in the inventory
    private int numWrenches; // Number of wrenches in the inventory

    /**
     * Constructor for the Inventory class.
     * Initializes empty lists for food and gift items and sets the wrench count to 0.
     */
    public Inventory() {
        foodItems = new ArrayList<>();
        giftItems = new ArrayList<>();
        numWrenches = 0;
    }

    /**
     * Adds a food item to the inventory.
     * 
     * @param food The name of the food item to add.
     */
    public void addFoodItem(String food) {
        if (food != null && !food.isEmpty()) {
            foodItems.add(food);
        }
    }

    /**
     * Adds a gift item to the inventory.
     * 
     * @param gift The name of the gift item to add.
     */
    public void addGiftItem(String gift) {
        if (gift != null && !gift.isEmpty()) {
            giftItems.add(gift);
        }
    }

    /**
     * Adds a wrench to the inventory.
     */
    public void addWrench() {
        numWrenches++;
    }

    /**
     * Retrieves the list of food items in the inventory.
     * 
     * @return A copy of the list of food items.
     */
    public ArrayList<String> getFoodItems() {
        return new ArrayList<>(foodItems);
    }

    /**
     * Retrieves the list of gift items in the inventory.
     * 
     * @return A copy of the list of gift items.
     */
    public ArrayList<String> getGiftItems() {
        return new ArrayList<>(giftItems);
    }

    /**
     * Retrieves the number of wrenches in the inventory.
     * 
     * @return The number of wrenches.
     */
    public int getNumWrenches() {
        return numWrenches;
    }

    /**
     * Removes a food item from the inventory.
     * 
     * @param food The name of the food item to remove.
     * @return True if the item was removed, false otherwise.
     */
    public boolean removeFoodItem(String food) {
        return foodItems.remove(food);
    }

    /**
     * Removes a gift item from the inventory.
     * 
     * @param gift The name of the gift item to remove.
     * @return True if the item was removed, false otherwise.
     */
    public boolean removeGiftItem(String gift) {
        return giftItems.remove(gift);
    }

    /**
     * Removes a wrench from the inventory.
     * 
     * @return True if a wrench was removed, false if there were no wrenches.
     */
    public boolean removeWrench() {
        if (numWrenches > 0) {
            numWrenches--;
            return true;
        }
        return false;
    }
}
