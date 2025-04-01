import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

/**
 * The InventoryPanel class displays the player's inventory in a graphical interface.
 * It shows the items (food, gifts, and wrenches) with their respective counts and icons.
 * 
 * @author Arjun Krishnatry
 */
public class InventoryPanel extends JPanel {

    private Inventory inventory; // The player's inventory
    private static final int ICON_WIDTH = 64; // Fixed width for icons
    private static final int ICON_HEIGHT = 64; // Fixed height for icons
    private GameFrame parentFrame; // Reference to the parent frame
    private Image backgroundImage; // Background image for the panel

    /**
     * Constructor for the InventoryPanel.
     * Initializes the panel with a title, back button, and item icons.
     *
     * @param parentFrame The parent frame that contains this panel.
     * @param inventory   The player's inventory to display.
     */
    public InventoryPanel(GameFrame parentFrame, Inventory inventory) {
        this.parentFrame = parentFrame; // Reference to the parent frame
        this.inventory = inventory; // Reference to the player's inventory
        setLayout(new BorderLayout(10, 10)); // Set layout manager
        setPreferredSize(new Dimension(800, 600)); // Set preferred size


        backgroundImage = new ImageIcon("images/background.jpg").getImage(); // Load the background image
        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        // Top Panel: Title + Back Button + Horizontal Line
        JPanel topPanel = new JPanel(new BorderLayout());

        // Title label
        JLabel titleLabel = new JLabel("Inventory", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel, BorderLayout.WEST);

        // Back button
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backButton.addActionListener((ActionEvent e) -> parentFrame.showScreen("GameHome")); // Navigate back to GameHome
        topPanel.add(backButton, BorderLayout.EAST);

        // Horizontal separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        topPanel.add(separator, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Item Icons
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));

        // Build a map of itemName -> count
        Map<String, Integer> itemCounts = new LinkedHashMap<>();

        // Add wrenches to the map 
        int wrenches = inventory.getNumWrenches();
        if (wrenches > 0) {
            itemCounts.put("Wrench", wrenches);
        }

        // Add gift items to the map
        for (String gift : inventory.getGiftItems()) {
            itemCounts.put(gift, itemCounts.getOrDefault(gift, 0) + 1);
        }

        // Add food items to the map
        for (String food : inventory.getFoodItems()) {
            itemCounts.put(food, itemCounts.getOrDefault(food, 0) + 1);
        }

        // Create a small panel for each distinct item
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            String itemName = entry.getKey();
            int count = entry.getValue();
            centerPanel.add(createItemPanel(itemName, count));
        }

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a small panel with an icon and a label for an inventory item.
     * 
     * @param itemName The name of the item.
     * @param count    The quantity of the item.
     * @return A JPanel containing the item's icon and label.
     */
    private JPanel createItemPanel(String itemName, int count) {
        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));
        itemPanel.setPreferredSize(new Dimension(100, 100)); 

        // Load a scaled icon
        ImageIcon icon = loadIconForItem(itemName);

        // Icon label
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemPanel.add(iconLabel);

        // Text label with HTML for word wrapping
        JLabel nameLabel = new JLabel("<html><div style='text-align: center;'>" + itemName + " x" + count + "</div></html>", SwingConstants.CENTER);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemPanel.add(nameLabel);

        return itemPanel;
    }

    /**
     * Loads and scales an icon for a given item name.
     * 
     * @param itemName The name of the item.
     * @return A scaled ImageIcon for the item.
     */
    private ImageIcon loadIconForItem(String itemName) {
        String lower = itemName.toLowerCase();
        String path;

        // Example logic: match item keywords to specific icons
        if (lower.contains("wrench")) {
            path = "images/wrench.png";
        } else if (lower.contains("diesel")) {
            path = "images/diesel.png";
        } else if (lower.contains("gasoline")) {
            path = "images/gasoline.png";
        } else if (lower.contains("tire")) {
            path = "images/tire.png";
        } else if (lower.contains("window")) {
            path = "images/window_cleaning.png";
        } else if (lower.contains("oil")) {
            path = "images/oil_change.png";
        } else {
            // Default fallback icon
            path = "images/default.png";
        }

        // Load original icon
        ImageIcon originalIcon = new ImageIcon(path);
        Image originalImage = originalIcon.getImage();
        // Scale the image
        Image scaledImage = originalImage.getScaledInstance(ICON_WIDTH, ICON_HEIGHT, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    /**
     * Paints the background image for the inventory panel.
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