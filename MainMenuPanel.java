import java.awt.*;
import javax.swing.*;


public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;

    public MainMenuPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Main layout for this panel
        setLayout(new BorderLayout(20, 20));
        // Add some padding around edges
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --------------------------------------------------
        // Top: Credits/team info label
        // --------------------------------------------------
        JLabel topLabel = new JLabel(
            "<html><center>"
            + "Created by Team 83: Arjun Krishnaty, Oliver Olegir, John Macphie, Max Tallion, Gian Repaso<br>"
            + "Created Fall 2025 as a part of CS2212 at Western University"
            + "</center></html>",
            SwingConstants.CENTER
        );
        topLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(topLabel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Left Panel: place Exit Game (top) and Tutorial (bottom)
        // --------------------------------------------------
        JPanel leftPanel = new JPanel(new BorderLayout());
        // A little vertical gap
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        JButton exitGameButton = new JButton("Exit Game");
        JButton tutorialButton = new JButton("Tutorial");

        // Put "Exit Game" at the top
        leftPanel.add(exitGameButton, BorderLayout.NORTH);
        // Put "Tutorial" at the bottom
        leftPanel.add(tutorialButton, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.WEST);

        // --------------------------------------------------
        // Center Panel: two large buttons side by side
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        JButton loadGameButton = new JButton("Load Saved Game");
        JButton newGameButton = new JButton("Start a new Truck Journey");

        centerPanel.add(loadGameButton);
        centerPanel.add(newGameButton);

        add(centerPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Right Panel: Parental Controls at the top
        // --------------------------------------------------
        JPanel rightPanel = new JPanel(new BorderLayout());
        JButton parentalControlsButton = new JButton("Parental Controls");
        JButton settingsButton = new JButton("Settings");

        rightPanel.add(parentalControlsButton, BorderLayout.NORTH);
        rightPanel.add(settingsButton, BorderLayout.SOUTH);

        add(rightPanel, BorderLayout.EAST);

        // --------------------------------------------------
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));

        tutorialButton.addActionListener(e -> {
            // Switch to a Tutorial screen (make sure you have "Tutorial" added in GameFrame)
            parentFrame.showScreen("Tutorial");
        });

        loadGameButton.addActionListener(e -> LoadGame());

        newGameButton.addActionListener(e -> NewGame());

        parentalControlsButton.addActionListener(e -> {
            // Switch to a Parental Controls screen (make sure you have "ParentalControls" added in GameFrame)
            parentFrame.showScreen("ParentalControls");
        });

        settingsButton.addActionListener(e -> {
            // Switch to the Settings screen
            parentFrame.showScreen("Settings");
        });
    }

    // -------------------------------------------------------------------
    // Methods from your existing code, adapted to a JPanel context
    // -------------------------------------------------------------------

    public void NewGame() {
        // Simply switch to the Pet Selection panel
        parentFrame.showScreen("PetSelection");
    }

    public void LoadGame() {
        // Implement load game functionality
    }

    public String ChoosePet() {
        String[] options = {"Delivery Truck", "Tow Truck", "Monster Truck"};
        int choice = JOptionPane.showOptionDialog(
            this,
            "Choose your pet:",
            "Pet Selection",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );
        if (choice >= 0) {
            return options[choice];
        }
        return null;
    }

    // If you ever need them:
    public void enterTutorial() { /* ... */ }
    public void enterParentalControls() { /* ... */ }
    public void enterSettings() { /* ... */ }
}