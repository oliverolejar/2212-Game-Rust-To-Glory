import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import javax.swing.*;
import java.awt.*;

/**
 * This class tests the GameFrame class using JUnit.
 * 
 * @see GameFrame.java
 * @see CommandsTest.java
 * 
 * @author Arjun Krishnatry
 */
public class GameFrameTest {

    @Test
    public void testSetGlobalBrightness() {
        GameFrame gameFrame = new GameFrame();
        gameFrame.setGlobalBrightness(75);
        assertEquals(75, gameFrame.getGlobalBrightness());

        gameFrame.setGlobalBrightness(0);
        assertEquals(0, gameFrame.getGlobalBrightness());

        gameFrame.setGlobalBrightness(100);
        assertEquals(100, gameFrame.getGlobalBrightness());
    }

    @Test
    public void testEnterInventory() {
        GameFrame gameFrame = new GameFrame();
        Inventory mockInventory = mock(Inventory.class);

        // Call the method
        gameFrame.enterInventory(mockInventory);

        // Verify that the InventoryPanel was added to the main panel
        JPanel mainPanel = (JPanel) gameFrame.getContentPane();
        assertNotNull(mainPanel);
        assertTrue(mainPanel.getComponentCount() > 0);
    }

    @Test
    public void testPlayBackgroundMusic() {
        GameFrame gameFrame = new GameFrame();
        assertDoesNotThrow(() -> gameFrame.setMusicVolume(50));
    }

    @Test
    public void testIsGameTimeAllowed() {
        GameFrame gameFrame = new GameFrame();
        assertDoesNotThrow(() -> gameFrame.isGameTimeAllowed());
    }

    @Test
    public void testSavePlayTimeOnExit() {
        GameFrame gameFrame = new GameFrame();
        assertDoesNotThrow(() -> gameFrame.savePlayTimeOnExit());
    }

    @Test
    public void testStartPlayTimeTracking() {
        GameFrame gameFrame = new GameFrame();
        gameFrame.startPlayTimeTracking();
        assertTrue(gameFrame.getSessionStartTime() > 0);
    }

    /**
     * Main method to run the tests manually.
     * This is useful for debugging or running the tests without a test runner.
     * It prints detailed information about which tests passed or failed.
     * 
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        GameFrameTest test = new GameFrameTest();

        // Array of test methods to run
        Runnable[] tests = {
            () -> test.testSetGlobalBrightness(),
            () -> test.testEnterInventory(),
            () -> test.testPlayBackgroundMusic(),
            () -> test.testIsGameTimeAllowed(),
            () -> test.testSavePlayTimeOnExit(),
            () -> test.testStartPlayTimeTracking()
        };

        // Array of test names corresponding to the test methods
        String[] testNames = {
            "testSetGlobalBrightness",
            "testEnterInventory",
            "testPlayBackgroundMusic",
            "testIsGameTimeAllowed",
            "testSavePlayTimeOnExit",
            "testStartPlayTimeTracking"
        };

        // Run each test and track results
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < tests.length; i++) {
            try {
                tests[i].run(); // Run the test
                System.out.println(testNames[i] + " passed.");
                passed++;
            } catch (AssertionError e) {
                System.err.println(testNames[i] + " failed: " + e.getMessage());
                failed++;
            } catch (Exception e) {
                System.err.println(testNames[i] + " failed with an exception: " + e.getMessage());
                failed++;
            }
        }

        // Print summary
        System.out.println("\nTest Summary:");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
