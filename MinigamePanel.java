import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;
import javax.swing.*;

/**
 * MinigamePanel represents the racing minigame where the user competes against two opponents.
 * The user presses the SPACE key to move their truck forward, while opponents move automatically.
 * @author Arjun Krishnatry
 */
public class MinigamePanel extends JPanel {
    private int userScore = 0; // User's score based on SPACE key presses
    private int computer1Score = 0; // Opponent 1's score
    private int computer2Score = 0; // Opponent 2's score
    private Timer timer; // Timer to update opponent scores
    private Inventory inventory; // Reference to the player's inventory
    private GameFrame parentFrame; // Reference to the parent frame
    private int truckWidth; // Width of the user's truck
    private int truckHeight; // Height of the user's truck

    // Icons for each vehicle
    private ImageIcon opponentCarIcon; // Icon for opponent trucks
    private ImageIcon petCarIcon; // Icon for the user's truck

    // JLabels for each lane
    private JLabel opponent1Label; // Label for opponent 1
    private JLabel userTruckLabel; // Label for the user's truck
    private JLabel opponent2Label; // Label for opponent 2

    // Instruction label at the bottom
    private JLabel instructionLabel; // Label to display game instructions

    // X-coordinates for each label (updated dynamically)
    private int userX;
    private int opp1X;
    private int opp2X;

    // The left and right bounds for the race
    private final int START_X = 50; // Starting X-coordinate for all trucks
    private final int END_X = 700; // Ending X-coordinate for the race

    private Image backgroundImage; // Background image for the minigame

    /**
     * Constructor for MinigamePanel.
     * Initializes the game panel, loads assets, and sets up the game logic.
     *
     * @param parentFrame The parent frame that contains this panel.
     * @param inventory   The player's inventory to store rewards.
     * @param pet         The player's pet, used to determine truck type and appearance.
     */
    public MinigamePanel(GameFrame parentFrame, Inventory inventory, Pet pet) {
        this.parentFrame = parentFrame;
        this.inventory = inventory;

        // Load the background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        setLayout(null); // Using absolute positioning for a custom layout

        // Load the user's truck sprite based on the pet type and state
        String petSprite = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";

        // Load icons with larger dimensions
        opponentCarIcon = loadScaledIcon("sprites/food_truck_mad.png", 300, 300); // Opponent truck size
        if (pet.getPetType().equals("delivery_truck")) {
            truckWidth = 550;
            truckHeight = 300;
        } else {
            truckWidth = 300;
            truckHeight = 300;
        }
        petCarIcon = loadScaledIcon(petSprite, truckWidth, truckHeight); // User truck size

        // Create labels for Opponent 1, User Truck, Opponent 2
        opponent1Label = new JLabel("Opponent 1", opponentCarIcon, JLabel.CENTER);
        opponent1Label.setHorizontalTextPosition(JLabel.CENTER);
        opponent1Label.setVerticalTextPosition(JLabel.BOTTOM);
        add(opponent1Label);

        userTruckLabel = new JLabel("Your Truck", petCarIcon, JLabel.CENTER);
        userTruckLabel.setHorizontalTextPosition(JLabel.CENTER);
        userTruckLabel.setVerticalTextPosition(JLabel.BOTTOM);
        add(userTruckLabel);

        opponent2Label = new JLabel("Opponent 2", opponentCarIcon, JLabel.CENTER);
        opponent2Label.setHorizontalTextPosition(JLabel.CENTER);
        opponent2Label.setVerticalTextPosition(JLabel.BOTTOM);
        add(opponent2Label);

        // Label at the bottom with instructions
        instructionLabel = new JLabel("Press SPACE Fast and beat the other cars!", JLabel.CENTER);
        instructionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(instructionLabel);

        // Initialize positions (so they start at the left)
        userX = START_X;
        opp1X = START_X;
        opp2X = START_X;

        setFocusable(true);

        // Key listener for SPACE presses (increments userScore)
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    userScore++;
                    updatePositions();
                    checkForWinner();
                }
            }
        });

        // Timer that increments the computers' scores every second
        timer = new Timer(1000, e -> {
            computer1Score += new Random().nextInt(3);
            computer2Score += new Random().nextInt(3);
            updatePositions();
            checkForWinner();
        });
        timer.start();
    }

    /**
     * Updates the positions of the trucks based on their scores.
     */
    private void updatePositions() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int scaledStartX = (int) (panelWidth * 0.05);
        int scaledEndX = (int) (panelWidth * 0.9);

        // Update fractions based on the winning condition (25 presses)
        double userFraction = Math.min(userScore, 25) / 25.0;
        double opp1Fraction = Math.min(computer1Score, 25) / 25.0;
        double opp2Fraction = Math.min(computer2Score, 25) / 25.0;

        userX = scaledStartX + (int) ((scaledEndX - scaledStartX) * userFraction);
        opp1X = scaledStartX + (int) ((scaledEndX - scaledStartX) * opp1Fraction);
        opp2X = scaledStartX + (int) ((scaledEndX - scaledStartX) * opp2Fraction);

        int laneHeight = panelHeight / 5;

        // Update label bounds with larger sizes
        opponent1Label.setBounds(opp1X, laneHeight, 300, 300); // Opponent 1 size
        userTruckLabel.setBounds(userX, laneHeight * 2, 600, 300); // User truck size
        opponent2Label.setBounds(opp2X, laneHeight * 3, 300, 300); // Opponent 2 size

        instructionLabel.setBounds(0, panelHeight - 50, panelWidth, 30);

        repaint();
    }

    /**
     * Checks if there is a winner and stops the game if someone wins.
     */
    private void checkForWinner() {
        if (userScore >= 25 || computer1Score >= 25 || computer2Score >= 25) {
            timer.stop();
            if (userScore >= 25) {
                rewardWinner();
            } else {
                showLoseOverlay();
            }
        }
    }

    /**
     * Rewards the user with random items if they win the game.
     */
    private void rewardWinner() {
        StringBuilder rewardMessage = new StringBuilder("YOU WIN\nCongratulations!\n\nRewards:\n");

        // Arrays showing what the potential rewards are
        String[] foodItems = {"Diesel", "Gasoline", "XL Diesel"};
        String[] giftItems = {"Tire Tune-up", "Window Cleaning", "Oil Change"};

        Random random = new Random();

        // Randomly select 2 rewards
        // 0 = food, 1 = gift, 2 = wrench
        for (int i = 0; i < 2; i++) {
            int rewardType = random.nextInt(3);
            if (rewardType == 0) {
                String food = foodItems[random.nextInt(foodItems.length)];
                inventory.addFoodItem(food);
                rewardMessage.append(food).append("\n");
            } else if (rewardType == 1) {
                String gift = giftItems[random.nextInt(giftItems.length)];
                inventory.addGiftItem(gift);
                rewardMessage.append(gift).append("\n");
            } else {
                inventory.addWrench();
                rewardMessage.append("Wrench").append("\n");
            }
        }
        // Show the rewards in a message dialog
        JOptionPane.showMessageDialog(this, rewardMessage.toString(), "Winner!", JOptionPane.INFORMATION_MESSAGE);
        parentFrame.showScreen("GameHome");
    }

    /**
     * Displays a message if the user loses the game.
     */
    private void showLoseOverlay() {
        JOptionPane.showMessageDialog(this, "YOU LOSE\nTry again next time", "Defeat!", JOptionPane.INFORMATION_MESSAGE);
        parentFrame.showScreen("GameHome");
    }

    /**
     * Loads and scales an image from the given path.
     *
     * @param path   The path to the image file.
     * @param width  The desired width of the image.
     * @param height The desired height of the image.
     * @return A scaled ImageIcon of the Truck.
     */
    private ImageIcon loadScaledIcon(String path, int width, int height) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image originalImage = originalIcon.getImage();
        Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    /**
     * Paints the background and applies brightness adjustments.
     *
     * @param g The Graphics object used for painting.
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
            float alpha = fraction * 0.8f;
            g.setColor(new Color(0, 0, 0, (int) (alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        } else if (globalBrightness > 50) {
            float fraction = (globalBrightness - 50) / 50.0f;
            float alpha = fraction * 0.8f;
            g.setColor(new Color(255, 255, 255, (int) (alpha * 255)));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}