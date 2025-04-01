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
    private int truckWidth;  // Declare truck dimensions as instance variables
    private int truckHeight;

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
        this.parentFrame = parentFrame;
        this.inventory = inventory;

        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        setLayout(null); // Using absolute positioning for a custom layout

        // Dummy pet sprite for testing
        String petSprite = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";

        // Load icons with larger dimensions
        opponentCarIcon = loadScaledIcon("sprites/food_truck_mad.png", 300, 300); // Increased size
         // Set truck dimensions based on pet type
         if (pet.getPetType().equals("delivery_truck")) {
            truckWidth = 550;
            truckHeight = 300;
        } else {
            truckWidth = 300;
            truckHeight = 300;
        }
        petCarIcon = loadScaledIcon(petSprite, truckWidth, truckHeight); // Increased size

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

    private void updatePositions() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int scaledStartX = (int) (panelWidth * 0.05);
        int scaledEndX = (int) (panelWidth * 0.9);

        // Update fractions based on the new winning condition (25 presses)
        double userFraction = Math.min(userScore, 25) / 25.0;
        double opp1Fraction = Math.min(computer1Score, 25) / 25.0;
        double opp2Fraction = Math.min(computer2Score, 25) / 25.0;

        userX = scaledStartX + (int) ((scaledEndX - scaledStartX) * userFraction);
        opp1X = scaledStartX + (int) ((scaledEndX - scaledStartX) * opp1Fraction);
        opp2X = scaledStartX + (int) ((scaledEndX - scaledStartX) * opp2Fraction);

        int laneHeight = panelHeight / 5;

        // Update label bounds with larger sizes
        opponent1Label.setBounds(opp1X, laneHeight, 300, 300); // Increased size
        userTruckLabel.setBounds(userX, laneHeight * 2, 600, 300); // Increased size
        opponent2Label.setBounds(opp2X, laneHeight * 3, 300, 300); // Increased size

        instructionLabel.setBounds(0, panelHeight - 50, panelWidth, 30);

        repaint();
    }
    
    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow(); // Request focus when the panel is added to the container
    }

 

    private void checkForWinner() {
        // Update the winning condition to 25 presses
        if (userScore >= 25 || computer1Score >= 25 || computer2Score >= 25) {
            timer.stop();
            if (userScore >= 25) {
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