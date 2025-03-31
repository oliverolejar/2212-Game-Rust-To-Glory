import java.awt.*;
import javax.swing.*;

public class StyleSheet {

    // Method to create a styled button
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

    // Method to create a semi-transparent panel
    public static JPanel createTransparentPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // Black with 50% transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g); // Paint the panel
            }
        };
    }
}