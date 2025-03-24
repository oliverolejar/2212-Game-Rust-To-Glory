import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.xml.validation.Validator;

public class Settings extends JFrame {
    private int volume;
    private int brightness;

    public Settings(){
        setTitle("Settings");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        JLabel volumeLabel = new JLabel("Volume:");
        JSlider volumeSlider = new JSlider(0, 100, 50);
        volumeSlider.addChangeListener(e -> volume = volumeSlider.getValue());

        JLabel brightnessLabel = new JLabel("Brightness:");
        JSlider brightnessSlider = new JSlider(0, 100, 50);
        brightnessSlider.addChangeListener(e -> brightness = brightnessSlider.getValue());

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Save settings
                JOptionPane.showMessageDialog(null, "Settings saved!");
            }
        });

        add(volumeLabel);
        add(volumeSlider);
        add(brightnessLabel);
        add(brightnessSlider);
        add(saveButton);

        setVisible(true);
    }

    public void editVolume(int newVolume){
        volume = newVolume;
    }        
    
}


