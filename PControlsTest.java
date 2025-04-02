import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;

import java.awt.Image;
import java.awt.Graphics;

public class PControlsTest {
    // This class tests the ParentalControlsPanel class using Junit
    // @see ParentalControlsPanel.java
    // @author John MacPhie

    private ParentalControlsPanel parentalControlsPanel;
    private GameFrame mockGameFrame;
    private PetToJson mockPetToJson;

    @BeforeEach
    public void setUp() {
        mockGameFrame = mock(GameFrame.class);
        mockPetToJson = mock(PetToJson.class);  

        parentalControlsPanel = new TestParentalControlsPanel(mockGameFrame, "MainMenu");
    }
    
    private class TestParentalControlsPanel extends ParentalControlsPanel {
        public TestParentalControlsPanel(GameFrame gameFrame, String previousScreen) {
            super(gameFrame, previousScreen);
            this.petToJson = mockPetToJson;
        }
        
        // Override methods that would show dialog boxes
        @Override
        protected boolean authenticateUser() {
            return true; // Always authenticate in tests
        }
        
        // Override paint component to avoid UI issues in tests
        @Override
        protected void paintComponent(Graphics g) {
            // Do nothing
        }
    }



    @Test
    @DisplayName("Test validatePassword success")
    void testValidatePasswordSuccess() {
        // Setup
        when(mockPetToJson.readJsonPassword("parentalControls")).thenReturn("correctPassword");
        
        // Test
        boolean result = parentalControlsPanel.validatePassword("correctPassword");
        
        // Verify
        assertTrue(result, "Password validation should succeed with correct password");
    }
    
    @Test
    @DisplayName("Test validatePassword failure")
    void testValidatePasswordFailure() {
        // Setup
        when(mockPetToJson.readJsonPassword("parentalControls")).thenReturn("correctPassword");
        
        // Test
        boolean result = parentalControlsPanel.validatePassword("wrongPassword");
        
        // Verify
        assertFalse(result, "Password validation should fail with incorrect password");
    }

    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            "--select-class", "PControlsTest",
            "--class-path", "."
        );
    }
}
