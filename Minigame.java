import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Minigame extends JFrame {
    private int userScore = 0;
    private int computer1Score = 0;
    private int computer2Score = 0;
    private Timer timer;
    private Inventory inventory;

    public Minigame(Inventory inventory) {
        this.inventory = inventory;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    userScore++;
                    checkForWinner();
                }
            }
        });

        timer = new Timer(1000, e -> {
            computer1Score += new Random().nextInt(3); // Computer 1 randomly presses space 0-2 times per second
            computer2Score += new Random().nextInt(3); // Computer 2 randomly presses space 0-2 times per second
            checkForWinner();
        });
        timer.start();
    }

    private void rewardWinner() {
        Random random = new Random();
        String reward = "";

        // 10% chance to get a "Wrench"
        if (random.nextInt(10) == 0) {
            reward = "Wrench";
            inventory.addWrench();

        } else {
            // Randomly select a gift or food
            String[] giftList = {"Tire-Tune up", "Window Cleaning", "Oil Change"};
            String[] foodList = {"XL Diesel", "Diesel", "Gasoline"};
            if (random.nextBoolean()) {
                reward = giftList[random.nextInt(giftList.length)];
                inventory.addGiftItem(reward);
            } else {
                reward = foodList[random.nextInt(foodList.length)];
                inventory.addFoodItem(reward);
            }
        }

        JOptionPane.showMessageDialog(this, "Congratulations! You won a " + reward + "!");
    }

    private void checkForWinner() {
        if (userScore >= 50 || computer1Score >= 50 || computer2Score >= 50) {
            timer.stop();
            if (userScore >= 50) {
                rewardWinner();
            }
            removeKeyListener(getKeyListeners()[0]);
        }
    }
}
