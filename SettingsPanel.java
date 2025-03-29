import java.awt.*;
import javax.swing.*;

public class SettingsPanel extends JPanel {
    private int volume;
    private int brightness;

    public SettingsPanel(GameFrame gameFrame) {
        setLayout(new GridLayout(3, 2));

        JLabel volumeLabel = new JLabel("Volume:");
        JSlider volumeSlider = new JSlider(0, 100, 50);
        volumeSlider.addChangeListener(e -> {
            volume = volumeSlider.getValue();
            gameFrame.setMusicVolume(volume); // Adjust the background music volume
        });

        JLabel brightnessLabel = new JLabel("Brightness:");
        JSlider brightnessSlider = new JSlider(0, 100, 50);
        brightnessSlider.addChangeListener(e -> brightness = brightnessSlider.getValue());

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> JOptionPane.showMessageDialog(null, "Settings saved!"));

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> gameFrame.showScreen("MainMenu"));

        add(volumeLabel);
        add(volumeSlider);
        add(brightnessLabel);
        add(brightnessSlider);
        add(saveButton);
        add(backButton);
    }
}
