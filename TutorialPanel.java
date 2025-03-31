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
        "<html><h2>Welcome to Rust To Glory!</h2>"
      + "<p>In this game, you care for your truck pet. Choose from three types:</p>"
      + "<ul><li>Delivery Truck</li><li>Food Truck</li><li>Monster Truck</li></ul></html>",
        
        "<html><h2>Getting Started</h2>"
      + "<p>From the Main Menu, you can start a new Truck Journey, load a saved game, "
      + "or access Parental Controls and Settings.</p>"
      + "<p>Your adventure begins by selecting your truck type and naming your pet.</p></html>",
        
        "<html><h2>Managing Your Truck</h2>"
      + "<p>Monitor vital stats like Health, Sleep, Fullness, and Happiness.</p>"
      + "<p>Use commands such as Feed, Play, Go To Bed, Take To Mechanic, Give Gift, and Exercise "
      + "to keep your truck in top shape.</p></html>",
        
        "<html><h2>Mini-Games & Rewards</h2>"
      + "<p>Race in mini-games by pressing SPACE quickly to beat your opponents.</p>"
      + "<p>Reach 50 points to win rewards like extra fuel, gifts, or a rare wrench.</p></html>",
        
        "<html><h2>Inventory & Upgrades</h2>"
      + "<p>Earn rewards and manage your inventory to boost your truck.</p>"
      + "<p>Access items like Diesel, Gasoline, Tire Tune-up, and Oil Change to keep your truck running at its best.</p></html>",
        
        "<html><h2>Parental Controls</h2>"
      + "<p>Parents can set playtime limits and monitor game statistics for a balanced experience.</p></html>",
        
        "<html><h2>Tutorial Complete!</h2>"
      + "<p>Now you're ready to begin your Truck Journey. Enjoy Rust To Glory and take excellent care of your truck pet!</p></html>"
    };
    
    // Corresponding images for each step 
    private String[] tutorialImages = {
        "images/monster_truck.png",
        "images/car_icon.png",
        "images/diesel.png",
        "images/tire.png",
        "images/oil_change.png",
        "images/window_cleaning.png",
        "images/wrench.png"
    };
    
    // Background image for the panel
    private Image backgroundImage;
    
    public TutorialPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
        // Set layout and padding 
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Load background image
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        
        // Top panel with title in a semi-transparent black box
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
        JLabel titleLabel = new JLabel("<html><center><h1 style='color:white;'>Tutorial</h1></center></html>", SwingConstants.CENTER);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel using CardLayout for tutorial steps
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        
        // For each step, create a panel with an image on the left and text on the right
        for (int i = 0; i < tutorialSteps.length; i++) {
            JPanel stepPanel = new JPanel(new BorderLayout(10, 10));
            stepPanel.setOpaque(false);
            
            // Load image icon
            ImageIcon stepIcon = new ImageIcon(tutorialImages[i]);
            // Optionally scale the icon
            Image scaledImage = stepIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            stepIcon = new ImageIcon(scaledImage);
            JLabel imageLabel = new JLabel(stepIcon);
            imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            stepPanel.add(imageLabel, BorderLayout.WEST);
            
            // Tutorial text using a JTextPane for HTML formatting
            JTextPane textPane = new JTextPane();
            textPane.setContentType("text/html");
            textPane.setText(tutorialSteps[i]);
            textPane.setEditable(false);
            textPane.setOpaque(false);
            textPane.setFont(new Font("Arial", Font.PLAIN, 16));
            textPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            stepPanel.add(textPane, BorderLayout.CENTER);
            
            cardPanel.add(stepPanel);
        }
        add(cardPanel, BorderLayout.CENTER);
        
        // Bottom panel with styled navigation buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setOpaque(false);
        backButton = createStyledButton("Back");
        nextButton = createStyledButton("Next");
        bottomPanel.add(backButton);
        bottomPanel.add(nextButton);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Button actions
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
                    // Reset tutorial for next time
                    currentIndex = 0;
                    cardLayout.first(cardPanel);
                    nextButton.setText("Next");
                    // Return to Main Menu
                    parentFrame.showScreen("MainMenu");
                }
            }
        });
    }
    
    // Create styled button similar to MainMenuPanel buttons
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
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        return button;
    }
    
    // Draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}





