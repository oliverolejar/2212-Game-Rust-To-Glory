import java.awt.*;
import javax.swing.*;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class GameFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;  // The container that holds all "screens"
    private Inventory inventory = new Inventory();
    private GameHome gameHome; // GameHome will be created dynamically
    private GameHomeFrame gameHomeFrame; // GameHomeFrame will also be created dynamically
    private Clip backgroundClip; // Clip for background music

    public GameFrame() {
        super("Truck Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);

        // Play background music
        playBackgroundMusic();

        // Create the card layout and the main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create each "screen" as a separate JPanel
        MainMenuPanel mainMenu = new MainMenuPanel(this);
        PetSelectionPanel petSelection = new PetSelectionPanel(this);
        SettingsPanel settingsPanel = new SettingsPanel(this);
<<<<<<< HEAD
        // MinigamePanel minigamePanel = new MinigamePanel(this);

        // NameInputPanel will be created dynamically when needed
        // ... add more panels like SettingsPanel, GamePanel, etc.
=======
        TutorialPanel tutorialPanel = new TutorialPanel(this);
        NameInputPanel nameInputPanel = new NameInputPanel(this, "");
        MinigamePanel minigamePanel = new MinigamePanel(inventory);
        InventoryPanel inventoryPanel = new InventoryPanel(inventory);
        LoadGamePanel loadGamePanel = new LoadGamePanel(this);
>>>>>>> 77481afb3dd5d159397495f1d38e44d94c0a169f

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

    // A method to switch to a screen by name
    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
    }

<<<<<<< HEAD
    public void showCommandsPanel(Pet pet) {
    // Create Commands object and assign the pet
    Commands commands = new Commands();
    commands.pet = pet;
    
    // Check if CommandsPanel already exists
    boolean commandsPanelExists = false;
    for (Component comp : mainPanel.getComponents()) {
        if (comp instanceof CommandsPanel) {
            commandsPanelExists = true;
            // Update the existing CommandsPanel
            ((CommandsPanel) comp).updatePet(pet);
            break;
        }
    }
    
    // Create the CommandsPanel only if it doesn't exist
    if (!commandsPanelExists) {
        CommandsPanel commandsPanel = new CommandsPanel(commands, this);
        mainPanel.add(commandsPanel, "Commands");
    }
    
    // Switch to the CommandsPanel
    showScreen("Commands");
}
    

    // New method to show the NameInputPanel dynamically with the chosen pet type
    public void showNameInputPanel(String chosenPet) {
        NameInputPanel namePanel = new NameInputPanel(this, chosenPet);
        mainPanel.add(namePanel, "NameInput");
        showScreen("NameInput");
=======
    // Method to handle the completion of LoadGame
    public void onLoadGameComplete(Pet pet) {
        // Create GameHome and GameHomeFrame dynamically
        gameHome = new GameHome(pet); // Pass the loaded pet
        gameHomeFrame = new GameHomeFrame(gameHome, this);

        // Add GameHomeFrame to the main panel
        mainPanel.add(gameHomeFrame, "GameHome");

        // Show the GameHome screen
        showScreen("GameHome");
    }

    // Method to handle the completion of NameInput
    public void onNameInputComplete(Pet chosen_pet) {
        // Create a new Pet object based on the input
        Pet pet = chosen_pet; // This should be the pet chosen in the PetSelectionPanel

        gameHome = new GameHome(pet); // Pass the newly created pet
        gameHomeFrame = new GameHomeFrame(gameHome, this);

        // Add GameHomeFrame to the main panel
        mainPanel.add(gameHomeFrame, "GameHome");

        // Show the GameHome screen
        showScreen("GameHome");
    }

    // Method to play background music
    private void playBackgroundMusic() {
        try {
            // Specify the path to your audio file (ensure it's a .wav file)
            File musicFile = new File("background_music.wav");
            if (!musicFile.exists()) {
                System.err.println("Music file not found: " + musicFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioInputStream);
            // Loop continuously
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundClip.start();
            System.out.println("Background music is playing...");
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Unsupported audio file format.");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Error reading the audio file.");
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            System.err.println("Audio line unavailable.");
            e.printStackTrace();
        }
>>>>>>> 77481afb3dd5d159397495f1d38e44d94c0a169f
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameFrame());
    }
}