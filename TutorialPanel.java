import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TutorialPanel extends JPanel {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JButton backButton;
    private JButton nextButton;
    private int currentIndex = 0;
    
    // Tutorial steps with truck-specific instructions
    private String[] tutorialSteps = {
        "Welcome to Rust To Glory!\n\n"
      + "In this game, you care for your truck pet. Choose from three types:\n"
      + "• Delivery Truck\n• Tow Truck\n• Monster Truck",
        
        "Getting Started:\n\n"
      + "From the Main Menu, you can start a new Truck Journey, load a saved game, "
      + "or access Parental Controls and Settings.\n\n"
      + "Your adventure begins by selecting your truck type and naming your pet.",
        
        "Managing Your Truck:\n\n"
      + "Monitor vital stats like Health, Sleep, Fullness, and Happiness.\n"
      + "Use commands such as:\n • Feed (increases fullness/fuel)\n • Play (boosts happiness)\n"
      + " • Go To Bed (restores sleep)\n • Take To Mechanic (repairs health)\n"
      + " • Give Gift (upgrades your truck)\n • Exercise (improves performance)",
        
        "Mini-Games & Rewards:\n\n"
      + "Race in mini-games by pressing SPACE quickly to beat your opponents. "
      + "Reach 50 points to win rewards like extra fuel, gifts, or a rare wrench.",
        
        "Inventory & Upgrades:\n\n"
      + "Earn rewards from mini-games and manage your inventory to boost your truck. "
      + "Access items like Diesel, Gasoline, Tire Tune-up, and Oil Change to keep your truck running at its best.",
        
        "Parental Controls:\n\n"
      + "Parents can set playtime limits and monitor game statistics to ensure a balanced experience.",
        
        "Tutorial Complete!\n\n"
      + "Now you're ready to begin your Truck Journey. Enjoy Rust To Glory and take excellent care of your truck pet!"
    };
    
    // Reference to the parent GameFrame to allow screen switching
    private GameFrame parentFrame;
    
    public TutorialPanel(GameFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());
        
        // Create card panel using CardLayout for the tutorial steps
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        
        for (String step : tutorialSteps) {
            JPanel stepPanel = new JPanel(new BorderLayout());
            JTextArea textArea = new JTextArea(step);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setFont(new Font("Arial", Font.PLAIN, 16));
            stepPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);
            cardPanel.add(stepPanel);
        }
        
        add(cardPanel, BorderLayout.CENTER);
        
        // Navigation panel with Back and Next/Finish buttons
        JPanel navPanel = new JPanel();
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        navPanel.add(backButton);
        navPanel.add(nextButton);
        add(navPanel, BorderLayout.SOUTH);
        
        // Back button: move to the previous tutorial step if available
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentIndex > 0) {
                    currentIndex--;
                    cardLayout.previous(cardPanel);
                    nextButton.setText("Next");
                }
            }
        });
        
        // Next button: advance to next step, change text to "Finish" on last step,
        // and reset tutorial when finished.
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentIndex < tutorialSteps.length - 1) {
                    currentIndex++;
                    cardLayout.next(cardPanel);
                    if (currentIndex == tutorialSteps.length - 1) {
                        nextButton.setText("Finish");
                    }
                } else {
                    // Reset tutorial state before exiting:
                    currentIndex = 0;
                    cardLayout.first(cardPanel);
                    nextButton.setText("Next");
                    // When finished, return to the Main Menu screen
                    parentFrame.showScreen("MainMenu");
                }
            }
        });
    }
}

