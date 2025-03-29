import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Inventory inventory = new Inventory();
    // ... other fields ...

    // Field to hold the background music clip
    private Clip backgroundClip;

    public GameFrame() {
        super("Truck Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);

        // Start playing background music
        playBackgroundMusic();

        // Create the card layout and the main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create each "screen" as a separate JPanel
        MainMenuPanel mainMenu = new MainMenuPanel(this);
        PetSelectionPanel petSelection = new PetSelectionPanel(this);
        SettingsPanel settingsPanel = new SettingsPanel(this);
        TutorialPanel tutorialPanel = new TutorialPanel(this);
        NameInputPanel nameInputPanel = new NameInputPanel(this, "");
        MinigamePanel minigamePanel = new MinigamePanel(inventory);
        InventoryPanel inventoryPanel = new InventoryPanel(inventory);
        LoadGamePanel loadGamePanel = new LoadGamePanel(this);

        // Add each panel to mainPanel with a unique string name
        mainPanel.add(mainMenu, "MainMenu");
        mainPanel.add(petSelection, "PetSelection");
        mainPanel.add(settingsPanel, "Settings");
        mainPanel.add(tutorialPanel, "Tutorial");
        mainPanel.add(nameInputPanel, "NameInput");
        mainPanel.add(minigamePanel, "Minigame");
        mainPanel.add(inventoryPanel, "Inventory");
        mainPanel.add(loadGamePanel, "LoadGame");

        // Add mainPanel to the frame
        setContentPane(mainPanel);
        showScreen("MainMenu"); // Show Main Menu by default

        // Show the window
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Method to switch to a screen by name
    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
    }

    // Plays background music in a continuous loop
    private void playBackgroundMusic() {
        try {
            // Specify the path to your audio file (preferably a .wav file)
            File musicFile = new File("background_music.wav");
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioInputStream);
            // Loop continuously
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    // Optionally, override dispose to stop the music when closing the frame
    @Override
    public void dispose() {
        if (backgroundClip != null && backgroundClip.isRunning()) {
            backgroundClip.stop();
        }
        super.dispose();
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> new GameFrame());
    }
}