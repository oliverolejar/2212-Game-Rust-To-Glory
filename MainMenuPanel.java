import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.File;
import javax.swing.*;

public class MainMenuPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;
    private Font pressStartFont;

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
        // Top: Credits/team info label in a semi-transparent black box
        // --------------------------------------------------
        JPanel topPanel = StyleSheet.createTransparentPanel(); // Ensure the same transparent black style
        topPanel.setLayout(new BorderLayout());

        JLabel topLabel = new JLabel(
            "<html><center>"
            + "<h1 style='color:white; font-size:48px;'>Rust to Glory</h1>" // Reduced font size for the title
            + "<span style='color:white; font-size:12px;'>Created by Team 83: Arjun Krishnaty, Oliver Olejar, John Macphie, Max Tallion, Gian Repaso<br>"
            + "Created Winter 2025 as a part of CS2212 at Western University<br>"
            + "</span></center></html>",
            SwingConstants.CENTER
        );
        topLabel.setFont(pressStartFont.deriveFont(48f)); // Reduced font size for the title
        topLabel.setForeground(Color.WHITE);
        topLabel.setOpaque(false); // Ensure transparency matches the panel

        topPanel.add(topLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Dynamically adjust the size of the top panel after the panel is displayed
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                topPanel.setPreferredSize(new Dimension(getWidth(), getHeight() / 3)); // Adjusted height
                revalidate();
            }
        });

        // --------------------------------------------------
        // Left Panel: Exit Game button
        // --------------------------------------------------
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);

        JButton exitGameButton = StyleSheet.createStyledButton("Exit Game");
        exitGameButton.setFont(pressStartFont);
        exitGameButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size
        leftPanel.add(exitGameButton, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);

        // --------------------------------------------------
        // Center Panel: Load Game and New Game buttons
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15)); // Reduced spacing
        centerPanel.setOpaque(false);

        JButton loadGameButton = StyleSheet.createStyledButton("Load Saved Game");
        loadGameButton.setFont(pressStartFont);
        loadGameButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size

        JButton newGameButton = StyleSheet.createStyledButton("Start a new Truck Journey");
        newGameButton.setFont(pressStartFont);
        newGameButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size

        centerPanel.add(loadGameButton);
        centerPanel.add(newGameButton);
        add(centerPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Right Panel: Settings and Parental Controls buttons
        // --------------------------------------------------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);

        JButton settingsButton = StyleSheet.createStyledButton("Settings");
        settingsButton.setFont(pressStartFont);
        settingsButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size

        JButton parentalControlsButton = StyleSheet.createStyledButton("Parental Controls");
        parentalControlsButton.setFont(pressStartFont);
        parentalControlsButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size

        rightPanel.add(settingsButton);
        rightPanel.add(Box.createVerticalStrut(10)); // Add spacing between buttons
        rightPanel.add(parentalControlsButton);

        add(rightPanel, BorderLayout.EAST);

        // --------------------------------------------------
        // Bottom Panel: Tutorial on the left, Credits on the right
        // --------------------------------------------------
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        // Bottom-left: Tutorial button
        JPanel bottomLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomLeftPanel.setOpaque(false);
        JButton tutorialBottomButton = StyleSheet.createStyledButton("Tutorial");
        tutorialBottomButton.setFont(pressStartFont);
        tutorialBottomButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size
        bottomLeftPanel.add(tutorialBottomButton);

        // Bottom-right: Credits button
        JPanel bottomRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRightPanel.setOpaque(false);
        JButton creditsButton = StyleSheet.createStyledButton("Credits");
        creditsButton.setFont(pressStartFont);
        creditsButton.setPreferredSize(new Dimension(180, 50)); // Uniform button size
        bottomRightPanel.add(creditsButton);

        bottomPanel.add(bottomLeftPanel, BorderLayout.WEST);
        bottomPanel.add(bottomRightPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // --------------------------------------------------
        // Hook up button actions
        // --------------------------------------------------
        exitGameButton.addActionListener(e -> System.exit(0));
        tutorialBottomButton.addActionListener(e -> parentFrame.showScreen("Tutorial"));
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