import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class InventoryFrame extends JFrame {

    private Inventory inventory;
    private static final int ICON_WIDTH = 64;
    private static final int ICON_HEIGHT = 64;

    public InventoryFrame(Inventory inventory) {
        this.inventory = inventory;
        setTitle("Inventory");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // --------------------------------------------------
        // Top Panel: Title + Horizontal Line
        // --------------------------------------------------
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Inventory", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        // Horizontal separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        topPanel.add(separator, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // --------------------------------------------------
        // Center Panel: Icons and labels for each item
        // --------------------------------------------------
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));

        // Build a map of itemName -> count
        Map<String, Integer> itemCounts = new LinkedHashMap<>();

        // 1) Wrenches
        int wrenches = inventory.getNumWrenches();
        if (wrenches > 0) {
            itemCounts.put("Wrench", wrenches);
        }

        // 2) Gift Items
        for (String gift : inventory.getGiftItems()) {
            itemCounts.put(gift, itemCounts.getOrDefault(gift, 0) + 1);
        }

        // 3) Food Items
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

        // --------------------------------------------------
        // Display
        // --------------------------------------------------
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Creates a small panel with an icon (scaled to a fixed size) and a label like "ItemName xCount."
     */
    private JPanel createItemPanel(String itemName, int count) {
        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));
        itemPanel.setPreferredSize(new Dimension(100, 100)); // Adjust as desired

        // Load a scaled icon
        ImageIcon icon = loadIconForItem(itemName);

        // Icon label
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemPanel.add(iconLabel);

        // Text label
        JLabel nameLabel = new JLabel(itemName + " x" + count, SwingConstants.CENTER);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemPanel.add(nameLabel);

        return itemPanel;
    }

    /**
     * Loads and scales an icon to the fixed dimensions ICON_WIDTH × ICON_HEIGHT.
     * Replace the file paths with your actual image paths as needed.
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

    // Optional main method for testing:
    public static void main(String[] args) {
        // Create a sample inventory
        Inventory inv = new Inventory();
        inv.addWrench();
        inv.addWrench();
        inv.addFoodItem("XL Diesel");
        inv.addFoodItem("XL Diesel");
        inv.addFoodItem("Regular Diesel");
        inv.addFoodItem("Gasoline");
        inv.addGiftItem("Tire Tune-up");
        inv.addGiftItem("Window Cleaning");
        inv.addGiftItem("Oil Change");

        // Show the inventory frame
        new InventoryFrame(inv);
    }
}