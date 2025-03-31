import javax.swing.*;
import java.awt.*;

public class CreditsPanel extends JPanel {
    private Image backgroundImage;

    public CreditsPanel() {
        setLayout(new BorderLayout());

        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JLabel title = new JLabel("Credits", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JTextArea creditsText = new JTextArea();
        creditsText.setEditable(false);
        creditsText.setText(
            "Special thanks to:\n\n" +
            "- Music by FASSounds on Pixabay.\n\n" +
            "We appreciate their contributions!"
        );
        creditsText.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(creditsText), BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> {
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (parentFrame instanceof GameFrame) {
                ((GameFrame) parentFrame).showScreen("MainMenu");
            }
        });
        add(backButton, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

}
