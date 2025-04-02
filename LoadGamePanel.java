import java.awt.*;
import javax.swing.*;

/**
 * The LoadGamePanel class represents the screen where players can load saved games.
 * It displays save slots with pet information and allows players to select a pet
 * to continue their game.
 */
public class LoadGamePanel extends JPanel {
    private PetToJson petToJson = new PetToJson();
    private GameFrame parentFrame;
    private Image backgroundImage;

    /**
     * Constructs a LoadGamePanel with the specified parent frame.
     *
     * @param parentFrame The GameFrame that manages the overall game screens.
     */
    public LoadGamePanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Use a BorderLayout with spacing
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --------------------------------------------------
        // Title at the top
        // --------------------------------------------------
        JLabel titleLabel = StyleSheet.createStyledLabel("Load Game", 24f, Color.WHITE);
        add(titleLabel, BorderLayout.NORTH);
        // --------------------------------------------------
        // Main panel to hold each save slot side-by-side
        // --------------------------------------------------
        JPanel savesPanel = new JPanel(new GridLayout(1, 3, 20, 0)); // Adjust grid for 3 saves
        savesPanel.setOpaque(false); // Make the panel transparent

        // Create pets and populate the saves panel
        Pet[] petSaves = createPets();
        int i  = 1;
        for (Pet pet : petSaves) {
            String string_id = String.valueOf(i);
            JPanel petPanel = createPetPanel(string_id, pet);
            i++;
            savesPanel.add(petPanel);
        }


        add(savesPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Back button at the bottom
        // --------------------------------------------------
        JButton backButton = StyleSheet.createStyledButton("Back");
        backButton.addActionListener(e -> parentFrame.showScreen("MainMenu")); // Navigate back to the main menu
        add(backButton, BorderLayout.SOUTH);
    }

    /**
     * Constructs a LoadGamePanel with the specified parent frame and chosen pet.
     *
     * @param parentFrame The GameFrame that manages the overall game screens.
     * @param chosenPet   The pet object chosen by the player.
     */
    public LoadGamePanel(GameFrame parentFrame, Pet chosenPet) {
        this.parentFrame = parentFrame;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Use a BorderLayout with spacing
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --------------------------------------------------
        // Title at the top
        // --------------------------------------------------
        JLabel titleLabel = StyleSheet.createStyledLabel("Load Game", 24f, Color.WHITE);
        add(titleLabel, BorderLayout.NORTH);
        // --------------------------------------------------
        // Main panel to hold each save slot side-by-side
        // --------------------------------------------------
        JPanel savesPanel = new JPanel(new GridLayout(1, 3, 20, 0)); // Adjust grid for 3 saves
        savesPanel.setOpaque(false); // Make the panel transparent

        // Create pets and populate the saves panel
        Pet[] petSaves = createPets();
        int i  = 1;
        for (Pet pet : petSaves) {
            String string_id = String.valueOf(i);
            System.out.println("Pet " + string_id + ": " + pet.getName());
            JPanel petPanel = createPetPanel(string_id, pet, chosenPet);
            i++;
            savesPanel.add(petPanel);
        }

        add(savesPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Back button at the bottom
        // --------------------------------------------------
        JButton backButton = StyleSheet.createStyledButton("Back");
        backButton.addActionListener(e -> parentFrame.showScreen("MainMenu")); // Navigate back to the main menu
        add(backButton, BorderLayout.SOUTH);
    }

    /**
     * Creates an array of Pet objects from saved data.
     *
     * @return An array of Pet objects representing the saved pets.
     */
    // Method to create pets (mock data)
    public Pet[] createPets() {
        Pet[] pets = new Pet[3];
        for (int i = 0; i < pets.length; i++) {
            String string_id = String.valueOf(i + 1);
            pets[i] = new Pet(string_id, petToJson.readJsonPetType("slot" + string_id),
                    petToJson.readJsonName("slot" + string_id),
                    petToJson.readJsonHealth("slot" + string_id),
                    petToJson.readJsonSleep("slot" + string_id),
                    petToJson.readJsonFullness("slot" + string_id),
                    petToJson.readJsonHappiness("slot" + string_id),
                    petToJson.readJsonState("slot" + string_id),
                    petToJson.readJsonPlayerScore("slot" + string_id));
        }
        return pets;
    }

    /**
     * Creates a panel for a specific pet save slot with a chosen pet.
     *
     * @param slot       The save slot identifier.
     * @param pet        The Pet object representing the saved pet.
     * @param chosenPet  The Pet object chosen by the player.
     * @return A JPanel displaying the pet's information and a select button.
     */
    // Method to create a panel for each pet save
    private JPanel createPetPanel(String slot, Pet pet) {
        JPanel petPanel = StyleSheet.createTransparentPanel(); // Use transparent panel
        petPanel.setLayout(new BorderLayout(5, 5));
        petPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        petPanel.setBackground(new Color(0, 0, 0, 150)); // Transparent black background
        petPanel.setOpaque(true); // Ensure the background is visible
        int truckWidth = 0;
        int truckHeight = 0;
                // Set truck dimensions based on pet type
                if (pet.getPetType().equals("delivery_truck")) {
                    truckWidth = 300;
                    truckHeight = 200;
                } else {
                    truckWidth = 200;
                    truckHeight = 200;
                }
        // Make the panel transparent
 
        // Increase sprite size for better visibility
        String iconPath = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";
        JPanel bouncingSpritePanel = StyleSheet.createBouncingSpritePanel(iconPath, truckWidth, truckHeight); // Adjusted size
        bouncingSpritePanel.setOpaque(false);
        petPanel.add(bouncingSpritePanel, BorderLayout.NORTH);

        // Center: Pet stats
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false); // Make the panel transparent

        JLabel saveLabel = StyleSheet.createStyledLabel("Save: " + pet.getName(), 16f, Color.WHITE);
        saveLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(saveLabel);

        JLabel scoreLabel = StyleSheet.createStyledLabel("Score: " + pet.getScore(), 14f, Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(scoreLabel);

        JLabel healthLabel = StyleSheet.createStyledLabel("Health: " + pet.getHealth() + "/100", 14f, Color.WHITE);
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(healthLabel);

        JLabel happinessLabel = StyleSheet.createStyledLabel("Happiness: " + pet.getHappiness() + "/100", 14f, Color.WHITE);
        happinessLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(happinessLabel);

        petPanel.add(infoPanel, BorderLayout.CENTER);

        // Bottom: Select button
        JButton selectButton = StyleSheet.createStyledButton("Select");
        selectButton.addActionListener(e -> {
            // Load the selected pet and switch to the game screen
            pet.setSlot("slot" + slot);
            parentFrame.onLoadGameComplete(pet);
        });
        petPanel.add(selectButton, BorderLayout.SOUTH);
        petPanel.setOpaque(false);

        return petPanel;
    }

    // Method to create a panel for each pet save
    private JPanel createPetPanel(String slot, Pet pet, Pet chosenPet) {
        JPanel petPanel = StyleSheet.createTransparentPanel(); // Use transparent panel
        petPanel.setLayout(new BorderLayout(5, 5));
        petPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        petPanel.setBackground(new Color(0, 0, 0, 150)); // Transparent black background
        petPanel.setOpaque(true); // Ensure the background is visible
        int truckWidth = 0;
        int truckHeight = 0;
                // Set truck dimensions based on pet type
                if (pet.getPetType().equals("delivery_truck")) {
                    truckWidth = 300;
                    truckHeight = 200;
                } else {
                    truckWidth = 200;
                    truckHeight = 200;
                }
        // Make the panel transparent
 
        // Increase sprite size for better visibility
        String iconPath = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";
        JPanel bouncingSpritePanel = StyleSheet.createBouncingSpritePanel(iconPath, truckWidth, truckHeight); // Adjusted size
        bouncingSpritePanel.setOpaque(false);
        petPanel.add(bouncingSpritePanel, BorderLayout.NORTH);

        // Center: Pet stats
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false); // Make the panel transparent

        JLabel saveLabel = StyleSheet.createStyledLabel("Save: " + pet.getName(), 16f, Color.WHITE);
        saveLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(saveLabel);

        JLabel scoreLabel = StyleSheet.createStyledLabel("Score: " + pet.getScore(), 14f, Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(scoreLabel);

        JLabel healthLabel = StyleSheet.createStyledLabel("Health: " + pet.getHealth() + "/100", 14f, Color.WHITE);
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(healthLabel);

        JLabel happinessLabel = StyleSheet.createStyledLabel("Happiness: " + pet.getHappiness() + "/100", 14f, Color.WHITE);
        happinessLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(happinessLabel);

        petPanel.add(infoPanel, BorderLayout.CENTER);

        // Bottom: Select button
        JButton selectButton = StyleSheet.createStyledButton("Select");
        selectButton.addActionListener(e -> {

            // Confirmation Pop Up
            PetToJson petToJson = new PetToJson();
            if ( !(petToJson.readJsonName("slot" + slot)).equals("New Pet") ){
                int option = JOptionPane.showConfirmDialog(null, "Are you sure you want to replace pet?", "New Pet", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if ( option == JOptionPane.NO_OPTION ){
                    System.out.println("Did not add new pet");
                    return;
                }
            }
            //

            // Load the selected pet and switch to the game screen
            chosenPet.setSlot("slot" + slot);
            System.out.println(chosenPet.getSlot());
            parentFrame.onLoadGameComplete(chosenPet);
            System.out.println("Selected pet: " + chosenPet.getName());
        });
        petPanel.add(selectButton, BorderLayout.SOUTH);

        return petPanel;
    }

    /**
     * Paints the background image and adjusts brightness based on global settings.
     *
     * @param g The Graphics object used for painting.
     */
    // Override paintComponent to draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        int globalBrightness = parentFrame.getGlobalBrightness();
        if (globalBrightness < 50) {
            float fraction = (50 - globalBrightness) / 50.0f;
            float alpha = fraction * 0.8f; // max 80% darkening
            g.setColor(new Color(0, 0, 0, (int)(alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        } else if (globalBrightness > 50) {
            float fraction = (globalBrightness - 50) / 50.0f;
            float alpha = fraction * 0.8f; // max 80% lightening
            g.setColor(new Color(255, 255, 255, (int)(alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}