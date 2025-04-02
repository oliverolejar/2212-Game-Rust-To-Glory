import java.awt.*;
import javax.swing.*;



/**
 * Panel that allows the player to select a pet
 * 
 * Allows user to select a pet and then sends that pet to whatever class will need it
 */
public class PetSelectionPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;

    /**
     * Constructor for the panel
     * Initializes components and creates panels
     *
     * @param parentFrame The parent frame that manages screen transitions.
     */
    public PetSelectionPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title at the top
        JLabel titleLabel = StyleSheet.createStyledLabel("Choose your Pet!", 24f, Color.WHITE);
        add(titleLabel, BorderLayout.NORTH);

        // Center: Panel to hold truck types and truck panels
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);
        // Truck panels
        JPanel truckPanels = new JPanel(new GridLayout(1, 3, 20, 0));
        truckPanels.setOpaque(false);

        // Add truck panels
        truckPanels.add(createTruckPanel("Delivery Truck", "Beginner Truck", "Standard Health, Happiness, Sleep and Hunger\nEasy to take care of for a first-time Player", "sprites/delivery_truck_happy.png", "delivery_truck"));
        truckPanels.add(createTruckPanel("Food Truck", "Intermediate Truck", "Higher Health and Happiness\nLower Sleep and Hunger\nMore prone to get hungry and sleepy because of worse Mileage", "sprites/food_truck_happy.png", "food_truck"));
        truckPanels.add(createTruckPanel("Monster Truck", "Expert Truck", "Lower Health and Happiness\nHigher Sleep and Hunger\nVery Easily Angered, but is the most fun to play with", "sprites/monster_truck_happy.png", "monster_truck"));

        centerPanel.add(truckPanels, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Back button at the bottom
        JButton backButton = StyleSheet.createStyledButton("Back to Main Menu");
        backButton.addActionListener(e -> parentFrame.showScreen("MainMenu"));
        add(backButton, BorderLayout.SOUTH);
    }

    /**
     * Overrides paintComponent to draw the background image
     * @param g The Graphics object to draw on.
     */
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

    /**
     * Utility method to create a single truck column with a "Select" button.
     * @param truckname Name of truck that is to be displayed
     * @param subtitle to display the subtitle of the truck
     * @param description description of trucks positive/negatives
     * @param icon path path that the truck icon is stored in
     * @param truckType type of truck that is shown
     */
    private JPanel createTruckPanel(String truckName, String subtitle, String description, String iconPath, String truckType) {
        JPanel truckPanel = StyleSheet.createTransparentPanel(); // Use transparent panel
        truckPanel.setLayout(new BorderLayout(5, 5));
        truckPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        truckPanel.setBackground(new Color(0, 0, 0, 150)); // Transparent black background
        truckPanel.setOpaque(true); // Ensure the background is visible

        int truckWidth = 0;
        int truckHeight = 0;
        // Set truck dimensions based on pet type
        if (truckType.equals("delivery_truck")) {
            truckWidth = 300;
            truckHeight = 200;
        } else {
            truckWidth = 200;
            truckHeight = 200;
        }

        // Increase sprite size for better visibility
        JPanel bouncingSpritePanel = StyleSheet.createBouncingSpritePanel(iconPath, truckWidth, truckHeight); // Adjusted size
        bouncingSpritePanel.setOpaque(false);
        bouncingSpritePanel.setBackground(new Color(0, 0, 0, 150)); 
        truckPanel.add(bouncingSpritePanel, BorderLayout.NORTH);

        // Center: Description panel
        JPanel descriptionPanel = new JPanel(); // Use transparent panel
        descriptionPanel.setLayout(new BoxLayout(descriptionPanel, BoxLayout.Y_AXIS));
        descriptionPanel.setOpaque(false); // Make the panel transparent

        JLabel nameLabel = StyleSheet.createStyledLabel(truckName, 20f, Color.WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descriptionPanel.add(nameLabel);
        descriptionPanel.add(Box.createVerticalStrut(20)); // Add spacing

        JLabel subtitleLabel = StyleSheet.createStyledLabel(subtitle, 16f, Color.WHITE);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descriptionPanel.add(subtitleLabel);
        descriptionPanel.add(Box.createVerticalStrut(10)); // Add spacing

        JLabel descLabel = StyleSheet.createStyledLabel(
            "<html><div style='text-align: center;'>" + description.replace("\n", "<br>") + "</div></html>", 
            14f, 
            Color.WHITE
        );
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descriptionPanel.add(Box.createVerticalStrut(5)); // Add spacing
        descriptionPanel.add(descLabel);

        truckPanel.add(descriptionPanel, BorderLayout.CENTER);

        // Bottom: Select button
        JButton selectButton = StyleSheet.createStyledButton("Select");
        selectButton.addActionListener(e -> {
            // Pass the selected pet type to the GameFrame
            parentFrame.onPetTypeSelected(truckType, truckName);
        });
        truckPanel.add(selectButton, BorderLayout.SOUTH);
        truckPanel.setOpaque(false);

        return truckPanel;
    }
}