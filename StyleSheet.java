import java.awt.*;
import javax.swing.*;
import java.io.File;


/**
 * A utility class that provides methods to create styled UI components, including buttons, transparent panels, bouncing sprite panels, and custom fonts.
 */
public class StyleSheet {

    /**
     * Creates a styled button with a semi-transparent background and white border.
     * @param text The text to display on the button.
     * @return A JButton with custom styling.
     */
    public static JButton createStyledButton(String text) {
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

    /**
     * Creates a semi-transparent panel with a dark overlay.
     * 
     * @return A JPanel with a transparent effect.
     */
    public static JPanel createTransparentPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 150)); // Black with 60% transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g); // Paint the panel
            }
        };
    }

    /**
     * Creates a panel that displays a bouncing sprite animation.
     * 
     * @param spritePath The file path to the sprite image.
     * @param width The width of the sprite.
     * @param height The height of the sprite.
     * @return A JPanel that animates a bouncing sprite.
     */
    public static JPanel createBouncingSpritePanel(String spritePath, int width, int height) {
        return new JPanel() {
            private double angle = 0; // Used for sine wave calculation
            private Image spriteImage;

            {
                // Load and scale the sprite image
                ImageIcon icon = new ImageIcon(spritePath);
                spriteImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

                // Timer for bounce animation
                Timer timer = new Timer(30, e -> {
                    angle += 0.05; // Adjust to change bounce speed
                    repaint();
                });
                timer.start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Increase vertical offset for a more noticeable bounce
                int offsetY = (int) (20 * Math.sin(angle)); // Increased from 10 to 20
                // Center the image with the bounce offset
                int x = (getWidth() - width) / 2;
                int y = (getHeight() - height) / 2 + offsetY;
                g.drawImage(spriteImage, x, y, width, height, this);
            }

            @Override
            public Dimension getPreferredSize() {
                // Ensure the panel size matches the sprite size
                return new Dimension(width, height + 40); // Add extra space for bounce
            }
        };
    }

    /**
     * Loads and returns the "Press Start 2P" font.
     * 
     * @param size The desired font size.
     * @return The loaded font or a fallback font if loading fails.
     */
    public static Font getPressStartFont(float size) {
        try {
            Font pressStartFont = Font.createFont(Font.TRUETYPE_FONT, new File("fonts/PressStart2P.ttf"));
            return pressStartFont.deriveFont(size);
        } catch (Exception e) {
            e.printStackTrace();
            return new Font("Arial", Font.PLAIN, (int) size); // Fallback font
        }
    }

    /**
     * Method to create a styled label
     * 
     * @param text The text to display on the label.
     * @param fontSize The size of the font.
     * @param color The color of the text.
     * @return A JLabel with the specified font and color.
     */
    public static JLabel createStyledLabel(String text, float fontSize, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(getPressStartFont(fontSize));
        label.setForeground(color);
        return label;
    }

    /**
     * Creates a transparent panel with optional border
     * 
     * @param borderColor The color of the border.
     * @param thickness The thickness of the border.
     * @return A JPanel with a transparent background and a border.
     */
    public static JPanel createTransparentPanelWithBorder(Color borderColor, int thickness) {
        JPanel panel = createTransparentPanel();
        panel.setBorder(BorderFactory.createLineBorder(borderColor, thickness));
        return panel;
    }
}