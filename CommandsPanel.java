import java.awt.*;
import javax.swing.*;


/**
 * The CommandsPanel class represents the UI panel where the player can interact
 * with their pet by performing various commands such as feeding, playing, and
 * exercising. It also provides access to the settings screen and displays the
 * pet's current status and sprite.
 */
public class CommandsPanel extends JPanel {
    private Commands commands;
    private GameFrame parentFrame;
    private JLabel spritLabel;
    private JLabel statusLabel;

    /**
     * Constructs a CommandsPanel with the specified Commands object and parent frame.
     *
     * @param commands    The Commands object that manages the pet's actions and state.
     * @param parentFrame The GameFrame that manages the overall game screens.
     */
    public CommandsPanel(Commands commands, GameFrame parentFrame) {
        this.commands = commands;
        this.parentFrame = parentFrame;

        // Set up the panel layout
        setLayout(new BorderLayout());

        // --------------------------------------------------
        // Top Panel: Settings Button
        // --------------------------------------------------
        // Settings button on the left
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));


        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(e -> {
            // Get the parent frame and switch to Settings
            if (getParent() != null && getParent().getParent() instanceof GameFrame) {
                GameFrame frame = (GameFrame) getParent().getParent();
                frame.showScreen("Settings");
            }
        });
        buttonPanel.add(settingsButton);
        topPanel.add(buttonPanel, BorderLayout.WEST);

        // Status label in the center
        statusLabel = new JLabel("Pet Status", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        topPanel.add(statusLabel, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center Panel: Display a Sprite
        // --------------------------------------------------
        JLabel spriteLabel = new JLabel();
        spriteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        spriteLabel.setVerticalAlignment(SwingConstants.CENTER);
        spriteLabel.setIcon(new ImageIcon("path/to/your/sprite.png")); // Replace with your sprite's path
        add(spriteLabel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Bottom Panel: Command Buttons in a Row
        // --------------------------------------------------

        // Add buttons for each command
        JButton feedButton = new JButton("Feed");
        JButton playButton = new JButton("Play");
        JButton goToBedButton = new JButton("Go to Bed");
        JButton takeToMechanicButton = new JButton("Take to Mechanic");
        JButton giveGiftButton = new JButton("Give Gift");
        JButton exercizeButton = new JButton("Exercize");

        // Add action listeners to the buttons
        feedButton.addActionListener(e -> {
            commands.feed();
            updatePetState();
        });

        playButton.addActionListener(e -> {
            commands.play();
            updatePetState();
        });

        goToBedButton.addActionListener(e -> {
            commands.goToBed();
            updatePetState();
        });

        takeToMechanicButton.addActionListener(e -> {
            commands.takeToMechanic();
            updatePetState();
        });

        giveGiftButton.addActionListener(e -> {
            commands.giveGift();
            updatePetState();
        });

        exercizeButton.addActionListener(e -> {
            commands.exercize();
            updatePetState();
        });

        // Add buttons to the panel
        buttonPanel.add(feedButton);
        buttonPanel.add(playButton);
        buttonPanel.add(goToBedButton);
        buttonPanel.add(takeToMechanicButton);
        buttonPanel.add(giveGiftButton);
        buttonPanel.add(exercizeButton);

        // Add the button panel to the commands panel
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Updates the pet object in the Commands instance and refreshes the UI.
     *
     * @param pet The new Pet object to be managed by the Commands instance.
     */
    public void updatePet(Pet pet) {
        commands.pet = pet;
        updatePetState(); // Refresh the UI
    }

    /**
     * Updates the pet's state and refreshes the UI components.
     * This method should be implemented to update the status label, sprite,
     * and any other UI elements that reflect the pet's current state.
     */
    private void updatePetState() {
        // Update the pet state (implement as needed)
    }
}