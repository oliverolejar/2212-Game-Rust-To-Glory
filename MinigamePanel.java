import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;
import javax.swing.*;

public class MinigamePanel extends JPanel {
    private int userScore = 0;
    private int computer1Score = 0;
    private int computer2Score = 0;
    private Timer timer;
    private Inventory inventory;
    private GameFrame parentFrame; // Reference to the parent frame

    // Icons for each vehicle
    private ImageIcon opponentCarIcon;
    private ImageIcon petCarIcon;

    // JLabels for each lane
    private JLabel opponent1Label;
    private JLabel userTruckLabel;
    private JLabel opponent2Label;

    // Instruction label at bottom
    private JLabel instructionLabel;

    // X-coordinates for each label (we'll recalculate in updatePositions())
    private int userX;
    private int opp1X;
    private int opp2X;

    // The left and right bounds for the race
    private final int START_X = 50;
    private final int END_X = 700; // Where they'll end up at 50 points

    private Image backgroundImage;

    public MinigamePanel(GameFrame parentFrame, Inventory inventory, Pet pet) {
        this.parentFrame = parentFrame; // Store reference to the parent frame
        this.inventory = inventory;

        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));



        // Dummy pet sprite for testing
        String petSprite = "images/car_icon.png";

        setLayout(null); // Using absolute positioning for a custom layout

        // Load icons (adjust paths or use getResource as needed)
        opponentCarIcon = loadScaledIcon("images/car_icon.png", 60, 60);
        petCarIcon = loadScaledIcon(petSprite, 80, 80);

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
        instructionLabel.setBounds(0, 480, 800, 30); // Adjust size as needed
        add(instructionLabel);

        // Initialize positions (so they start at the left)
        userX = START_X;
        opp1X = START_X;
        opp2X = START_X;

        // Position the labels
        updatePositions();

        // Make this panel focusable so it can receive key events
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
            // Each opponent randomly gains 0–2 points
            computer1Score += new Random().nextInt(3);
            computer2Score += new Random().nextInt(3);
            updatePositions();
            checkForWinner();
        });
        timer.start();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow(); // Request focus when the panel is added to the container
    }

    /**
     * Moves each label horizontally based on how close its score is to 50.
     */
    private void updatePositions() {
        // Convert each score to a fraction of the race distance (0.0 to 1.0)
        double userFraction = Math.min(userScore, 50) / 50.0;
        double opp1Fraction = Math.min(computer1Score, 50) / 50.0;
        double opp2Fraction = Math.min(computer2Score, 50) / 50.0;

        // Calculate each label's x-position
        userX = START_X + (int) ((END_X - START_X) * userFraction);
        opp1X = START_X + (int) ((END_X - START_X) * opp1Fraction);
        opp2X = START_X + (int) ((END_X - START_X) * opp2Fraction);

        // Update label bounds (y-coordinates are fixed for each lane)
        opponent1Label.setBounds(opp1X, 50, 100, 100);
        userTruckLabel.setBounds(userX, 200, 100, 100);
        opponent2Label.setBounds(opp2X, 350, 100, 100);

        // Repaint so we see the movement
        repaint();
    }

    private void checkForWinner() {
        if (userScore >= 50 || computer1Score >= 50 || computer2Score >= 50) {
            timer.stop();
            if (userScore >= 50) {
                // Player wins
                rewardWinner();
            } else {
                // Opponent wins
                showLoseOverlay();
            }
        }
    }

    private void rewardWinner() {
        // Generate a reward message
        StringBuilder rewardMessage = new StringBuilder("YOU WIN\nCongratulations!\n\nRewards:\n");

        // List of possible items
        String[] foodItems = {"Diesel", "Gasoline", "XL Diesel"};
        String[] giftItems = {"Tire Tune-up", "Window Cleaning", "Oil Change"};

        Random random = new Random();

        // Add 2 random items to the inventory
        for (int i = 0; i < 2; i++) {
            int rewardType = random.nextInt(3); // 0 = food, 1 = gift, 2 = wrench
            if (rewardType == 0) {
                // Add a random food item
                String food = foodItems[random.nextInt(foodItems.length)];
                inventory.addFoodItem(food);
                rewardMessage.append(food).append("\n");
            } else if (rewardType == 1) {
                // Add a random gift item
                String gift = giftItems[random.nextInt(giftItems.length)];
                inventory.addGiftItem(gift);
                rewardMessage.append(gift).append("\n");
            } else {
                // Add a wrench
                inventory.addWrench();
                rewardMessage.append("Wrench").append("\n");
            }
        }

        // Show the reward message
        JOptionPane.showMessageDialog(
            this,
            rewardMessage.toString(),
            "Winner!",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Navigate back to GameHomeFrame
        parentFrame.showScreen("GameHome");
    }

    private void showLoseOverlay() {
        JOptionPane.showMessageDialog(
            this,
            "YOU LOSE\nTry again next time",
            "Defeat!",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Navigate back to GameHomeFrame
        parentFrame.showScreen("GameHome");
    }

    // Helper method to load and scale an image
    private ImageIcon loadScaledIcon(String path, int width, int height) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image originalImage = originalIcon.getImage();
        // Scale the image smoothly
        Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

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