import java.awt.*;
import javax.swing.*;

public class LoadGamePanel extends JPanel {
    private PetToJson petToJson = new PetToJson();
    private GameFrame parentFrame;
    private Image backgroundImage;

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
        JLabel titleLabel = new JLabel("Load Game", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); // White text for better visibility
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
        JLabel titleLabel = new JLabel("Load Game", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); // White text for better visibility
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

    // Method to create a panel for each pet save
    private JPanel createPetPanel(String slot, Pet pet) {
        JPanel petPanel = new JPanel(new BorderLayout(5, 5));
        petPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        petPanel.setOpaque(false); // Make the panel transparent

        // Top: Pet icon
        ImageIcon icon = null;
        try {
            String petType = pet.getPetType();
            String petState = pet.getState();
            String iconPath = "sprites/" + petType + "_" + petState + ".png"; // Adjust path as needed
            icon = new ImageIcon(iconPath);
        } catch (Exception e) {
            System.err.println("Could not load icon: " + pet.getPetType());
        }
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        petPanel.add(iconLabel, BorderLayout.NORTH);

        // Center: Pet stats
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false); // Make the panel transparent

        JLabel saveLabel = new JLabel("Save: " + pet.getName(), SwingConstants.CENTER);
        saveLabel.setFont(new Font("Arial", Font.BOLD, 16));
        saveLabel.setForeground(Color.WHITE);
        saveLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(saveLabel);

        JLabel scoreLabel = new JLabel("Score: " + pet.getScore(), SwingConstants.CENTER);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(scoreLabel);

        JLabel healthLabel = new JLabel("Health: " + pet.getHealth() + "/100", SwingConstants.CENTER);
        healthLabel.setForeground(Color.WHITE);
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(healthLabel);

        JLabel happinessLabel = new JLabel("Happiness: " + pet.getHappiness() + "/100", SwingConstants.CENTER);
        happinessLabel.setForeground(Color.WHITE);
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

        return petPanel;
    }

    // Method to create a panel for each pet save
    private JPanel createPetPanel(String slot, Pet pet, Pet chosenPet) {
        JPanel petPanel = new JPanel(new BorderLayout(5, 5));
        petPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        petPanel.setOpaque(false); // Make the panel transparent

        // Top: Pet icon
        ImageIcon icon = null;
        try {
            String petType = pet.getPetType();
            String petState = pet.getState();
            String iconPath = "sprites/" + petType + "_" + petState + ".png"; // Adjust path as needed
            icon = new ImageIcon(iconPath);
        } catch (Exception e) {
            System.err.println("Could not load icon: " + pet.getPetType());
        }
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        petPanel.add(iconLabel, BorderLayout.NORTH);

        // Center: Pet stats
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false); // Make the panel transparent

        JLabel saveLabel = new JLabel("Save: " + pet.getName(), SwingConstants.CENTER);
        saveLabel.setFont(new Font("Arial", Font.BOLD, 16));
        saveLabel.setForeground(Color.WHITE);
        saveLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(saveLabel);

        JLabel scoreLabel = new JLabel("Score: " + pet.getScore(), SwingConstants.CENTER);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(scoreLabel);

        JLabel healthLabel = new JLabel("Health: " + pet.getHealth() + "/100", SwingConstants.CENTER);
        healthLabel.setForeground(Color.WHITE);
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(healthLabel);

        JLabel happinessLabel = new JLabel("Happiness: " + pet.getHappiness() + "/100", SwingConstants.CENTER);
        happinessLabel.setForeground(Color.WHITE);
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