import java.awt.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.Border;

/**
 * The MainMenuPanel class represents the main menu screen of the game.
 * It includes various buttons for navigating to different game sections,
 * such as starting a new game, loading a saved game, accessing settings,
 * viewing the tutorial, and more.
 */
public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;
    private Font pressStartFont;


    /**
     * Constructs the main menu panel with a background image and buttons.
     *
     * @param parentFrame The main game frame to manage screen transitions.
     */
    public MainMenuPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Load the "Press Start 2P" font
        try {
            pressStartFont = Font.createFont(Font.TRUETYPE_FONT, new File("fonts/PressStart2P.ttf")).deriveFont(10f); // Further reduced font size
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(pressStartFont);
        } catch (Exception e) {
            e.printStackTrace();
            pressStartFont = new Font("Arial", Font.PLAIN, 10); // Fallback font with reduced size
        }

        // Main layout for this panel
        setLayout(new BorderLayout(15, 15)); // Reduced spacing between components
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40)); // Adjusted padding for better alignment

        // --------------------------------------------------
        //Top Panel: Exit Game in top-left, Settings and Parental Controls in top-right
        // --------------------------------------------------
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        // Top-left: Exit Game button
        JPanel topLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        topLeftPanel.setOpaque(false);

        JButton exitGameButton = StyleSheet.createStyledButton("Exit Game");
        exitGameButton.setFont(pressStartFont);
        exitGameButton.setPreferredSize(new Dimension(180, 50));
        topLeftPanel.add(exitGameButton);

        // Top-right: Settings and Parental Controls buttons
        JPanel topRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        topRightPanel.setOpaque(false);

        JButton settingsButton = StyleSheet.createStyledButton("Settings");
        settingsButton.setFont(pressStartFont);
        settingsButton.setPreferredSize(new Dimension(180, 50));

        JButton parentalControlsButton = StyleSheet.createStyledButton("Parental Controls");
        parentalControlsButton.setFont(pressStartFont);
        parentalControlsButton.setPreferredSize(new Dimension(180, 50));

        topRightPanel.add(settingsButton);
        topRightPanel.add(parentalControlsButton);

        topPanel.add(topLeftPanel, BorderLayout.WEST);
        topPanel.add(topRightPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center Panel: Title Card with Subtitles, Transparent Black Background, and White Border
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        JPanel titlePanel = StyleSheet.createTransparentPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 5)); // Add a white border with thickness 5
        titlePanel.setPreferredSize(new Dimension(1000, 500)); // Increase the size of the panel

        JLabel titleLabel = new JLabel(
            "<html><center>"
            + "<h1 style='color:white; font-size:48px;'>Rust to Glory</h1>"
            + "<span style='color:white; font-size:12px;'>Created by Team 83: Arjun Krishnaty, Oliver Olejar, John Macphie, Max Tallion, Gian Repaso<br>"
            + "Created Winter 2025 as a part of CS2212 at Western University<br>"
            + "</span></center></html>",
            SwingConstants.CENTER
        );
        titleLabel.setFont(pressStartFont.deriveFont(48f));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setOpaque(false);

        titlePanel.add(titleLabel, BorderLayout.CENTER);

        centerPanel.add(titlePanel);
        add(centerPanel, BorderLayout.CENTER);

        // -------------------------------------------------- 
        // Bottom Panel: Load Game, New Game, Credits, and Tutorial
        // --------------------------------------------------
        JPanel bottomPanel = new JPanel(new BorderLayout(15, 15));
        bottomPanel.setOpaque(false);

        // Bottom-center: Load Game and New Game buttons
        JPanel bottomCenterPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        bottomCenterPanel.setOpaque(false);

        JButton loadGameButton = StyleSheet.createStyledButton("Load Saved Game");
        loadGameButton.setFont(pressStartFont);
        loadGameButton.setPreferredSize(new Dimension(180, 50));

        JButton newGameButton = StyleSheet.createStyledButton("Start a new Truck Journey");
        newGameButton.setFont(pressStartFont);
        newGameButton.setPreferredSize(new Dimension(180, 50));

        bottomCenterPanel.add(loadGameButton);
        bottomCenterPanel.add(newGameButton);

        // Bottom-left and Bottom-right: Tutorial and Credits buttons
        JPanel bottomLeftRightPanel = new JPanel(new BorderLayout());
        bottomLeftRightPanel.setOpaque(false);

        JButton tutorialButton = StyleSheet.createStyledButton("Tutorial");
        tutorialButton.setFont(pressStartFont);
        tutorialButton.setPreferredSize(new Dimension(180, 50));

        JButton creditsButton = StyleSheet.createStyledButton("Credits");
        creditsButton.setFont(pressStartFont);
        creditsButton.setPreferredSize(new Dimension(180, 50));

        bottomLeftRightPanel.add(tutorialButton, BorderLayout.WEST);
        bottomLeftRightPanel.add(creditsButton, BorderLayout.EAST);

        bottomPanel.add(bottomCenterPanel, BorderLayout.CENTER);
        bottomPanel.add(bottomLeftRightPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // -------------------------------------------------- 
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));
        tutorialButton.addActionListener(e -> parentFrame.showScreen("Tutorial"));
        loadGameButton.addActionListener(e -> parentFrame.openingLoadgame());
        newGameButton.addActionListener(e -> parentFrame.showScreen("PetSelection"));
        settingsButton.addActionListener(e -> parentFrame.showSettings("MainMenu"));
        parentalControlsButton.addActionListener(e -> parentFrame.showParentalControls("MainMenu"));
        creditsButton.addActionListener(e -> parentFrame.showScreen("Credits"));
    }

    /**
     * Overrides paintComponent to draw the background image and adjust brightness.
     *
     * @param g The Graphics object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        int globalBrightness = parentFrame.getGlobalBrightness();
        if (globalBrightness < 50) {
            float fraction = (50 - globalBrightness) / 50.0f;
            float alpha = fraction * 0.8f; // max 80% darkening
            g.setColor(new Color(0, 0, 0, (int)(alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        } else if (globalBrightness > 50) {
            float fraction = (globalBrightness - 50) / 50.0f;
            float alpha = fraction * 0.8f; // max 80% lightening
            g.setColor(new Color(255, 255, 255, (int)(alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}