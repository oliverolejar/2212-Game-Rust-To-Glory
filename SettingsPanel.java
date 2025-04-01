import java.awt.*;
import javax.swing.*;

public class SettingsPanel extends JPanel {
    private int volume;
    private int brightness;
    private Image backgroundImage;
    private String previousScreen;

    public SettingsPanel(GameFrame gameFrame, String previousScreen) {
        this.previousScreen = previousScreen;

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
        brightnessLabel.setForeground(Color.WHITE); // White text for better visibility
        slidersGbc.gridx = 0;
        slidersGbc.gridy = 1;
        slidersPanel.add(brightnessLabel, slidersGbc);

        JSlider brightnessSlider = new JSlider(0, 100, brightness);
        brightnessSlider.addChangeListener(e -> {
            brightness = brightnessSlider.getValue();
            gameFrame.setGlobalBrightness(brightness);
            repaint(); // Force the panel to redraw so the brightness overlay updates
        });
        slidersGbc.gridx = 1;
        slidersGbc.gridy = 1;
        slidersPanel.add(brightnessSlider, slidersGbc);

        // Add the sliders panel to the main layout
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        add(slidersPanel, gbc);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        // Top row panel with Save and Back buttons
        JPanel topRow = new JPanel(new GridLayout(1, 2, 15, 15));
        topRow.setOpaque(false);
        JButton saveButton = StyleSheet.createStyledButton("Save");
        saveButton.setPreferredSize(new Dimension(180, 50));
        saveButton.addActionListener(e -> {
            petToJson.updateJsonSettings("settings", volume, brightness);
            JOptionPane.showMessageDialog(null, "Settings saved!");
        });
        JButton backButton = StyleSheet.createStyledButton("Back");
        backButton.setPreferredSize(new Dimension(180, 50));
        backButton.addActionListener(e -> gameFrame.showScreen("MainMenu"));
        topRow.add(saveButton);
        topRow.add(backButton);

        // Second row panel with Reset button
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        bottomRow.setOpaque(false);
        JButton resetButton = StyleSheet.createStyledButton("Reset");
        resetButton.setPreferredSize(new Dimension(180, 50));
        resetButton.addActionListener(e -> {
            // Reset to default values 
            volume = 50;
            brightness = 50;
            volumeSlider.setValue(50);
            brightnessSlider.setValue(50);
            repaint(); // Update brightness overlay
        });
        bottomRow.add(resetButton);

        // Add both rows to the bottom panel
        bottomPanel.add(topRow, BorderLayout.NORTH);
        bottomPanel.add(bottomRow, BorderLayout.SOUTH);

        gbc.gridx = 0;
        gbc.gridy = 1;
<<<<<<< HEAD
        gbc.gridwidth = 3;
        add(bottomPanel, gbc);
=======
        gbc.gridwidth = 1;
        add(saveButton, gbc);

        // --------------------------------------------------
        // Back Button
        // --------------------------------------------------
        JButton backButton = StyleSheet.createStyledButton("Back");
        backButton.addActionListener(e -> gameFrame.returnfromSettings(previousScreen));
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(backButton, gbc);
>>>>>>> c51dfeecf93b0579b641bf834d7f20ef6a40429c
    }

    // Override paintComponent to draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Adjust brightness overlay
        if (brightness < 50) {
        float fraction = (50 - brightness) / 50.0f; // 0 to 1
        // Max opacity set to 80% (0.8)
        float alpha = fraction * 0.8f; 
        g.setColor(new Color(0, 0, 0, (int)(alpha * 255)));
        g.fillRect(0, 0, getWidth(), getHeight());
    } else if (brightness > 50) {
        float fraction = (brightness - 50) / 50.0f; // 0 to 1
        float alpha = fraction * 0.8f; 
        g.setColor(new Color(255, 255, 255, (int)(alpha * 255)));
        g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
