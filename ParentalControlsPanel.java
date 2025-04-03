import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import javax.swing.*;


/**
 * Panel for managing parental controls in the game.
 * Allows setting time restrictions and tracking playtime statistics.
 * @author John MacPhie
 */
public class ParentalControlsPanel extends JPanel {
    private GameFrame gameFrame;
    private Image backgroundImage;
    private String previousScreen;
    private PetToJson petToJson;
    private static final String PARENTAL_CONTROLS_KEY = "parentalControls";
    private static final String PLAY_TIME_KEY = "playTime";
    private String timeRestrictions = "None";
    private boolean isAuthenticated = false;
    
    // Time restriction components
    private JSlider startTimeSlider;
    private JSlider endTimeSlider;
    private JLabel startTimeLabel;
    private JLabel endTimeLabel;
    private LocalTime allowedStartTime = LocalTime.of(8, 0); // Default 8:00 AM
    private LocalTime allowedEndTime = LocalTime.of(20, 0);  // Default 8:00 PM
    
    // Play time tracking
    private Map<String, Integer> dailyPlayTimes = new HashMap<>(); // Date -> Minutes played
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private long sessionStartTime = 0;
    
    /**
     * Constructor for the ParentalControlsPanel.
     * Initializes components and loads settings.
     * 
     * @param gameFrame The main game frame.
     * @param previousScreen The previous screen before accessing parental controls.
     */

    public ParentalControlsPanel(GameFrame gameFrame, String previousScreen) {
        this.gameFrame = gameFrame;
        this.previousScreen = previousScreen;
        this.petToJson = new PetToJson();
        
        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Check if password exists and prompt for authentication
        if (!authenticateUser()) {
            // If authentication fails, show only back button
            setLayout(new BorderLayout());
            JButton backButton = new JButton("Back");
            backButton.addActionListener(e -> {
                gameFrame.returnFromParentalControls(previousScreen);
            });
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.setOpaque(false);
            buttonPanel.add(backButton);
            
            add(buttonPanel, BorderLayout.SOUTH);
            return;
        }
        
        // If authenticated, load existing settings
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        timeRestrictions = petToJson.readJsonTimeRestrictions(PARENTAL_CONTROLS_KEY);
        loadAllowedTimes();
        loadPlayTimeData();
        
        // Start tracking this session's play time
        startSessionTimer();

        // Set up the main panel with all controls
        setLayout(new BorderLayout(10, 10));
        
        // Create a panel for the main content with some padding
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Add the time restriction sliders
        JPanel timeRestrictionsPanel = createTimeRestrictionsPanel();
        contentPanel.add(timeRestrictionsPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Create a panel for the buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 10, 10));
        buttonPanel.setOpaque(false);

        // Usage Statistics
        JButton usageStatisticsButton = new JButton("View Usage Statistics");
        usageStatisticsButton.addActionListener(e -> {
            String stats = getUsageStatistics();
            JTextArea textArea = new JTextArea(stats);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(this, scrollPane, "Usage Statistics", JOptionPane.INFORMATION_MESSAGE);
        });

        // Pet Revival button
        JButton petRevivalButton = new JButton("Revive Pet");
        petRevivalButton.addActionListener(e -> {
            // Show a dialog to select a pet slot to revive
            String[] options = {"Slot 1", "Slot 2", "Slot 3"};
            int slotIndex = JOptionPane.showOptionDialog(this,
                "Select a pet slot to revive:",
                "Pet Revival",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
            
            if (slotIndex >= 0) {
                String slotName = "slot" + (slotIndex + 1);
                revivePet(slotName);
                JOptionPane.showMessageDialog(this, "Pet in " + options[slotIndex] + " revived successfully!");
            }
        });

        // Password Management
        JButton changePasswordButton = new JButton("Change Password");
        changePasswordButton.addActionListener(e -> {
            String currentPassword = JOptionPane.showInputDialog(this, "Enter current password:");
            if (currentPassword != null && validatePassword(currentPassword)) {
                String newPassword = JOptionPane.showInputDialog(this, "Enter new password:");
                if (newPassword != null && !newPassword.trim().isEmpty()) {
                    updateParentalControls(newPassword);
                    JOptionPane.showMessageDialog(this, "Password changed successfully!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            // Save session time before returning
            saveCurrentSessionTime();
            gameFrame.returnFromParentalControls(previousScreen);
        });

        // Add buttons to the panel
        buttonPanel.add(usageStatisticsButton);
        buttonPanel.add(petRevivalButton);
        buttonPanel.add(changePasswordButton);
        buttonPanel.add(backButton);

        contentPanel.add(buttonPanel);
        add(contentPanel, BorderLayout.CENTER);
    }
    
    /**
     * Creates the time restrictions panel with sliders
     */
    private JPanel createTimeRestrictionsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Allowed Play Time"));
        
        // Start time slider
        JPanel startTimePanel = new JPanel(new BorderLayout(5, 0));
        startTimePanel.setOpaque(false);
        startTimeLabel = new JLabel(formatTime(allowedStartTime));
        startTimeSlider = new JSlider(0, 1439, timeToMinutes(allowedStartTime));
        startTimeSlider.setOpaque(false);
        startTimeSlider.addChangeListener(e -> {
            int minutes = startTimeSlider.getValue();
            allowedStartTime = minutesToTime(minutes);
            startTimeLabel.setText(formatTime(allowedStartTime));
            
            // Ensure end time is not before start time
            if (timeToMinutes(allowedEndTime) < minutes) {
                endTimeSlider.setValue(minutes);
            }
        });
        
        startTimePanel.add(new JLabel("Start Time: "), BorderLayout.WEST);
        startTimePanel.add(startTimeSlider, BorderLayout.CENTER);
        startTimePanel.add(startTimeLabel, BorderLayout.EAST);
        
        // End time slider
        JPanel endTimePanel = new JPanel(new BorderLayout(5, 0));
        endTimePanel.setOpaque(false);
        endTimeLabel = new JLabel(formatTime(allowedEndTime));
        endTimeSlider = new JSlider(0, 1439, timeToMinutes(allowedEndTime));
        endTimeSlider.setOpaque(false);
        endTimeSlider.addChangeListener(e -> {
            int minutes = endTimeSlider.getValue();
            allowedEndTime = minutesToTime(minutes);
            endTimeLabel.setText(formatTime(allowedEndTime));
            
            // Ensure start time is not after end time
            if (timeToMinutes(allowedStartTime) > minutes) {
                startTimeSlider.setValue(minutes);
            }
        });
        
        endTimePanel.add(new JLabel("End Time: "), BorderLayout.WEST);
        endTimePanel.add(endTimeSlider, BorderLayout.CENTER);
        endTimePanel.add(endTimeLabel, BorderLayout.EAST);
        
        // Apply Button
        JButton applyButton = new JButton("Apply Time Restrictions");
        applyButton.addActionListener(e -> {
            saveAllowedTimes();
            JOptionPane.showMessageDialog(this, "Time restrictions updated!\nAllowed time: " + 
                formatTime(allowedStartTime) + " - " + formatTime(allowedEndTime));
        });
        
        // Add components to panel
        panel.add(startTimePanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(endTimePanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel applyPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        applyPanel.setOpaque(false);
        applyPanel.add(applyButton);
        panel.add(applyPanel);
        
        return panel;
    }
    
    /**
     * Converts LocalTime to minutes since midnight
     */
    private int timeToMinutes(LocalTime time) {
        return time.getHour() * 60 + time.getMinute();
    }
    
    /**
     * Converts minutes since midnight to LocalTime
     */
    private LocalTime minutesToTime(int minutes) {
        int hours = minutes / 60;
        int mins = minutes % 60;
        return LocalTime.of(hours, mins);
    }
    
    /**
     * Formats LocalTime as HH:mm (e.g., "14:30")
     */
    private String formatTime(LocalTime time) {
        return time.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
    
    /**
     * Loads allowed play times from JSON
     */
    private void loadAllowedTimes() {
        String timeSettings = petToJson.readJsonTimeRestrictions(PARENTAL_CONTROLS_KEY);
        if (timeSettings != null && !timeSettings.equals("None")) {
            try {
                String[] times = timeSettings.split("-");
                if (times.length == 2) {
                    allowedStartTime = LocalTime.parse(times[0].trim());
                    allowedEndTime = LocalTime.parse(times[1].trim());
                }
            } catch (Exception e) {
                System.err.println("Error parsing time restrictions: " + e.getMessage());
            }
        }
    }
    
    /**
     * Saves the allowed times to JSON
     */
    private void saveAllowedTimes() {
        String timeRangeStr = formatTime(allowedStartTime) + "-" + formatTime(allowedEndTime);
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        updateParentalControls(savedPassword, timeRangeStr);
    }
    
    /**
     * Checks if current time is within allowed play time
     * @return true if allowed, false if not allowed
     */
    public boolean isTimeAllowed() {
        LocalTime currentTime = LocalTime.now();
        
        // If allowedStartTime is before allowedEndTime (same day range)
        if (allowedStartTime.isBefore(allowedEndTime)) {
            return !currentTime.isBefore(allowedStartTime) && !currentTime.isAfter(allowedEndTime);
        } 
        // If allowedStartTime is after allowedEndTime (overnight range)
        else {
            return !currentTime.isBefore(allowedStartTime) || !currentTime.isAfter(allowedEndTime);
        }
    }
    
    /**
     * Starts the timer for the current play session
     */
    private void startSessionTimer() {
        sessionStartTime = System.currentTimeMillis();
    }
    
    /**
     * Saves the current session's play time
     */
    private void saveCurrentSessionTime() {
    if (sessionStartTime == 0) return;
    
    long sessionEndTime = System.currentTimeMillis();
    
    // Calculate seconds played and convert to minutes (with proper rounding)
    long secondsPlayed = (sessionEndTime - sessionStartTime) / 1000;
    System.out.println("Seconds played in parental controls: " + secondsPlayed);
    
    // Even if less than a minute played, save at least 1 minute
    // Or round up to the nearest minute
    int minutesPlayed = (int) Math.max(1, Math.ceil(secondsPlayed / 60.0));
    System.out.println("Minutes played in parental controls (rounded): " + minutesPlayed);
    
    if (minutesPlayed <= 0) return;
    
    // Get today's date as string
    String today = LocalDate.now().format(DATE_FORMAT);
    
    // Reload the latest data rather than using the cached version
    Map<String, Integer> latestData = petToJson.readJsonPlayTimes(PLAY_TIME_KEY);
    if (latestData == null) {
        latestData = new HashMap<>();
    }
    
    // Add minutes to today's total
    int todayTotal = latestData.getOrDefault(today, 0);
    latestData.put(today, todayTotal + minutesPlayed);
    
    System.out.println("Saving parental controls session time: " + latestData);
    
    // Save updated play time data
    petToJson.updateJsonPlayTimes(PLAY_TIME_KEY, latestData);
    
    // Reset session timer
    sessionStartTime = System.currentTimeMillis();
}
    
    /**
     * Loads play time data from JSON
     */
    private void loadPlayTimeData() {
    System.out.println("Loading play time data");
    
    // Save current session time before loading data, but don't reset the timer
    if (gameFrame != null) {
        // Only save, don't reset the session start time
        long sessionEndTime = System.currentTimeMillis();
        long sessionStartTime = gameFrame.getSessionStartTime();
        
        if (sessionStartTime > 0) {
            long secondsPlayed = (sessionEndTime - sessionStartTime) / 1000;
            int minutesPlayed = (int) Math.max(1, Math.ceil(secondsPlayed / 60.0));
            
            // Get today's date as string
            String today = LocalDate.now().format(DATE_FORMAT);
            
            // Add minutes to today's total (for current display only, don't save yet)
            int todayTotal = dailyPlayTimes.getOrDefault(today, 0);
            dailyPlayTimes.put(today, todayTotal + minutesPlayed);
            
            System.out.println("Added current session time to display data: " + minutesPlayed + " minutes");
        }
    }
    
    // Now load the data from JSON
    dailyPlayTimes = petToJson.readJsonPlayTimes(PLAY_TIME_KEY);
    if (dailyPlayTimes == null) {
        dailyPlayTimes = new HashMap<>();
        System.out.println("No play time data found, created empty map");
    } else {
        System.out.println("Loaded play time data: " + dailyPlayTimes);
    }
}

    
    /**
     * Saves play time data to JSON
     */
    private void savePlayTimeData() {
        // For simplicity, assume the petToJson class can save the JSON map
        // You may need to modify the PetToJson class to handle this
        petToJson.updateJsonPlayTimes(PLAY_TIME_KEY, dailyPlayTimes);
    }
    
    /**
     * Updates parental controls settings
     */
    private void updateParentalControls(String password) {
        String timeRangeStr = formatTime(allowedStartTime) + "-" + formatTime(allowedEndTime);
        updateParentalControls(password, timeRangeStr);
    }
    
    /**
     * Updates parental controls settings with specific time restrictions
     */
    private void updateParentalControls(String password, String timeRestrictions) {
        petToJson.updateJsonPControls(PARENTAL_CONTROLS_KEY, password, timeRestrictions);
        this.timeRestrictions = timeRestrictions;
    }

    /**
     * Authenticates the user with a password
     * @return true if authenticated, false otherwise
     */
    private boolean authenticateUser() {
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        
        // First-time setup - no password exists yet
        if (savedPassword == null || savedPassword.isEmpty() || savedPassword.equals("defaultPassword")) {
            JOptionPane.showMessageDialog(this, 
                "Welcome to Parental Controls! You'll need to set up a password first.",
                "First-time Setup", 
                JOptionPane.INFORMATION_MESSAGE);
            
            String newPassword = JOptionPane.showInputDialog(this, "Please create a password:");
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                updateParentalControls(newPassword, "08:00-20:00");
                JOptionPane.showMessageDialog(this, "Password set successfully!");
                isAuthenticated = true;
                return true;
            } else {
                JOptionPane.showMessageDialog(this, 
                    "A password is required to use Parental Controls.", 
                    "Setup Cancelled", 
                    JOptionPane.WARNING_MESSAGE);
                return false;
            }
        }
        
        // Password exists, need to authenticate
        String enteredPassword = JOptionPane.showInputDialog(this, "Please enter your parental controls password:");
        if (enteredPassword != null && validatePassword(enteredPassword)) {
            isAuthenticated = true;
            return true;
        } else {
            JOptionPane.showMessageDialog(this, 
                "Incorrect password! Access denied.", 
                "Authentication Failed", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    
    
    /**
     * Validate the entered password
     * @param enteredPassword the password that is entered by user to be checked
     */
    public boolean validatePassword(String enteredPassword) {
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        return savedPassword != null && savedPassword.equals(enteredPassword);
    }

    // Get usage statistics
    public String getUsageStatistics() {
    StringBuilder stats = new StringBuilder();
    
    // Load the latest play time data
    loadPlayTimeData();
    
    // Calculate total play time
    int totalMinutes = 0;
    for (int minutes : dailyPlayTimes.values()) {
        totalMinutes += minutes;
    }
    
    // Calculate average daily play time (for days with activity)
    double averageMinutes = 0;
    int daysWithActivity = 0;
    
    for (Map.Entry<String, Integer> entry : dailyPlayTimes.entrySet()) {
        if (entry.getValue() > 0) {
            daysWithActivity++;
        }
    }
    
    if (daysWithActivity > 0) {
        averageMinutes = (double) totalMinutes / daysWithActivity;
    }
    
    // Format the total time
    int totalHours = totalMinutes / 60;
    int remainingMinutes = totalMinutes % 60;
    
    stats.append("Total Play Time: ").append(totalHours).append(" hours ")
         .append(remainingMinutes).append(" minutes\n\n");
    
    stats.append("Average Daily Play Time: ").append(String.format("%.1f", averageMinutes / 60))
         .append(" hours\n\n");
    
    stats.append("Allowed Play Time: ").append(formatTime(allowedStartTime))
         .append(" - ").append(formatTime(allowedEndTime)).append("\n\n");
    
    // Add daily breakdown for the last 7 days
    stats.append("Last 7 Days:\n");
    LocalDate today = LocalDate.now();
    
    for (int i = 6; i >= 0; i--) {
        LocalDate date = today.minusDays(i);
        String dateStr = date.format(DATE_FORMAT);
        int minutes = dailyPlayTimes.getOrDefault(dateStr, 0);
        
        stats.append(date.format(DateTimeFormatter.ofPattern("MMM dd")))
             .append(": ");
             
        if (minutes > 0) {
            stats.append(minutes / 60).append(" hours ")
                 .append(minutes % 60).append(" minutes");
        } else {
            stats.append("No activity");
        }
        
        stats.append("\n");
    }
    
    return stats.toString();
}

    /**
     * Revive a pet from slot
     * @param slotName name of the slot to be revived
     */
    public void revivePet(String slotName) {
        // Load the pet data from the specified slot
        String petType = petToJson.readJsonPetType(slotName);
        String name = petToJson.readJsonName(slotName);
        int playerScore = petToJson.readJsonPlayerScore(slotName);
        
        // Reset the pet's stats
        petToJson.updateJsonPet(
            slotName, 
            petType,
            name,
            50,  // health
            50,  // sleep
            50,  // fullness
            50,  // happiness
            "normal", // state
            playerScore
        );
        
        System.out.println("Pet in " + slotName + " revived successfully!");
    }

    /**
     * Overrides paintComponent to draw the background image
     * @param g The Graphics object to draw on.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}