import java.awt.*;
import javax.swing.*;

public class SettingsPanel extends JPanel {
    private int volume;
    private int brightness;
    private Image backgroundImage;

    // Add a new font for titles
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 18);

    public SettingsPanel(GameFrame gameFrame) {

        // Load previously saved settings
        PetToJson petToJson = new PetToJson();
        volume = petToJson.readJsonVolume("settings");
        brightness = petToJson.readJsonBrightness("settings");

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Use a GridBagLayout for better alignment
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding between components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --------------------------------------------------
        // Transparent Panel for Sliders
        // --------------------------------------------------
        JPanel slidersPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // Black with 50% transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        slidersPanel.setLayout(new GridBagLayout());
        slidersPanel.setOpaque(false); // Ensure transparency

        GridBagConstraints slidersGbc = new GridBagConstraints();
        slidersGbc.insets = new Insets(10, 10, 10, 10);
        slidersGbc.fill = GridBagConstraints.HORIZONTAL;

        // --------------------------------------------------
        // Volume Slider
        // --------------------------------------------------
        JLabel volumeLabel = new JLabel("Volume:");
        volumeLabel.setFont(TITLE_FONT); // Apply title font
        volumeLabel.setForeground(Color.WHITE); // White text for better visibility
        slidersGbc.gridx = 0;
        slidersGbc.gridy = 0;
        slidersPanel.add(volumeLabel, slidersGbc);

        JSlider volumeSlider = new JSlider(0, 100, volume);
        volumeSlider.addChangeListener(e -> {
            volume = volumeSlider.getValue();
            gameFrame.setMusicVolume(volume); // Adjust the background music volume
        });
        slidersGbc.gridx = 1;
        slidersGbc.gridy = 0;
        slidersPanel.add(volumeSlider, slidersGbc);

        // --------------------------------------------------
        // Brightness Slider
        // --------------------------------------------------
        JLabel brightnessLabel = new JLabel("Brightness:");
        brightnessLabel.setFont(TITLE_FONT); // Apply title font
        brightnessLabel.setForeground(Color.WHITE); // White text for better visibility
        slidersGbc.gridx = 0;
        slidersGbc.gridy = 1;
        slidersPanel.add(brightnessLabel, slidersGbc);

        JSlider brightnessSlider = new JSlider(0, 100, brightness);
        brightnessSlider.addChangeListener(e -> brightness = brightnessSlider.getValue());
        slidersGbc.gridx = 1;
        slidersGbc.gridy = 1;
        slidersPanel.add(brightnessSlider, slidersGbc);

        // Add the sliders panel to the main layout
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(slidersPanel, gbc);

        // --------------------------------------------------
        // Save Button
        // --------------------------------------------------
        JButton saveButton = StyleSheet.createStyledButton("Save"); // Styled button
        saveButton.addActionListener(e -> {
            petToJson.updateJsonSettings("settings", volume, brightness);
            JOptionPane.showMessageDialog(null, "Settings saved!");
        });
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        add(saveButton, gbc);

        // --------------------------------------------------
        // Back Button
        // --------------------------------------------------
        JButton backButton = StyleSheet.createStyledButton("Back"); // Styled button
        backButton.addActionListener(e -> gameFrame.showScreen("MainMenu"));
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(backButton, gbc);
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
