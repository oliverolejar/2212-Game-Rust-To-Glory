import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Example panel to display multiple pet saves in a grid layout.
 */
public class LoadGamePanel extends JPanel {
    PetToJson petToJson = new PetToJson();
    private GameFrame parentFrame;
    /**
     * A simple inner class to hold pet/save data.
    *
     * Constructor takes in an array of PetSave objects and lays them out.
     */

    public LoadGamePanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
    }


    public Pet[] createPets(){
        Pet[] pets = new Pet[3];
        for (int i = 0; i < pets.length; i++) {
            String string_id = String.valueOf(i+1);
            pets[i] = new Pet(string_id,petToJson.readJsonPetType("slot" + string_id), 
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


    public LoadGamePanel(Pet[] petSaves) {
        setLayout(new BorderLayout(10, 10));

        // Title at the top
        JLabel titleLabel = new JLabel("Load Game", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        // Main panel to hold each save slot side-by-side
        // Adjust rows/columns as needed. This example uses 1 row with 'petSaves.length' columns.
        JPanel savesPanel = new JPanel(new GridLayout(1, petSaves.length, 20, 0));

        // For each pet save, create a sub-panel
        for (int i = 0; i < petSaves.length; i++) {
            Pet pet = petSaves[i];
            JPanel petPanel = new JPanel();
            petPanel.setLayout(new BorderLayout(5, 5));
            petPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            // Top: Pet icon (if available)
            ImageIcon icon = null;
            try {
                icon = new ImageIcon(pet.getPetType());
            } catch (Exception e) {
                // Fallback or handle missing image
                System.err.println("Could not load icon: " + pet.getPetType());
            }
            JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
            iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
            petPanel.add(iconLabel, BorderLayout.NORTH);

            // Center: Pet stats
            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
            infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            // Label like "Save 1", "Save 2", etc.
            JLabel saveLabel = new JLabel("Save " + (i + 1), SwingConstants.CENTER);
            saveLabel.setFont(new Font("Arial", Font.BOLD, 16));
            saveLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(saveLabel);

            // Display the pet’s type
            JLabel typeLabel = new JLabel(pet.getPetType(), SwingConstants.CENTER);
            typeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(typeLabel);

            // Score
            JLabel scoreLabel = new JLabel("Score: " + pet.getScore(), SwingConstants.CENTER);
            scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(scoreLabel);

            // Hunger
            JLabel hungerLabel = new JLabel("Hunger: " + pet.getFullness() + "/100", SwingConstants.CENTER);
            hungerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(hungerLabel);

            // Happiness
            JLabel happinessLabel = new JLabel("Happiness: " + pet.getHappiness() + "/100", SwingConstants.CENTER);
            happinessLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(happinessLabel);

            // Sleep
            JLabel sleepLabel = new JLabel("Sleep: " + pet.getSleep() + "/100", SwingConstants.CENTER);
            sleepLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(sleepLabel);

            // Health
            JLabel healthLabel = new JLabel("Health: " + pet.getHealth() + "/100", SwingConstants.CENTER);
            healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(healthLabel);

            petPanel.add(infoPanel, BorderLayout.CENTER);

            // Bottom: A button to select this pet/save
            JButton selectButton = new JButton("Select");
            selectButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Handle the selection of this pet/save
                    System.out.println("Selected: " + pet.getPetType());
                    // Here you would typically switch to the game screen with this pet
                }
            });
            petPanel.add(selectButton, BorderLayout.SOUTH);

            // Add this pet panel to the saves panel
            savesPanel.add(petPanel);
        }

        // Add the saves panel to the center of the main layout
        add(savesPanel, BorderLayout.CENTER);
    }

}