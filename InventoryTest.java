import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * This class tests the Inventory class using JUnit.
 * It verifies that food items, gift items, and wrenches are added, removed, 
 * and retrieved correctly.
 * 
 * @see Inventory.java
 * @author Gian Repaso
 */
public class InventoryTest {

    /**
     * Tests that food items are correctly added and retrieved.
     */
    @Test
    public void testAddAndGetFoodItems() {
        Inventory inventory = new Inventory();
        inventory.addFoodItem("Gasoline");
        inventory.addFoodItem("Diesel");
        
        ArrayList<String> foodItems = inventory.getFoodItems();
        assertEquals(2, foodItems.size(), "There should be 2 food items in the inventory");
        assertTrue(foodItems.contains("Gasoline"), "Inventory should contain 'Gasoline'");
        assertTrue(foodItems.contains("Diesel"), "Inventory should contain 'Diesel'");
    }

    /**
     * Tests that a food item can be removed.
     */
    @Test
    public void testRemoveFoodItem() {
        Inventory inventory = new Inventory();
        inventory.addFoodItem("Gasoline");
        assertTrue(inventory.removeFoodItem("Gasoline"), "Removing 'Gasoline' should return true");
        assertFalse(inventory.removeFoodItem("Gasoline"), "Removing 'Gasoline' again should return false");
    }

    /**
     * Tests that gift items are correctly added and retrieved.
     */
    @Test
    public void testAddAndGetGiftItems() {
        Inventory inventory = new Inventory();
        inventory.addGiftItem("Tire Tune-up");
        inventory.addGiftItem("Window Cleaning");
        
        ArrayList<String> giftItems = inventory.getGiftItems();
        assertEquals(2, giftItems.size(), "There should be 2 gift items in the inventory");
        assertTrue(giftItems.contains("Tire Tune-up"), "Inventory should contain 'Tire Tune-up'");
        assertTrue(giftItems.contains("Window Cleaning"), "Inventory should contain 'Window Cleaning'");
    }

    /**
     * Tests that a gift item can be removed.
     */
    @Test
    public void testRemoveGiftItem() {
        Inventory inventory = new Inventory();
        inventory.addGiftItem("Oil Change");
        assertTrue(inventory.removeGiftItem("Oil Change"), "Removing 'Oil Change' should return true");
        assertFalse(inventory.removeGiftItem("Oil Change"), "Removing 'Oil Change' again should return false");
    }

    /**
     * Tests adding and removing wrenches.
     */
    @Test
    public void testAddAndRemoveWrench() {
        Inventory inventory = new Inventory();
        assertEquals(0, inventory.getNumWrenches(), "Initial wrench count should be 0");
        
        inventory.addWrench();
        inventory.addWrench();
        assertEquals(2, inventory.getNumWrenches(), "Wrench count should be 2 after adding two");
        
        assertTrue(inventory.removeWrench(), "Removing a wrench should return true");
        assertEquals(1, inventory.getNumWrenches(), "Wrench count should be 1 after removal");
        
        assertTrue(inventory.removeWrench(), "Removing a wrench should return true");
        assertEquals(0, inventory.getNumWrenches(), "Wrench count should be 0 after removals");
        assertFalse(inventory.removeWrench(), "Removing a wrench when none left should return false");
    }
    
    /**
     * Tests that null or empty items are not added to the inventory.
     */
    @Test
    public void testAddNullOrEmptyItems() {
        Inventory inventory = new Inventory();
        inventory.addFoodItem(null);
        inventory.addFoodItem("");
        inventory.addGiftItem(null);
        inventory.addGiftItem("");
        assertTrue(inventory.getFoodItems().isEmpty(), "Food items list should remain empty when adding null or empty strings");
        assertTrue(inventory.getGiftItems().isEmpty(), "Gift items list should remain empty when adding null or empty strings");
    }
    
    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            new String[] { "--select-class", "InventoryTest", "--class-path", "." }
        );
    }
}



