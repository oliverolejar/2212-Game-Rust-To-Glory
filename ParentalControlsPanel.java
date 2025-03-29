import java.awt.*;
import javax.swing.*;

public class ParentalControlsPanel extends JPanel {
    private ParentalControls parentalControls;

    public ParentalControlsPanel(ParentalControls parentalControls, Pet pet) {
        this.parentalControls = parentalControls;

        setLayout(new GridLayout(4, 1, 10, 10));

        // Time Restrictions
        JButton timeRestrictionsButton = new JButton("Set Time Restrictions");
        timeRestrictionsButton.addActionListener(e -> {
            String restrictions = JOptionPane.showInputDialog(this, "Enter time restrictions:");
            if (restrictions != null && !restrictions.trim().isEmpty()) {
                parentalControls.setTimeRestrictions(restrictions);
                JOptionPane.showMessageDialog(this, "Time restrictions set!");
            }
        });

        // Usage Statistics
        JButton usageStatisticsButton = new JButton("View Usage Statistics");
        usageStatisticsButton.addActionListener(e -> {
            String stats = parentalControls.getUsageStatistics();
            JOptionPane.showMessageDialog(this, stats);
        });

        // Pet Revival
        JButton petRevivalButton = new JButton("Revive Pet");
        petRevivalButton.addActionListener(e -> {
            parentalControls.revivePet(pet);
            JOptionPane.showMessageDialog(this, "Pet revived successfully!");
        });

        // Password Management
        JButton changePasswordButton = new JButton("Change Password");
        changePasswordButton.addActionListener(e -> {
            String newPassword = JOptionPane.showInputDialog(this, "Enter new password:");
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                parentalControls.setPassword(newPassword);
                JOptionPane.showMessageDialog(this, "Password changed successfully!");
            }
        });

        // Add buttons to the panel
        add(timeRestrictionsButton);
        add(usageStatisticsButton);
        add(petRevivalButton);
        add(changePasswordButton);
    }
}