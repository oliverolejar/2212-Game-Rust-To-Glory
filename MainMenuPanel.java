import java.awt.*;
import javax.swing.*;

public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;

    public MainMenuPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Main layout for this panel
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --------------------------------------------------
        // Top: Credits/team info label in a semi-transparent black box
        // --------------------------------------------------
        JPanel topPanel = StyleSheet.createTransparentPanel();
        topPanel.setLayout(new BorderLayout());

        JLabel topLabel = new JLabel(
            "<html><center>"
            + "<h1 style='color:white;'>Rust to Glory</h1>" // White font for the title
            + "<span style='color:white;'>Created by Team 83: Arjun Krishnaty, Oliver Olejar, John Macphie, Max Tallion, Gian Repaso<br>"
            + "Created Winter 2025 as a part of CS2212 at Western University<br>"
            + "</center></html>",
            SwingConstants.CENTER
        );
        topLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        topLabel.setForeground(Color.WHITE); // Set the font color to white

        topPanel.add(topLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Left Panel: Exit Game and Tutorial buttons
        // --------------------------------------------------
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false); // Make the panel transparent

        JButton exitGameButton = StyleSheet.createStyledButton("Exit Game");
        JButton tutorialButton = StyleSheet.createStyledButton("Tutorial");
        leftPanel.add(exitGameButton, BorderLayout.NORTH);
        leftPanel.add(tutorialButton, BorderLayout.SOUTH);
        add(leftPanel, BorderLayout.WEST);

        // --------------------------------------------------
        // Center Panel: Load Game and New Game buttons
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        centerPanel.setOpaque(false); // Make the panel transparent
        JButton loadGameButton = StyleSheet.createStyledButton("Load Saved Game");
        JButton newGameButton = StyleSheet.createStyledButton("Start a new Truck Journey");
        centerPanel.add(loadGameButton);
        centerPanel.add(newGameButton);
        add(centerPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Right Panel: Settings and Parental Controls buttons
        // --------------------------------------------------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false); // Make the panel transparent

        JButton settingsButton = StyleSheet.createStyledButton("Settings");
        JButton parentalControlsButton = StyleSheet.createStyledButton("Parental Controls");
        JButton creditsButton = StyleSheet.createStyledButton("Credits");

        rightPanel.add(settingsButton);
        rightPanel.add(Box.createVerticalStrut(10)); // Add spacing between buttons
        rightPanel.add(parentalControlsButton);
        leftPanel.add(creditsButton, BorderLayout.SOUTH);

        // Add a "Credits" button to the bottom-right corner of the main screen

        add(rightPanel, BorderLayout.EAST);


        // --------------------------------------------------
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));
        tutorialButton.addActionListener(e -> parentFrame.showScreen("Tutorial"));
        loadGameButton.addActionListener(e -> parentFrame.openingLoadgame());
        newGameButton.addActionListener(e -> parentFrame.showScreen("PetSelection"));
        settingsButton.addActionListener(e -> parentFrame.showScreen("Settings"));
        parentalControlsButton.addActionListener(e -> parentFrame.showParentalControls("MainMenu"));
        creditsButton.addActionListener(e -> parentFrame.showScreen("Credits"));
    }

    // Override paintComponent to draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}