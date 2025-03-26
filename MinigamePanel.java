import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class MinigamePanel extends JPanel {
    private int userScore = 0;
    private int computer1Score = 0;
    private int computer2Score = 0;
    private Timer timer;
    private Inventory inventory;

    // Icons for each vehicle
    private ImageIcon opponentCarIcon;
    private ImageIcon monsterTruckIcon;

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
    private final int END_X   = 700; // Where they'll end up at 50 points

    public MinigamePanel(Inventory inventory) {
        this.inventory = inventory;
        setLayout(null); // Using absolute positioning for a custom layout

        // Load icons (adjust paths or use getResource as needed)
        // For a smaller car icon (e.g., 60x60 pixels)
        opponentCarIcon = loadScaledIcon("images/car_icon.png", 60, 60);

        // For a smaller monster truck icon (e.g., 80x80 pixels)
        monsterTruckIcon = loadScaledIcon("images/monster_truck.png", 80, 80);

        // Create labels for Opponent 1, User Truck, Opponent 2
        opponent1Label = new JLabel("Opponent 1", opponentCarIcon, JLabel.CENTER);
        opponent1Label.setHorizontalTextPosition(JLabel.CENTER);
        opponent1Label.setVerticalTextPosition(JLabel.BOTTOM);
        add(opponent1Label);

        userTruckLabel = new JLabel("Your Truck", monsterTruckIcon, JLabel.CENTER);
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
        requestFocusInWindow();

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

    /**
     * Moves each label horizontally based on how close its score is to 50.
     */
    private void updatePositions() {
        // Convert each score to a fraction of the race distance (0.0 to 1.0)
        double userFraction  = Math.min(userScore, 50) / 50.0;
        double opp1Fraction  = Math.min(computer1Score, 50) / 50.0;
        double opp2Fraction  = Math.min(computer2Score, 50) / 50.0;

        // Calculate each label's x-position
        userX = START_X + (int)((END_X - START_X) * userFraction);
        opp1X = START_X + (int)((END_X - START_X) * opp1Fraction);
        opp2X = START_X + (int)((END_X - START_X) * opp2Fraction);

        // Update label bounds (y-coordinates are fixed for each lane)
        opponent1Label.setBounds(opp1X, 50, 100, 100);
        userTruckLabel.setBounds(userX, 200, 100, 100);
        opponent2Label.setBounds(opp2X, 350, 100, 100);

        // Repaint so we see the movement
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw horizontal lanes
        int topLineY = 100;   // Opponent 1 lane
        int middleLineY = 250; // Your Truck lane
        int bottomLineY = 400; // Opponent 2 lane

        g.drawLine(0, topLineY, getWidth(), topLineY);
        g.drawLine(0, middleLineY, getWidth(), middleLineY);
        g.drawLine(0, bottomLineY, getWidth(), bottomLineY);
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
            // Remove the key listener so the game cannot continue
            for (KeyListener kl : getKeyListeners()) {
                removeKeyListener(kl);
            }
        }
    }

    private void rewardWinner() {
        Random random = new Random();
        String rewardMessage = "YOU WIN\n\nRewards:\n";

        // Example: 10% chance to get a "Wrench"
        if (random.nextInt(10) == 0) {
            rewardMessage += "Wrench\n";
            inventory.addWrench();
        }

        // Randomly select a gift or food
        String[] giftList = {"Tire Tune-up", "Window Cleaning", "Oil Change"};
        String[] foodList = {"XL Diesel", "Diesel", "Gasoline"};
        if (random.nextBoolean()) {
            String gift = giftList[random.nextInt(giftList.length)];
            rewardMessage += gift + "\n";
            inventory.addGiftItem(gift);
        } else {
            String food = foodList[random.nextInt(foodList.length)];
            rewardMessage += food + "\n";
            inventory.addFoodItem(food);
        }

        // Show the 'YOU WIN' overlay with rewards
        JOptionPane.showMessageDialog(
            this,
            rewardMessage,
            "Winner!",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showLoseOverlay() {
        JOptionPane.showMessageDialog(
            this,
            "YOU LOSE\nTry again next time",
            "Defeat!",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

     // Helper method to load and scale an image
    private ImageIcon loadScaledIcon(String path, int width, int height) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image originalImage = originalIcon.getImage();
        // Scale the image smoothly
        Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    // (Optional) For quick testing outside your main flow
    public static void main(String[] args) {
        Inventory inventory = new Inventory(); // or however you instantiate it
        JFrame frame = new JFrame("Minigame Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        MinigamePanel panel = new MinigamePanel(inventory);
        frame.setContentPane(panel);
        frame.setVisible(true);
    }
}