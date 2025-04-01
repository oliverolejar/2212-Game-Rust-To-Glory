import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.*;
import javax.swing.*;


public class GameFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;  // The container that holds all "screens"
    private GameHome gameHome; // GameHome will be created dynamically
    private GameHomeFrame gameHomeFrame; // GameHomeFrame will also be created dynamically
    private Clip backgroundClip; // Clip for background music
    private int globalBrightness = 50;

    public GameFrame() {
        super("Truck Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        playBackgroundMusic();

        // Set the frame to be undecorated and full screen
        setUndecorated(true);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);

        // Apply time decay to pets based on time since last login
        PetDecay timeDecay = new PetDecay();
        timeDecay.applyTimeDecay();

        // Create the card layout and the main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create each "screen" as a separate JPanel
        MainMenuPanel mainMenu = new MainMenuPanel(this);
        PetSelectionPanel petSelection = new PetSelectionPanel(this);

        // NameInputPanel will be created dynamically when needed
        TutorialPanel tutorialPanel = new TutorialPanel(this);
        NameInputPanel nameInputPanel = new NameInputPanel(this, "","");
        LoadGamePanel loadGamePanel = new LoadGamePanel(this);

        // Create CreditsPanel
        CreditsPanel creditsPanel = new CreditsPanel();

        // Add each panel to mainPanel with a unique string name
        mainPanel.add(mainMenu, "MainMenu");
        mainPanel.add(petSelection, "PetSelection");
        mainPanel.add(tutorialPanel, "Tutorial");
        mainPanel.add(nameInputPanel, "NameInput");
        mainPanel.add(loadGamePanel, "LoadGame");
        mainPanel.add(creditsPanel, "Credits");

     

        // Add mainPanel to the frame
        setContentPane(mainPanel);
        showScreen("MainMenu"); // Show Main Menu by default

        // Show the window
        setLocationRelativeTo(null);
        setVisible(true);

        // Add a window listener to handle window closing
        this.addWindowListener(new WindowAdapter() {
        @Override
        public void windowClosing(WindowEvent e) {
            // Update the last login time before exit
            PetDecay petDecay = new PetDecay();
            petDecay.updateLastLoginTime();
            }
        });
    }

    // A method to switch to a screen by name
    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);
    }

    // Global brightness setter; call repaint() to update brightness on all screens.
    public void setGlobalBrightness(int brightness) {
        this.globalBrightness = brightness;
        mainPanel.repaint(); // Forces a repaint on all child components
    }

    // Global brightness getter
    public int getGlobalBrightness() {
        return globalBrightness;
    }

    public void showCommandsPanel(Pet pet, Inventory inventory) {
        // Create Commands object and assign the pet
        Commands commands = new Commands(pet, inventory);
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
    }


    // Method to handle the completion of LoadGame
    public void onLoadGameComplete(Pet pet) {
    if (!isGameTimeAllowed()) {
        JOptionPane.showMessageDialog(
            this,  
            "Sorry, the game is not allowed to run at this time.\n" +
            "Please check the allowed play time in Parental Controls.",
            "Time Restriction",
            JOptionPane.ERROR_MESSAGE
        );
        
        // Add this line to go back to main menu
        showScreen("MainMenu");
        
        // Add this return statement to prevent the game from loading
        return;
    }
    
    // Rest of your method remains the same...
    // Create GameHome and GameHomeFrame dynamically
    System.out.println("Creating GameHome with loaded pet: ");
    gameHome = new GameHome(pet); // Pass the loaded pet
    System.out.println("GameHome created: " + gameHome);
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
        System.out.println("Pet created: " + pet);
        LoadGamePanel loadGamePanel = new LoadGamePanel(this, pet);
        System.out.println("LoadGamePanel created:");

        // Add LoadGameFrame to the main panel
        mainPanel.add(loadGamePanel, "LoadGame");
        System.out.println("LoadGameFrame added to main panel");
        // Show the LoadGame screen
        showScreen("LoadGame");
        System.out.println("LoadGame screen shown");
    }

    private void playBackgroundMusic() {
        try {
            File musicFile = new File("background_music.wav");
            if (!musicFile.exists()) {
                System.err.println("Music file not found: " + musicFile.getAbsolutePath());
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioInputStream);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            this.setMusicVolume(68); // Set initial volume to 68%
            backgroundClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    // Method to adjust the volume of the background music
    public void setMusicVolume(float volume) {
        if (backgroundClip != null && backgroundClip.isOpen()) {
            try {
                FloatControl volumeControl = (FloatControl) backgroundClip.getControl(FloatControl.Type.MASTER_GAIN);
                float min = volumeControl.getMinimum();
                float max = volumeControl.getMaximum();
                float gain = min + (volume / 100) * (max - min); // Map volume (0-100) to gain range
                volumeControl.setValue(gain);
                System.out.println("Volume set to: " + volume + " (Gain: " + gain + ")");
            } catch (IllegalArgumentException e) {
                System.err.println("Volume control not supported for this audio clip.");
            }
        } else {
            System.err.println("Background clip is null or not open.");
        }
    }

    public void showParentalControls(String previousScreen) {
        // Create a new ParentalControlsPanel without a Pet parameter
        ParentalControlsPanel parentalControlsPanel = new ParentalControlsPanel(this, previousScreen);
        
        // Remove any existing panel
        for (Component comp : mainPanel.getComponents()) {
            if (comp instanceof ParentalControlsPanel) {
                mainPanel.remove(comp);
                break;
            }
        }
        
        // Add the new panel
        mainPanel.add(parentalControlsPanel, "ParentalControls");
        
        // Show the ParentalControls screen
        showScreen("ParentalControls");
    }
    public void returnFromParentalControls(String previousScreen) {
    // This method shows the previous screen after returning from parental controls
        showScreen(previousScreen);
    }

    public void showSettings(String previousScreen) {
        // Create a new ParentalControlsPanel without a Pet parameter
        SettingsPanel SettingsPanel = new SettingsPanel(this, previousScreen);
        
        // Remove any existing panel
        for (Component comp : mainPanel.getComponents()) {
            if (comp instanceof SettingsPanel) {
                mainPanel.remove(comp);
                break;
            }
        }
        
        // Add the new panel
        mainPanel.add(SettingsPanel, "Settings");
        
        // Show the ParentalControls screen
        showScreen("Settings");
    }
    public void returnfromSettings(String previousScreen) {
    // This method shows the previous screen after returning from parental controls
        showScreen(previousScreen);
    }

    public void onPetTypeSelected(String petType, String petString) {
        // Create a new NameInputPanel with the selected pet type
        NameInputPanel nameInputPanel = new NameInputPanel(this, petType,petString);
    
        // Replace the existing NameInputPanel in the main panel
        mainPanel.add(nameInputPanel, "NameInput");
    
        // Show the NameInput screen
        showScreen("NameInput");
    }

    public void enterMinigame(Inventory inventory, Pet pet){
        MinigamePanel minigamePanel = new MinigamePanel(this,inventory, pet);
        mainPanel.add(minigamePanel, "Minigame");
        showScreen("Minigame");

    }

    public void enterInventory(Inventory inventory){
        InventoryPanel inventoryPanel = new InventoryPanel(this, inventory);
        mainPanel.add(inventoryPanel, "Inventory");
        showScreen("Inventory");
    }

    public void openingLoadgame(){

        // Create a new LoadGamePanel
        LoadGamePanel loadGamePanel = new LoadGamePanel(this);
        System.out.println("LoadGamePanel created:");
    
        // Add LoadGameFrame to the main panel
        mainPanel.add(loadGamePanel, "LoadGame");
        System.out.println("LoadGameFrame added to main panel");
        // Show the LoadGame screen
        showScreen("LoadGame");
    }
    
    /**
 * Checks if the current time is allowed based on parental controls settings
 * @return true if the game is allowed to run, false otherwise
 */
public boolean isGameTimeAllowed() {
    System.out.println("Checking game time restrictions...");
    try {
        PetToJson petToJson = new PetToJson();
        
        // Read the time restrictions from the nested structure
        // This depends on how your PetToJson class is implemented
        String timeRestrictions = petToJson.readJsonTimeRestrictions("parentalControls");

        System.out.println("Time restrictions: " + timeRestrictions);
        
        // If no time restrictions are set, allow the game to run
        if (timeRestrictions == null || timeRestrictions.isEmpty() || timeRestrictions.equals("None")) {
            System.out.println("No time restrictions set, allowing game");
            return true;
        }
        
        // Parse the time restrictions (format: "HH:MM-HH:MM")
        String[] times = timeRestrictions.split("-");
        if (times.length != 2) {
            System.out.println("Invalid time restriction format: " + timeRestrictions);
            return true; // Invalid format, allow by default
        }
        
        // Add more detailed parsing with format handling
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime startTime = LocalTime.parse(times[0].trim(), timeFormatter);
        LocalTime endTime = LocalTime.parse(times[1].trim(), timeFormatter);
        LocalTime currentTime = LocalTime.now();
        
        System.out.println("Start time: " + startTime);
        System.out.println("End time: " + endTime);
        System.out.println("Current time: " + currentTime);
        
        // Check if current time is within allowed range
        boolean isAllowed;
        if (startTime.isBefore(endTime)) {
            // Simple case: start time is before end time (same day)
            isAllowed = (currentTime.equals(startTime) || currentTime.isAfter(startTime)) 
                      && (currentTime.equals(endTime) || currentTime.isBefore(endTime));
            System.out.println("Same day range. Is time allowed: " + isAllowed);
        } else {
            // Overnight case: start time is after end time (spans midnight)
            isAllowed = (currentTime.equals(startTime) || currentTime.isAfter(startTime)) 
                      || (currentTime.equals(endTime) || currentTime.isBefore(endTime));
            System.out.println("Overnight range. Is time allowed: " + isAllowed);
        }
        
        return isAllowed;
        
    } catch (Exception e) {
        System.err.println("Error checking time restrictions: " + e.getMessage());
        e.printStackTrace(); // Print full stack trace for debugging
        return true; // On error, allow by default
    }
}
// Add this method to track play time when game starts
public void startPlayTimeTracking() {
    System.out.println("Starting play time tracking");
    // Store the start time of this play session
    setSessionStartTime(System.currentTimeMillis());
}

// Add this method to save play time when game ends
public void savePlayTimeOnExit() {
    System.out.println("Saving play time on exit");
    long sessionEndTime = System.currentTimeMillis();
    long sessionStartTime = getSessionStartTime();
    
    if (sessionStartTime == 0) {
        System.out.println("No session start time recorded, not saving play time");
        return;
    }
    
    System.out.println("Session start time: " + sessionStartTime);
    System.out.println("Session end time: " + sessionEndTime);
    
    // Calculate seconds played and convert to minutes (with proper rounding)
    long secondsPlayed = (sessionEndTime - sessionStartTime) / 1000;
    System.out.println("Seconds played this session: " + secondsPlayed);
    
    // Even if less than a minute played, save at least 1 minute
    // Or round up to the nearest minute
    int minutesPlayed = (int) Math.max(1, Math.ceil(secondsPlayed / 60.0));
    System.out.println("Minutes played this session (rounded): " + minutesPlayed);
    
    // Get today's date as string
    String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    
    // Load existing play time data
    PetToJson petToJson = new PetToJson();
    Map<String, Integer> dailyPlayTimes = petToJson.readJsonPlayTimes("playTime");
    if (dailyPlayTimes == null) {
        dailyPlayTimes = new HashMap<>();
    }
    
    // Add minutes to today's total
    int todayTotal = dailyPlayTimes.getOrDefault(today, 0);
    dailyPlayTimes.put(today, todayTotal + minutesPlayed);
    
    System.out.println("Updated play times: " + dailyPlayTimes);
    
    // Save updated play time data
    petToJson.updateJsonPlayTimes("playTime", dailyPlayTimes);
}

// Add these fields and getters/setters to your GameFrame class
private long sessionStartTime = 0;

public long getSessionStartTime() {
    return sessionStartTime;
}

public void setSessionStartTime(long sessionStartTime) {
    this.sessionStartTime = sessionStartTime;
}

public void saveCurrentPlayTime() {
    savePlayTimeOnExit();
    // Reset the session timer to start tracking from now
    startPlayTimeTracking();
}


public static void main(String[] args) {
    // Create a single GameFrame instance
    GameFrame game = new GameFrame();
        
    // Start play time tracking
    game.startPlayTimeTracking();
    
    // Add a shutdown hook to save play time when game closes
    Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        System.out.println("Shutdown hook: saving play time");
        game.savePlayTimeOnExit();
    }));
    
    // Display the game frame (on the EDT)
    SwingUtilities.invokeLater(() -> {
        game.setVisible(true);
    });
}
}