import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class tests commands using Junit
 * @see Commands.java
 * @author Oliver Olejar
 */
public class CommandsTest {
    
    @Test
    public void testDeadStateUpdate(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 0, 100, 100, 100, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.UpdateState();
        assertTrue(pet.getState().equals("dead"));
    }

    @Test
    public void testSleepingStateUpdate(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 0, 100, 100, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.UpdateState();
        assertTrue(pet.getState().equals("sleeping"));
    }

    @Test
    public void testHappyStateUpdate(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 100, 100, 85, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.UpdateState();
        assertTrue(pet.getState().equals("happy"));
    }

    @Test
    public void testMadStateUpdate(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 100, 100, 34, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.UpdateState();
        assertTrue(pet.getState().equals("mad"));
    }

    @Test
    public void testGoToBedDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 1, 100, 100, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.goToBed();
        assertTrue(pet.getSleep() > 75);
    }

    @Test
    public void testFeedDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 100, 1, 100, "normal", 0);
        Inventory inventory = new Inventory();
        inventory.addFoodItem("Gasoline");
        Commands commands = new Commands(pet, inventory);
        commands.feed();
        assertTrue(pet.getFullness() > 25);
    }

    @Test
    public void testGiveGiftDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 100, 100, 1, "normal", 0);
        Inventory inventory = new Inventory();
        inventory.addGiftItem("Window Cleaning");
        Commands commands = new Commands(pet, inventory);
        commands.giveGift();
        assertTrue(pet.getHappiness() > 50);
    }

    @Test
    public void testTakeToMechanicDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 50, 100, 100, 100, "normal", 0);
        Inventory inventory = new Inventory();
        inventory.addWrench();
        Commands commands = new Commands(pet, inventory);
        commands.takeToMechanic();
        assertTrue(pet.getHealth() == 100);
    }

    @Test
    public void testPlayDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 100, 100, 100, 1, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.play();
        assertTrue(pet.getHappiness() > 1);
    }

    @Test
    public void testExerciseDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 1, 100, 100, 1, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.exercise();
        assertTrue(pet.getHappiness() > 1 && pet.getHealth() > 1);
    }

    @Test
    public void testWashDeliveryTruck(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 1, 100, 100, 1, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.wash();
        assertTrue(pet.getHappiness() > 1 && pet.getHealth() > 1);
    }

    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            "--select-class", "CommandsTest",
            "--class-path", "."
        );
    }
}
