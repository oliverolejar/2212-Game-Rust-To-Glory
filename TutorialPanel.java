import javax.swing.*; 
import java.awt.*;
import java.awt.event.*;

public class TutorialPanel extends JPanel {
    private GameFrame parentFrame;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JButton backButton;
    private JButton nextButton;
    private int currentIndex = 0;
    
    // Tutorial steps text 
    private String[] tutorialSteps = {
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Welcome to Rust To Glory!</h2>"
      + "<p>In this game, you care for your truck pet. Choose from three types:</p>"
      + "<ul><li>Delivery Truck</li><li>Food Truck</li><li>Monster Truck</li></ul>"
      + "</div></html>", 
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Getting Started</h2>"
      + "<p>From the Main Menu, you can start a new Truck Journey, load a saved game, or access Parental Controls and Settings.</p>"
      + "<p>Your adventure begins by selecting your truck type and naming your pet.</p>"
      + "</div></html>",
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Managing Your Truck</h2>"
      + "<p>Monitor vital stats like Health, Sleep, Fullness, and Happiness.</p>"
      + "<p>Use commands such as Feed, Play, Go To Bed, Take To Mechanic, Give Gift, and Exercise to keep your truck in top shape.</p>"
      + "</div></html>",
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Mini-Games & Rewards</h2>"
      + "<p>Race in mini-games by pressing SPACE quickly to beat your opponents.</p>"
      + "<p>Reach 50 points to win rewards like extra fuel, gifts, or a rare wrench.</p>"
      + "</div></html>",
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Inventory & Upgrades</h2>"
      + "<p>Earn rewards and manage your inventory to boost your truck.</p>"
      + "<p>Access items like Diesel, Gasoline, Tire Tune-up, and Oil Change to keep your truck running at its best.</p>"
      + "</div></html>",
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Parental Controls</h2>"
      + "<p>Parents can set playtime limits and monitor game statistics for a balanced experience.</p>"
      + "</div></html>",
      
        "<html><div style='color:white; font-family:\"Press Start 2P\", Arial, sans-serif;'>"
      + "<h2>Tutorial Complete!</h2>"
      + "<p>Now you're ready to begin your Truck Journey. Enjoy Rust To Glory and take excellent care of your truck pet!</p>"
      + "</div></html>"
    };
    
    // Background image for the panel
    private Image backgroundImage;
    
    public TutorialPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        // Load background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        
        // Top panel: semi-transparent black background with white border 
        JPanel topPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 5));
        JLabel titleLabel = new JLabel("<html><center><h1 style='color:white;'>Tutorial</h1></center></html>", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Press Start 2P", Font.BOLD, 48));
        topPanel.add(titleLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel using CardLayout for tutorial steps
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setOpaque(false);
        for (int i = 0; i < tutorialSteps.length; i++) {
            cardPanel.add(createStepPanel(i), "Step" + i);
        }
        add(cardPanel, BorderLayout.CENTER);
        
        // Bottom panel: navigation buttons 
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setOpaque(false);
        backButton = createStyledButton("Back");
        nextButton = createStyledButton("Next");
        bottomPanel.add(backButton);
        bottomPanel.add(nextButton);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Navigation actions
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentIndex > 0) {
                    currentIndex--;
                    cardLayout.previous(cardPanel);
                    nextButton.setText("Next");
                }
            }
        });
        
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentIndex < tutorialSteps.length - 1) {
                    currentIndex++;
                    cardLayout.next(cardPanel);
                    if (currentIndex == tutorialSteps.length - 1) {
                        nextButton.setText("Finish");
                    }
                } else {
                    // Reset tutorial state for next time
                    currentIndex = 0;
                    cardLayout.first(cardPanel);
                    nextButton.setText("Next");
                    parentFrame.showScreen("MainMenu");
                }
            }
        });
    }
    
    private JPanel createStepPanel(int stepIndex) {
        // Outer panel to center the content
        JPanel stepPanel = new JPanel(new GridBagLayout());
        stepPanel.setOpaque(false);

        
        // Content box with semi-transparent black background and white border
        JPanel contentBox = new JPanel(new BorderLayout(10, 10));
        contentBox.setBackground(new Color(0, 0, 0, 180)); 
        contentBox.setPreferredSize(new Dimension(1200, 300));
        contentBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 5),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Image panel for the step
        JPanel imagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        imagePanel.setOpaque(false);
        switch (stepIndex) {
            case 0:
                // Step 0: Three truck sprites side by side
                imagePanel.add(scaleLabel("sprites/delivery_truck_mad.png", 150, 150));
                imagePanel.add(scaleLabel("sprites/food_truck_happy.png", 150, 150));
                imagePanel.add(scaleLabel("sprites/monster_truck_normal.png", 150, 150));
                break;
            case 1:
                // Step 1: Getting Started -> show car icon
                imagePanel.add(scaleLabel("images/car_icon.png", 150, 150));
                break;
            case 2:
                // Step 2: Managing Your Truck -> show commands icon
                imagePanel.add(scaleLabel("images/commandsicon.png", 150, 150));
                break;
            case 3:
                // Step 3: Mini-Games & Rewards -> show wrench and diesel images
                imagePanel.add(scaleLabel("images/wrench.png", 150, 150));
                imagePanel.add(scaleLabel("images/diesel.png", 150, 150));
                break;
            case 4:
                // Step 4: Inventory & Upgrades -> grid: tire, oil change, diesel, gasoline
                imagePanel.setLayout(new GridLayout(2, 2, 10, 10));
                imagePanel.add(scaleLabel("images/tire.png", 100, 100));
                imagePanel.add(scaleLabel("images/oil_change.png", 100, 100));
                imagePanel.add(scaleLabel("images/diesel.png", 100, 100));
                imagePanel.add(scaleLabel("images/gasoline.png", 100, 100));
                break;
            case 5:
                // Step 5: Parental Controls -> show parental controls image
                imagePanel.add(scaleLabel("images/parentalcontrols.png", 150, 150));
                break;
            case 6:
                // Step 6: Tutorial Complete -> show tutorial image
                imagePanel.add(scaleLabel("images/tutorial.png", 150, 150));
                break;
            default:
                imagePanel = null;
        }
        
        // Create a text pane 
        JTextPane textPane = new JTextPane();
        textPane.setContentType("text/html");
        textPane.setText(tutorialSteps[stepIndex]);
        textPane.setEditable(false);
        textPane.setOpaque(false);
        textPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add image panel and text pane to the content box
        if (imagePanel != null) {
            contentBox.add(imagePanel, BorderLayout.WEST);
        }
        contentBox.add(textPane, BorderLayout.CENTER);
        
        // Center the content box within the step panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        stepPanel.add(contentBox, gbc);
        
        return stepPanel;
    }
    
    // Creates a JLabel with a scaled icon from the specified path.
    private JLabel scaleLabel(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);
        Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new JLabel(new ImageIcon(scaled));
    }
    
    // Creates a styled button with a semi-transparent black background and white text/border.
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(0, 0, 0, 128));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        button.setFont(new Font("Press Start 2P", Font.BOLD, 14));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        return button;
    }
    
    // Draw the background image behind all components.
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












