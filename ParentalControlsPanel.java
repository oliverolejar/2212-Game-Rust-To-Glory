import java.awt.*;
import javax.swing.*;

public class ParentalControlsPanel extends JPanel {
    private GameFrame gameFrame;
    private Image backgroundImage;
    private String previousScreen;
    private PetToJson petToJson;
    private static final String PARENTAL_CONTROLS_KEY = "parentalControls";
    private String timeRestrictions = "None";

    public ParentalControlsPanel(GameFrame gameFrame, String previousScreen) {
        this.gameFrame = gameFrame;
        this.previousScreen = previousScreen;
        this.petToJson = new PetToJson();

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        
        // Load existing settings if available
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        timeRestrictions = petToJson.readJsonTimeRestrictions(PARENTAL_CONTROLS_KEY);

        setLayout(new GridLayout(5, 1, 10, 10));

        // Time Restrictions
        JButton timeRestrictionsButton = new JButton("Set Time Restrictions");
        timeRestrictionsButton.addActionListener(e -> {
            String restrictions = JOptionPane.showInputDialog(this, "Enter time restrictions:", timeRestrictions);
            if (restrictions != null && !restrictions.trim().isEmpty()) {
                timeRestrictions = restrictions;
                petToJson.updateJsonPControls(PARENTAL_CONTROLS_KEY, savedPassword, timeRestrictions);
                JOptionPane.showMessageDialog(this, "Time restrictions set!");
            }
        });

        // Usage Statistics
        JButton usageStatisticsButton = new JButton("View Usage Statistics");
        usageStatisticsButton.addActionListener(e -> {
            String stats = getUsageStatistics();
            JOptionPane.showMessageDialog(this, stats);
        });

        // Pet Revival button (now separated from pet object)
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
            String newPassword = JOptionPane.showInputDialog(this, "Enter new password:");
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                petToJson.updateJsonPControls(PARENTAL_CONTROLS_KEY, newPassword, timeRestrictions);
                JOptionPane.showMessageDialog(this, "Password changed successfully!");
            }
        });

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            gameFrame.returnFromParentalControls(previousScreen);
        });

        // Add buttons to the panel
        add(timeRestrictionsButton);
        add(usageStatisticsButton);
        add(petRevivalButton);
        add(changePasswordButton);
        add(backButton);
    }

    // Validate the entered password
    public boolean validatePassword(String enteredPassword) {
        String savedPassword = petToJson.readJsonPassword(PARENTAL_CONTROLS_KEY);
        return savedPassword != null && savedPassword.equals(enteredPassword);
    }

    // Get usage statistics (placeholder logic)
    public String getUsageStatistics() {
        // Replace with actual logic to calculate usage statistics
        return "Total Playtime: 10 hours\nAverage Playtime: 1 hour/day";
    }

    // Revive a pet by slot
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
            100,  // health
            100,  // sleep
            100,  // fullness
            100,  // happiness
            "happy", // state
            playerScore
        );
        
        System.out.println("Pet in " + slotName + " revived successfully!");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}