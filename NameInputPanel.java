import java.awt.*;
import javax.swing.*;


    /**
     * The NameInputPanel class represents the screen where the player inputs a name
     * for their chosen pet. It displays the selected pet type, an image of the pet,
     * a text field for entering a name, and buttons to confirm or go back.
     */
public class NameInputPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;


    
    /**
     * Constructs a NameInputPanel with a background image, name input field,
     * and buttons for navigation.
     *
     * @param parentFrame The main game frame to manage screen transitions.
     * @param chosenPet   The type of pet chosen by the player.
     * @param petType     The display name of the pet type.
     */
    public NameInputPanel(GameFrame parentFrame, String chosenPet, String petType) {
        this.parentFrame = parentFrame;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();

        // Use a BorderLayout with spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --------------------------------------------------
        // Top: "You picked the X" label
        // --------------------------------------------------
        String topText = "You picked the " + petType + "!";
        JLabel topLabel = new JLabel(topText, SwingConstants.CENTER);
        topLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topLabel.setForeground(Color.WHITE); // White text for better visibility
        add(topLabel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center: A bordered panel with the truck icon
        // --------------------------------------------------
        JPanel iconPanel = new JPanel(new GridBagLayout());
        iconPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // Thick black border
        iconPanel.setOpaque(false); // Make the panel transparent

        // Optionally load a specific icon based on chosenPet
        ImageIcon truckIcon = null;
        try {
            switch (chosenPet) {
                case "monster_truck":
                    truckIcon = new ImageIcon(new ImageIcon("sprites/monster_truck_happy.png")
                            .getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH));
                    break;
                case "food_truck":
                    truckIcon = new ImageIcon(new ImageIcon("sprites/food_truck_happy.png")
                            .getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH));
                    break;
                case "delivery_truck":
                    truckIcon = new ImageIcon(new ImageIcon("sprites/delivery_truck_happy.png")
                            .getImage().getScaledInstance(450, 300, Image.SCALE_SMOOTH));
                    break;
                default:
                    truckIcon = new ImageIcon(new ImageIcon("sprites/delivery_truck_happy.png")
                            .getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH));
                    break;
            }
        } catch (Exception e) {
            System.err.println("Could not load icon: " + e.getMessage());
        }

        JLabel iconLabel = new JLabel(truckIcon);
        iconPanel.add(iconLabel);

        add(iconPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Bottom: Name input + buttons
        // --------------------------------------------------
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setOpaque(false); // Make the panel transparent

        // 1) Label for instructions
        JLabel instructionLabel = new JLabel("Input your new pet's name!");
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        instructionLabel.setForeground(Color.WHITE); // White text for better visibility
        bottomPanel.add(instructionLabel);

        // Small vertical gap
        bottomPanel.add(Box.createVerticalStrut(10));

        // 2) Text field
        JTextField nameField = new JTextField(20);
        nameField.setMaximumSize(new Dimension(250, 30)); // Limit the width
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomPanel.add(nameField);

        // Another gap
        bottomPanel.add(Box.createVerticalStrut(20));

        // 3) Buttons (Back & Confirm) in a FlowLayout
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false); // Make the panel transparent

        JButton backButton = StyleSheet.createStyledButton("Back");
        JButton confirmButton = StyleSheet.createStyledButton("Confirm");
        buttonPanel.add(backButton);
        buttonPanel.add(confirmButton);

        bottomPanel.add(buttonPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        // --------------------------------------------------
        // Button Actions
        // --------------------------------------------------
        // Confirm Button: Validate input, create Pet, navigate
        confirmButton.addActionListener(e -> {
            String petName = nameField.getText().trim();
            if (petName.isEmpty()) {
                JOptionPane.showMessageDialog(NameInputPanel.this,
                        "Please enter a valid pet name.");
                return;
            }

            // Create the Pet object
            Pet pet = new Pet(chosenPet, petName);
            System.out.println("Pet created: " + pet.getName());
            // Pass the pet to the and show the GameHomeFrame
            parentFrame.onNameInputComplete(pet); // Pass the pet to the GameHome
        });

        // Back Button: Return to the Pet Selection Panel
        backButton.addActionListener(e -> parentFrame.showScreen("PetSelection"));
    }

    /**
     * Overrides paintComponent to draw the background image and apply brightness effects.
     *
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
}