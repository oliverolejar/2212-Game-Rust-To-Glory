import java.awt.*;
import javax.swing.*;

public class PetSelectionPanel extends JPanel {

    private GameFrame parentFrame;
    private Image backgroundImage;

    public PetSelectionPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --------------------------------------------------
        // Top: "Choose your Pet!" title
        // --------------------------------------------------
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BorderLayout());
        JLabel titleLabel = new JLabel("Choose your Pet!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); // White text
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        add(titlePanel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center: 3 columns for each truck
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        centerPanel.setOpaque(false);

        // 1) Delivery Truck column
        centerPanel.add(createTruckPanel(
            "Delivery Truck",
            "Beginner Truck",
            "Standard Health, Happiness, Sleep and Hunger\n" +
            "Easy to take care of for a first-time Player",
            "sprites/delivery_truck_happy.png", "delivery_truck"
        ));

        // 2) Tow Truck column
        centerPanel.add(createTruckPanel(
            "Food Truck",
            "Intermediate Truck",
            "Higher Health and Happiness\n" +
            "Lower Sleep and Hunger\n" +
            "More prone to get hungry and sleepy because of worse Mileage",
            "sprites/food_truck_happy.png", "food_truck"
        ));

        // 3) Monster Truck column
        centerPanel.add(createTruckPanel(
            "Monster Truck",
            "Expert Truck",
            "Lower Health and Happiness\n" +
            "Higher Sleep and Hunger\n" +
            "Very Easily Angered, but is the most fun to play with",
            "sprites/monster_truck_happy.png", "monster_truck"
        ));

        add(centerPanel, BorderLayout.CENTER);

        // --------------------------------------------------
        // Bottom: Back button to return to Main Menu (optional)
        // --------------------------------------------------
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        bottomPanel.setOpaque(false);

        JButton backButton = createStyledButton("Back to Main Menu");
        backButton.addActionListener(e -> parentFrame.showScreen("MainMenu"));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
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

    /**
     * Utility method to create a single truck column with a "Select" button.
     */
    private JPanel createTruckPanel(String truckName, String subtitle, String description, String iconPath, String truckType) {
        JPanel truckPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        truckPanel.setLayout(new BorderLayout(5, 10));
        truckPanel.setOpaque(false);
    
        // Top icon (if you have an actual image)
        JLabel iconLabel = new JLabel(new ImageIcon(iconPath), SwingConstants.CENTER);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        truckPanel.add(iconLabel, BorderLayout.NORTH);
    
        // Center: Truck name in bold
        JLabel nameLabel = new JLabel(truckName, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 25));
        nameLabel.setForeground(Color.WHITE); // White text
        truckPanel.add(nameLabel, BorderLayout.CENTER);
    
        // Bottom panel to hold text info and the Select button
        JPanel bottomPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setOpaque(false);
    
        // Text panel for subtitle and description
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
    
        JLabel subtitleLabel = new JLabel(subtitle, SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        subtitleLabel.setForeground(Color.WHITE); // White text
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        textPanel.add(subtitleLabel);
    
        JTextArea descArea = new JTextArea(description);
        descArea.setFont(new Font("Arial", Font.PLAIN, 12));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setOpaque(false);
        descArea.setEditable(false);
        descArea.setForeground(Color.WHITE); // White text
        descArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        descArea.setAlignmentY(Component.CENTER_ALIGNMENT); // Ensure vertical centering
        textPanel.add(Box.createVerticalStrut(5)); // Add spacing
        textPanel.add(descArea);
    
        bottomPanel.add(textPanel);
        bottomPanel.add(Box.createVerticalStrut(10)); // Spacing before button
    
        // Select button
        JButton selectButton = createStyledButton("Select");
        selectButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectButton.addActionListener(e -> {
            // Pass the selected pet type to the GameFrame
            parentFrame.onPetTypeSelected(truckType, truckName);
        });
        bottomPanel.add(selectButton);
    
        truckPanel.add(bottomPanel, BorderLayout.SOUTH);
    
        return truckPanel;
    }


    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128)); // More subtle transparency for button
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        return button;
    }
}