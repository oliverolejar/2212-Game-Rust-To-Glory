import java.awt.*;
import javax.swing.*;

public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;

    public MainMenuPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Load your background image here
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Main layout for this panel
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --------------------------------------------------
        // Top: Credits/team info label in a semi-transparent black box
        // --------------------------------------------------
        JPanel topPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw a semi-transparent black background
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(0, 0, 0, 128)); // Black with 50% transparency (alpha = 128)
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }            private JButton createStyledButton(String text) {
                JButton button = new JButton(text);
                button.setBackground(new Color(0, 0, 0, 128)); // Black with 50% transparency
                button.setForeground(Color.WHITE); // White text
                button.setFocusPainted(false); // Remove focus border
                button.setBorder(BorderFactory.createLineBorder(Color.WHITE)); // Add a white border
                button.setFont(new Font("Arial", Font.BOLD, 14)); // Set font
                button.setContentAreaFilled(true); // Ensure the background is painted
                button.setOpaque(true); // Make the button opaque to show the background
                return button;
            }
        };
        topPanel.setOpaque(false); // Make the panel non-opaque to allow custom painting
        topPanel.setLayout(new BorderLayout()); // Use BorderLayout for proper alignment

        JLabel topLabel = new JLabel(
            "<html><center>"
            + "<h1 style='color:white;'>Rust to Glory</h1>" // White font for the title
            + "<span style='color:white;'>Created by Team 83: Arjun Krishnaty, Oliver Olegir, John Macphie, Max Tallion, Gian Repaso<br>"
            + "Created Fall 2025 as a part of CS2212 at Western University<br>"
            + "Music by FASSounds on Pixabay</span><br>"
            + "</center></html>",
            SwingConstants.CENTER
        );
        topLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        topLabel.setForeground(Color.WHITE); // Set the font color to white

        topPanel.add(topLabel, BorderLayout.CENTER); // Add the label to the panel
        add(topPanel, BorderLayout.NORTH); // Add the panel to the top of the main layout

// Left Panel: Exit Game and Tutorial buttons
JPanel leftPanel = new JPanel(new BorderLayout());
leftPanel.setOpaque(false); // Make the panel transparent

JButton exitGameButton = createStyledButton("Exit Game");
JButton tutorialButton = createStyledButton("Tutorial");
leftPanel.add(exitGameButton, BorderLayout.NORTH);
leftPanel.add(tutorialButton, BorderLayout.SOUTH);
add(leftPanel, BorderLayout.WEST);

// Center Panel: Load Game and New Game buttons
JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));
centerPanel.setOpaque(false); // Make the panel transparent
JButton loadGameButton = createStyledButton("Load Saved Game");
JButton newGameButton = createStyledButton("Start a new Truck Journey");
centerPanel.add(loadGameButton);
centerPanel.add(newGameButton);
add(centerPanel, BorderLayout.CENTER);

// Right Panel: Settings and Parental Controls buttons
JPanel rightPanel = new JPanel();
rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
rightPanel.setOpaque(false); // Make the panel transparent

JButton settingsButton = createStyledButton("Settings");
JButton parentalControlsButton = createStyledButton("Parental Controls");

rightPanel.add(settingsButton);
rightPanel.add(Box.createVerticalStrut(10)); // Add spacing between buttons
rightPanel.add(parentalControlsButton);

add(rightPanel, BorderLayout.EAST);

        // --------------------------------------------------
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));
        tutorialButton.addActionListener(e -> parentFrame.showScreen("Tutorial"));
        loadGameButton.addActionListener(e -> LoadGame());
        newGameButton.addActionListener(e -> NewGame());
        settingsButton.addActionListener(e -> parentFrame.showScreen("Settings"));
        parentalControlsButton.addActionListener(e -> parentFrame.showScreen("ParentalControls"));
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                // Draw a semi-transparent background
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // Black with 50% transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g); // Paint the text and border
            }
        };
        button.setForeground(Color.WHITE); // White text
        button.setFocusPainted(false); // Remove focus border
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE)); // Add a white border
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Set font
        button.setContentAreaFilled(false); // Disable default background painting
        button.setOpaque(false); // Allow transparency
        return button;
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

    public void NewGame() {
        parentFrame.showScreen("PetSelection");
    }

    public void LoadGame() {
        // Implement load game functionality
    }
}