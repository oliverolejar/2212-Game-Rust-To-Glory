import java.awt.*;
import javax.swing.*;

public class NameInputPanel extends JPanel {

    private GameFrame parentFrame;
    private String chosenPet;  // This should be passed from the Pet Selection panel

    
    public NameInputPanel(GameFrame parentFrame, String chosenPet) {
        this.parentFrame = parentFrame;
        this.chosenPet = chosenPet;

        // Use a BorderLayout with spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --------------------------------------------------
        // Top: "You picked the X" label
        // --------------------------------------------------
        String topText = "You picked the " + chosenPet;
        JLabel topLabel = new JLabel(topText, SwingConstants.CENTER);
        topLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(topLabel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center: A bordered panel with the truck icon
        // --------------------------------------------------
        JPanel iconPanel = new JPanel(new GridBagLayout());
        iconPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // thick black border

        // Optionally load a specific icon based on chosenPet
        // For demonstration, use a placeholder or load different icons if you have them
        ImageIcon truckIcon = null;
        try {
            switch (chosenPet) {
                case "Monster Truck":
                    truckIcon = new ImageIcon("monster_truck_happy.png");
                    break;
                case "Tow Truck":
                    truckIcon = new ImageIcon("food_truck_happy.png");
                    break;
                case "Delivery Truck":
                default:
                    truckIcon = new ImageIcon("delivery_truck_happy.png");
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
        // We'll use a vertical BoxLayout for the bottom section
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // 1) Label for instructions
        JLabel instructionLabel = new JLabel("Input your new pet's name!");
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        bottomPanel.add(instructionLabel);

        // Small vertical gap
        bottomPanel.add(Box.createVerticalStrut(10));

        // 2) Text field
        JTextField nameField = new JTextField(20);
        nameField.setMaximumSize(new Dimension(250, 30)); // so it doesn't expand too wide
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomPanel.add(nameField);

        // Another gap
        bottomPanel.add(Box.createVerticalStrut(20));

        // 3) Buttons (Back & Confirm) in a FlowLayout
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton backButton = new JButton("Back");
        JButton confirmButton = new JButton("Confirm");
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

            // Determine slot based on chosen pet type
            String slot;
            switch (chosenPet) {
                case "Delivery Truck":
                    slot = "Slot1";
                    break;
                case "Tow Truck":
                    slot = "Slot2";
                    break;
                case "Monster Truck":
                    slot = "Slot3";
                    break;
                default:
                    JOptionPane.showMessageDialog(NameInputPanel.this,
                            "Invalid pet type selected.");
                    return;
            }

            // Create the Pet object
            Pet pet = new Pet(slot, chosenPet, petName, 100, 100, 100, 100, "Normal", 0);
            System.out.println("Pet created: " + pet);
            // Pass the pet to the GameHome and show the GameHomeFrame
            parentFrame.onNameInputComplete(pet); // Pass the pet to the GameHome
            parentFrame.showCommandsPanel(pet);            
        });

        // Back Button: Return to the Pet Selection Panel
        backButton.addActionListener(e -> parentFrame.showScreen("PetSelection"));
    }
}