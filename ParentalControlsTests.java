import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.MockedStatic;

import java.time.LocalTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.swing.JOptionPane;

import java.awt.Graphics;

public class ParentalControlsTests {
    
    private ParentalControlsPanel parentalControlsPanel;
    private GameFrame mockGameFrame;
    private PetToJson mockPetToJson;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @BeforeEach
    public void setUp() {
        mockGameFrame = mock(GameFrame.class);
        mockPetToJson = mock(PetToJson.class);  

        parentalControlsPanel = new TestParentalControlsPanel(mockGameFrame, "MainMenu");
    }
    
    private class TestParentalControlsPanel extends ParentalControlsPanel {
        public TestParentalControlsPanel(GameFrame gameFrame, String previousScreen) {
            super(gameFrame, previousScreen);
            
            // Use reflection to set the petToJson field
            try {
                Field field = ParentalControlsPanel.class.getDeclaredField("petToJson");
                field.setAccessible(true);
                field.set(this, mockPetToJson);
                
                // Set isAuthenticated to true
                Field authenticatedField = ParentalControlsPanel.class.getDeclaredField("isAuthenticated");
                authenticatedField.setAccessible(true);
                authenticatedField.set(this, true);
            } catch (Exception e) {
                throw new RuntimeException("Failed to set fields via reflection", e);
            }
        }
        
        // Expose these methods for testing
        public void setAllowedStartTime(LocalTime time) {
            try {
                Field field = ParentalControlsPanel.class.getDeclaredField("allowedStartTime");
                field.setAccessible(true);
                field.set(this, time);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        public void setAllowedEndTime(LocalTime time) {
            try {
                Field field = ParentalControlsPanel.class.getDeclaredField("allowedEndTime");
                field.setAccessible(true);
                field.set(this, time);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        public void setDailyPlayTimes(Map<String, Integer> playTimes) {
            try {
                Field field = ParentalControlsPanel.class.getDeclaredField("dailyPlayTimes");
                field.setAccessible(true);
                field.set(this, playTimes);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        public void setSessionStartTime(long time) {
            try {
                Field field = ParentalControlsPanel.class.getDeclaredField("sessionStartTime");
                field.setAccessible(true);
                field.set(this, time);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        // Override methods that would cause UI issues in tests
        @Override
        protected void paintComponent(Graphics g) {
            // Do nothing
        }
    }

    /**
     * Test 1: Time Allowed Tests
     */
    @Test
    @DisplayName("Test isTimeAllowed when current time is within allowed range")
    void testIsTimeAllowed_WithinAllowedTime() {
        // Setup - mock the current time to be 14:00 (2 PM)
        TestParentalControlsPanel testPanel = (TestParentalControlsPanel) parentalControlsPanel;
        testPanel.setAllowedStartTime(LocalTime.of(8, 0)); // 8 AM
        testPanel.setAllowedEndTime(LocalTime.of(20, 0));  // 8 PM
        
        // Create the fixed time outside the mockStatic block
        LocalTime fixedTime = LocalTime.of(14, 0);
        
        try (MockedStatic<LocalTime> mockedLocalTime = mockStatic(LocalTime.class)) {
            // Mock LocalTime.now() to return our fixed time
            mockedLocalTime.when(LocalTime::now).thenReturn(fixedTime);
            
            // Test
            boolean result = parentalControlsPanel.isTimeAllowed();
            
            // Verify
            assertTrue(result, "Time should be allowed when current time is within allowed range");
        }
    }
    
    @Test
    @DisplayName("Test isTimeAllowed when current time is outside allowed range")
    void testIsTimeAllowed_OutsideAllowedTime() {
        // Setup - mock the current time to be 22:00 (10 PM)
        TestParentalControlsPanel testPanel = (TestParentalControlsPanel) parentalControlsPanel;
        testPanel.setAllowedStartTime(LocalTime.of(8, 0)); // 8 AM
        testPanel.setAllowedEndTime(LocalTime.of(20, 0));  // 8 PM
        
        // Create the fixed time outside the mockStatic block
        LocalTime fixedTime = LocalTime.of(22, 0);
        
        try (MockedStatic<LocalTime> mockedLocalTime = mockStatic(LocalTime.class)) {
            // Mock LocalTime.now() to return our fixed time
            mockedLocalTime.when(LocalTime::now).thenReturn(fixedTime);
            
            // Test
            boolean result = parentalControlsPanel.isTimeAllowed();
            
            // Verify
            assertFalse(result, "Time should not be allowed when current time is outside allowed range");
        }
    }
    
    @Test
    @DisplayName("Test isTimeAllowed with overnight time range")
    void testIsTimeAllowed_OvernightRange() {
        // Setup - mock the current time to be 23:00 (11 PM)
        TestParentalControlsPanel testPanel = (TestParentalControlsPanel) parentalControlsPanel;
        testPanel.setAllowedStartTime(LocalTime.of(22, 0)); // 10 PM
        testPanel.setAllowedEndTime(LocalTime.of(6, 0));    // 6 AM (next day)
        
        // Create the fixed time outside the mockStatic block
        LocalTime fixedTime = LocalTime.of(23, 0);
        
        try (MockedStatic<LocalTime> mockedLocalTime = mockStatic(LocalTime.class)) {
            // Mock LocalTime.now() to return our fixed time
            mockedLocalTime.when(LocalTime::now).thenReturn(fixedTime);
            
            // Test
            boolean result = parentalControlsPanel.isTimeAllowed();
            
            // Verify
            assertTrue(result, "Time should be allowed when current time is within overnight range");
        }
    }

    /**
     * Test 3: Pet Revival Tests
     */
    @Test
    @DisplayName("Test revivePet updates pet stats correctly")
    void testRevivePet() {
        // Setup
        String slotName = "slot1";
        String petType = "delivery_truck";
        String petName = "Truckie";
        int playerScore = 100;
        
        when(mockPetToJson.readJsonPetType(slotName)).thenReturn(petType);
        when(mockPetToJson.readJsonName(slotName)).thenReturn(petName);
        when(mockPetToJson.readJsonPlayerScore(slotName)).thenReturn(playerScore);
        
        // Mock JOptionPane to prevent dialogs
        try (MockedStatic<JOptionPane> mockedJOptionPane = mockStatic(JOptionPane.class)) {
            mockedJOptionPane.when(() -> JOptionPane.showMessageDialog(any(), any())).then(invocation -> null);
            
            // Test
            parentalControlsPanel.revivePet(slotName);
            
            // Verify
            verify(mockPetToJson).updateJsonPet(
                eq(slotName),
                eq(petType),
                eq(petName),
                eq(50),  // health
                eq(50),  // sleep
                eq(50),  // fullness
                eq(50),  // happiness
                eq("normal"), // state
                eq(playerScore)
            );
        }
    }
    
    /**
     * Test 4: Play Time Tracking Tests
     */
    @Test
    @DisplayName("Test play time tracking saves session time correctly")
    void testPlayTimeTracking() throws Exception {
        // Setup
        TestParentalControlsPanel testPanel = (TestParentalControlsPanel) parentalControlsPanel;
        
        // Set session start time to 5 minutes ago
        long currentTime = System.currentTimeMillis();
        long fiveMinutesAgo = currentTime - (5 * 60 * 1000);
        testPanel.setSessionStartTime(fiveMinutesAgo);
        
        // Mock the play time data
        Map<String, Integer> mockPlayTimes = new HashMap<>();
        String today = LocalDate.now().format(DATE_FORMAT);
        mockPlayTimes.put(today, 30); // 30 minutes already played today
        when(mockPetToJson.readJsonPlayTimes(anyString())).thenReturn(mockPlayTimes);
        
        // Get the saveCurrentSessionTime method using reflection
        Method saveCurrentSessionTimeMethod = ParentalControlsPanel.class.getDeclaredMethod("saveCurrentSessionTime");
        saveCurrentSessionTimeMethod.setAccessible(true);
        
        // Test - call the private method
        saveCurrentSessionTimeMethod.invoke(parentalControlsPanel);
        
        // Expected result: Should add at least 5 minutes to today's total (30 + 5 = 35)
        Map<String, Integer> expectedPlayTimes = new HashMap<>(mockPlayTimes);
        expectedPlayTimes.put(today, 35); // At least 35 minutes
        
        // Verify
        verify(mockPetToJson).updateJsonPlayTimes(eq("playTime"), argThat(map -> {
            Integer savedMinutes = map.get(today);
            // Should be at least 35 minutes (could be 36 due to rounding)
            return savedMinutes >= 35;
        }));
    }
    
    /**
     * Test 5: Usage Statistics Tests
     */
    @Test
    @DisplayName("Test getUsageStatistics formats data correctly")
    void testGetUsageStatistics() {
        // Setup
        TestParentalControlsPanel testPanel = (TestParentalControlsPanel) parentalControlsPanel;
        
        // Set time restrictions
        testPanel.setAllowedStartTime(LocalTime.of(9, 0));
        testPanel.setAllowedEndTime(LocalTime.of(17, 30));
        
        // Create mock play time data
        Map<String, Integer> mockPlayTimes = new HashMap<>();
        LocalDate today = LocalDate.now();
        
        // Add data for the last 7 days
        mockPlayTimes.put(today.format(DATE_FORMAT), 120); // 2 hours today
        mockPlayTimes.put(today.minusDays(1).format(DATE_FORMAT), 90); // 1.5 hours yesterday
        mockPlayTimes.put(today.minusDays(2).format(DATE_FORMAT), 60); // 1 hour 2 days ago
        
        // Set the mock data
        testPanel.setDailyPlayTimes(mockPlayTimes);
        when(mockPetToJson.readJsonPlayTimes(anyString())).thenReturn(mockPlayTimes);
        
        // Mock JOptionPane to prevent any dialogs
        try (MockedStatic<JOptionPane> mockedJOptionPane = mockStatic(JOptionPane.class)) {
            mockedJOptionPane.when(() -> JOptionPane.showMessageDialog(any(), any(), any(), anyInt())).then(invocation -> null);
            
            // Test
            String statistics = parentalControlsPanel.getUsageStatistics();
            
            // Verify
            assertNotNull(statistics, "Statistics should not be null");
            assertTrue(statistics.contains("Total Play Time: 4 hours 30 minutes"), 
                "Statistics should show correct total play time");
            assertTrue(statistics.contains("Average Daily Play Time: 1.5 hours"), 
                "Statistics should show correct average play time");
            assertTrue(statistics.contains("Allowed Play Time: 09:00 - 17:30"), 
                "Statistics should show correct allowed play time");
            assertTrue(statistics.contains("Last 7 Days:"), 
                "Statistics should include daily breakdown");
        }
    }

    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            "--select-class", "ParentalControlsTests",
            "--class-path", "."
        );
    }
}