import java.awt.*;
import javax.swing.*;

/**
 * The CreditsPanel class represents a JPanel that displays the credits screen
 * for the application. It includes a background image, a title, a scrollable
 * text area for credits, and a back button to return to the main menu.
 */
public class CreditsPanel extends JPanel {
    private Image backgroundImage;

    /**
     * Constructs a CreditsPanel with a background image, title, credits text,
     * and a back button.
     */
    public CreditsPanel() {
        // Set the layout and spacing for the panel
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Add the title label
        JLabel title = new JLabel("Credits", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Add the credits text area
        JTextArea creditsText = new JTextArea();
        creditsText.setEditable(false);
        creditsText.setText(
            "Special thanks to:\n\n" +
            "- Music by FASSounds on Pixabay.\n\n" +
            "- Fonts from Google Fonts.\n\n" +
            "- Sprites from Free Truck Constructor Assets Pack\n  on itch.io (https://free-game-assets.itch.io/free-truck-constructor-pixel-art)\n  and modified to fit game.\n\n" +
            "- Background image from pikisuperstar on FreePik.\n\n" +
            "- Inventory icons from Freepik.\n\n" +
            "We appreciate their contributions!"
        );
        creditsText.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(creditsText), BorderLayout.CENTER);

        // Add the back button
        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> {
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (parentFrame instanceof GameFrame) {
                ((GameFrame) parentFrame).showScreen("MainMenu");
            }
        });
        add(backButton, BorderLayout.SOUTH);
    }

    /**
     * Paints the background image on the panel.
     *
     * @param g The Graphics object used for painting.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
