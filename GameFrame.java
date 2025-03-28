import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;  // The container that holds all "screens"

    public GameFrame() {
        super("Truck Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);

        // Create the card layout and the main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create each "screen" as a separate JPanel
        MainMenuPanel mainMenu = new MainMenuPanel(this);
        PetSelectionPanel petSelection = new PetSelectionPanel(this);
        SettingsPanel settingsPanel = new SettingsPanel(this);
        // MinigamePanel minigamePanel = new MinigamePanel(this);

        // NameInputPanel will be created dynamically when needed
        // ... add more panels like SettingsPanel, GamePanel, etc.

        // Add each panel to mainPanel with a unique string name
        mainPanel.add(mainMenu, "MainMenu");
        mainPanel.add(petSelection, "PetSelection");
        mainPanel.add(settingsPanel, "Settings");

        // NameInputPanel will be added dynamically
        // ... add other screens

        // Add mainPanel to the frame
        setContentPane(mainPanel);

        // Show the window
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // A method to switch to a screen by name
    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
    }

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
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameFrame());
    }
}