import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import javax.swing.*;
import java.awt.*;

/**
 * This class tests the SettingsPanel class using JUnit.
 * 
 * @see SettingsPanel.java
 * @see GameFrame.java
 * 
 * @author Arjun Krishnatry
 */
public class SettingsTest {

    @Test
    public void testVolumeSliderUpdatesGameFrameVolume() {
        // Mock the GameFrame
        GameFrame mockGameFrame = mock(GameFrame.class);

        // Create the SettingsPanel
        SettingsPanel settingsPanel = new SettingsPanel(mockGameFrame, "MainMenu");

        // Find the volume slider
        JSlider volumeSlider = findSlider(settingsPanel, "Volume:");
        assertNotNull(volumeSlider);

        // Simulate changing the volume slider
        volumeSlider.setValue(75);
        verify(mockGameFrame).setMusicVolume(75);

        volumeSlider.setValue(30);
        verify(mockGameFrame).setMusicVolume(30);
    }

    @Test
    public void testBrightnessSliderUpdatesGameFrameBrightness() {
        // Mock the GameFrame
        GameFrame mockGameFrame = mock(GameFrame.class);

        // Create the SettingsPanel
        SettingsPanel settingsPanel = new SettingsPanel(mockGameFrame, "MainMenu");

        // Find the brightness slider
        JSlider brightnessSlider = findSlider(settingsPanel, "Brightness:");
        assertNotNull(brightnessSlider);

        // Simulate changing the brightness slider
        brightnessSlider.setValue(80);
        verify(mockGameFrame).setGlobalBrightness(80);

        brightnessSlider.setValue(40);
        verify(mockGameFrame).setGlobalBrightness(40);
    }

    @Test
    public void testResetButtonResetsSettingsToDefault() {
        // Mock the GameFrame
        GameFrame mockGameFrame = mock(GameFrame.class);

        // Create the SettingsPanel
        SettingsPanel settingsPanel = new SettingsPanel(mockGameFrame, "MainMenu");

        // Find the Reset button
        JButton resetButton = findButton(settingsPanel, "Reset");
        assertNotNull(resetButton);

        // Simulate clicking the Reset button
        resetButton.doClick();

        // Verify that the sliders are reset to default values (50)
        JSlider volumeSlider = findSlider(settingsPanel, "Volume:");
        JSlider brightnessSlider = findSlider(settingsPanel, "Brightness:");
        assertNotNull(volumeSlider);
        assertNotNull(brightnessSlider);

        assertEquals(50, volumeSlider.getValue());
        assertEquals(50, brightnessSlider.getValue());
    }

    @Test
    public void testBackButtonNavigatesToPreviousScreen() {
        // Mock the GameFrame
        GameFrame mockGameFrame = mock(GameFrame.class);

        // Create the SettingsPanel
        SettingsPanel settingsPanel = new SettingsPanel(mockGameFrame, "MainMenu");

        // Find the Back button
        JButton backButton = findButton(settingsPanel, "Back");
        assertNotNull(backButton);

        // Simulate clicking the Back button
        backButton.doClick();
        verify(mockGameFrame).showScreen("MainMenu");
    }

    /**
     * Helper method to find a slider by its label text.
     * 
     * @param panel The panel containing the slider.
     * @param labelText The text of the label associated with the slider.
     * @return The JSlider if found, or null if not found.
     */
    private JSlider findSlider(JPanel panel, String labelText) {
        for (Component component : panel.getComponents()) {
            if (component instanceof JPanel) {
                JSlider slider = findSlider((JPanel) component, labelText);
                if (slider != null) {
                    return slider;
                }
            } else if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                if (label.getText() != null && label.getText().equals(labelText)) {
                    int index = panel.getComponentZOrder(label) + 1;
                    if (index < panel.getComponentCount() && panel.getComponent(index) instanceof JSlider) {
                        return (JSlider) panel.getComponent(index);
                    }
                }
            }
        }
        return null;
    }

    /**
     * Helper method to find a button by its text.
     * 
     * @param panel The panel containing the button.
     * @param buttonText The text of the button to find.
     * @return The JButton if found, or null if not found.
     */
    private JButton findButton(JPanel panel, String buttonText) {
        for (Component component : panel.getComponents()) {
            if (component instanceof JPanel) {
                JButton button = findButton((JPanel) component, buttonText);
                if (button != null) {
                    return button;
                }
            } else if (component instanceof JButton) {
                JButton button = (JButton) component;
                if (button.getText() != null && button.getText().equals(buttonText)) {
                    return button;
                }
            }
        }
        return null;
    }

    /**
     * Main method to run the tests manually.
     * This is useful for debugging or running the tests without a test runner.
     * 
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        SettingsTest test = new SettingsTest();

        // Array of test methods to run
        Runnable[] tests = {
            () -> test.testVolumeSliderUpdatesGameFrameVolume(),
            () -> test.testBrightnessSliderUpdatesGameFrameBrightness(),
            () -> test.testResetButtonResetsSettingsToDefault(),
            () -> test.testBackButtonNavigatesToPreviousScreen()
        };

        // Array of test names corresponding to the test methods
        String[] testNames = {
            "testVolumeSliderUpdatesGameFrameVolume",
            "testBrightnessSliderUpdatesGameFrameBrightness",
            "testResetButtonResetsSettingsToDefault",
            "testBackButtonNavigatesToPreviousScreen"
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
