import java.awt.*;
import javax.swing.*;

public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;

    public MainMenuPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Load your background image here
        // e.g., backgroundImage = new ImageIcon("path/to/your/background.jpg").getImage();
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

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
        leftPanel.setOpaque(false);  // Make panel transparent so background shows through

        JButton exitGameButton = new JButton("Exit Game");
        JButton tutorialButton = new JButton("Tutorial");
        leftPanel.add(exitGameButton, BorderLayout.NORTH);
        leftPanel.add(tutorialButton, BorderLayout.SOUTH);
        add(leftPanel, BorderLayout.WEST);

        // --------------------------------------------------
        // Center Panel: two large buttons side by side
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        centerPanel.setOpaque(false); // Also transparent
        JButton loadGameButton = new JButton("Load Saved Game");
        JButton newGameButton = new JButton("Start a new Truck Journey");
        centerPanel.add(loadGameButton);
        centerPanel.add(newGameButton);
        add(centerPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Right Panel: Parental Controls at the top
        // --------------------------------------------------
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        JButton parentalControlsButton = new JButton("Parental Controls");
        JButton settingsButton = new JButton("Settings");

        rightPanel.add(parentalControlsButton, BorderLayout.NORTH);
<<<<<<< HEAD
=======
        rightPanel.add(settingsButton, BorderLayout.SOUTH);

>>>>>>> 721023bea795c3540f7999446b7fcbb6a85fcce3
        add(rightPanel, BorderLayout.EAST);

        // --------------------------------------------------
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));
        tutorialButton.addActionListener(e -> parentFrame.showScreen("Tutorial"));
        loadGameButton.addActionListener(e -> LoadGame());
        newGameButton.addActionListener(e -> NewGame());
<<<<<<< HEAD
        parentalControlsButton.addActionListener(e -> parentFrame.showScreen("ParentalControls"));
=======

        parentalControlsButton.addActionListener(e -> {
            // Switch to a Parental Controls screen (make sure you have "ParentalControls" added in GameFrame)
            parentFrame.showScreen("ParentalControls");
        });

        settingsButton.addActionListener(e -> {
            // Switch to the Settings screen
            parentFrame.showScreen("Settings");
        });
>>>>>>> 721023bea795c3540f7999446b7fcbb6a85fcce3
    }

    // -------------------------------------------------------------------
    // Override paintComponent to draw the background image
    // -------------------------------------------------------------------
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            // Scale the image to fill the panel, if desired
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    // -------------------------------------------------------------------
    // Methods from your existing code
    // -------------------------------------------------------------------
    public void NewGame() {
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

    public void enterTutorial() { /* ... */ }
    public void enterParentalControls() { /* ... */ }
    public void enterSettings() { /* ... */ }
}