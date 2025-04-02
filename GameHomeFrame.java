import java.awt.*;
import javax.swing.*;
import javax.swing.text.Style;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * The GameHomeFrame class represents the main game screen where the player interacts
 * with their pet. It includes UI components for displaying the pet's stats, inventory,
 * and actions such as feeding, driving, washing, and more.
 */
public class GameHomeFrame extends JPanel {
    //Inits instance variables
    private GameHome Home;
    private GameFrame parentframe;
    private JProgressBar HealthB;
    private JProgressBar HungerB;
    private JProgressBar SleepB;
    private JProgressBar HappyB;
    private Pet pet;
    private Commands command;
    private Inventory inventory;
    private PetToJson petToJson;
    int gasoline;
    int diesel;
    int xlDiesel;
    int tireTuneUp;
    int windowCleaning;
    int oilChange;
    private Image backgroundImage;
    private int truckWidth;  // Declare truck dimensions as instance variables
    private int truckHeight;
    private Image truckImage;
    private JPanel centerPanel;
    private JLabel score;

    /**
     * Constructs a GameHomeFrame instance, which is a lot of UI elements in the game.
     *
     * @param home The GameHome object containing the pet and inventory data.
     * @param parent The GameFrame object that manages the overall game screens.
     */
    public GameHomeFrame(GameHome home, GameFrame parent){
        //sets gamehome and parentframe objects
        this.Home = home;
        this.parentframe = parent; 
        this.pet = Home.getPet();
        setLayout(new BorderLayout());
        this.inventory = home.getGameHomeInv();
        this.command = new Commands(pet, inventory);
        this.petToJson = new PetToJson(); // Initialize petToJson
        
        score = StyleSheet.createStyledLabel("score: " + pet.getScore(), 14f, Color.WHITE);
        score.setHorizontalAlignment(SwingConstants.CENTER);
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        // Use a BorderLayout with some spacing
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Set truck dimensions based on pet type
        if (pet.getPetType().equals("delivery_truck")) {
            truckWidth = 600;
            truckHeight = 400;
        } else {
            truckWidth = 400;
            truckHeight = 400;
        }

        this.SaveGame();

        //Menu buttons located at top of screen
        JPanel topPanel = new JPanel(new FlowLayout());

        // Add pet name label
        JLabel petNameLabel = StyleSheet.createStyledLabel("Pet Name: " + pet.getName(), 14f, Color.WHITE);
        topPanel.add(petNameLabel);

        JButton SettingsButton = StyleSheet.createStyledButton("Settings");
        SettingsButton.addActionListener(e -> parentframe.showSettings("GameHome"));
        topPanel.add(SettingsButton);

        JButton InventoryButton = StyleSheet.createStyledButton("Inventory");
        InventoryButton.addActionListener(e -> parentframe.enterInventory(inventory));
        topPanel.add(InventoryButton);

        JButton MiniGameButton = StyleSheet.createStyledButton("Get Items for your Truck");
        MiniGameButton.addActionListener(e -> parentframe.enterMinigame(inventory, pet));
        topPanel.add(MiniGameButton);

        JButton ExitGame = StyleSheet.createStyledButton("Exit Game");
        ExitGame.addActionListener(e -> parentframe.showScreen("MainMenu"));
        topPanel.add(ExitGame);

        JButton SaveGame = StyleSheet.createStyledButton("Save Game");
        SaveGame.addActionListener(e -> SaveGame());
        topPanel.add(SaveGame);

        topPanel.setOpaque(false);
        add(topPanel, BorderLayout.NORTH);

        //truck icon in the middle of screen
        centerPanel = new JPanel() {
            private double angle = 0; // Used for sine wave calculation
            {
                // Load and scale the image
                String petsprite = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";
                ImageIcon icon = new ImageIcon(petsprite);
                truckImage = icon.getImage().getScaledInstance(truckWidth, truckHeight, Image.SCALE_SMOOTH);

                // Timer for bounce animation
                Timer timer = new Timer(30, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        angle += 0.05; // Adjust to change bounce speed
                        repaint();
                    }
                });
                timer.start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Calculate vertical offset using sine wave
                int offsetY = (int) (10 * Math.sin(angle));
                // Center the image with the bounce offset
                int x = (getWidth() - truckWidth) / 2;
                int y = (getHeight() - truckHeight) / 2 + offsetY;
                g.drawImage(truckImage, x, y, truckWidth, truckHeight, this);
            }
        };
        centerPanel.setOpaque(false); // Make panel transparent
        add(centerPanel, BorderLayout.CENTER);

        //statspanel
        JPanel stats = new JPanel(new GridLayout(8,1)); //extra rows for extra space to make lines smaller

        JPanel scoreP = StyleSheet.createTransparentPanel();
        scoreP.setLayout(new BorderLayout());
        scoreP.setOpaque(false);
        scoreP.add(score);
        stats.add(scoreP);
    

                //ts progress bars
        // Initialize progress bars with doubled length and color coding
        HealthB = new JProgressBar(0, 100);
        HealthB.setPreferredSize(new Dimension(300, 10)); // Double the length
        HealthB.setForeground(Color.RED); // Health is red

        HungerB = new JProgressBar(0, 100);
        HungerB.setPreferredSize(new Dimension(300, 10)); // Double the length
        HungerB.setForeground(Color.ORANGE); // Hunger is orange

        HappyB = new JProgressBar(0, 100);
        HappyB.setPreferredSize(new Dimension(300, 10)); // Double the length
        HappyB.setForeground(Color.GREEN); // Happiness is green

        SleepB = new JProgressBar(0, 100);
        SleepB.setPreferredSize(new Dimension(300, 10)); // Double the length
        SleepB.setForeground(Color.BLUE); // Sleep is blue

        // /* 
        if (pet.getPetType() == "delivery_truck"){
            HealthB = new JProgressBar(0, 100);
            HungerB = new JProgressBar(0, 100);
            HappyB = new JProgressBar(0, 100);
            SleepB = new JProgressBar(0, 100);
        } else if (pet.getPetType() == "food_truck"){
            HealthB = new JProgressBar(0, 120);
            HungerB = new JProgressBar(0, 90);
            HappyB = new JProgressBar(0, 120);
            SleepB = new JProgressBar(0, 90);
        } else if (pet.getPetType() == "monster_truck"){
            HealthB = new JProgressBar(0, 90);
            HungerB = new JProgressBar(0, 120);
            HappyB = new JProgressBar(0, 90);
            SleepB = new JProgressBar(0, 120);
        }

        //Health
        JPanel healthP = StyleSheet.createTransparentPanel();
        healthP.setLayout(new BorderLayout());
        healthP.setOpaque(false);
        JLabel healthL = StyleSheet.createStyledLabel("Health", 14f, Color.WHITE);
        healthL.setHorizontalAlignment(SwingConstants.CENTER);
        HealthB.setValue(Home.HealthBar());
        HealthB.setForeground(Color.RED);
        HealthB.setPreferredSize(new Dimension(150, 5));
        healthP.add(healthL, BorderLayout.NORTH);
        healthP.add(HealthB, BorderLayout.CENTER);
        stats.setOpaque(false);
        stats.add(healthP);

        stats.add(Box.createVerticalStrut(30)); //spacer
        

        //Hunger
        JPanel HungerP = StyleSheet.createTransparentPanel();
        HungerP.setLayout(new BorderLayout());
        HungerP.setOpaque(false);
        JLabel HungerL = StyleSheet.createStyledLabel("Hunger", 14f, Color.WHITE);
        HungerL.setHorizontalAlignment(SwingConstants.CENTER);
        HungerB.setValue(Home.HungerBar());
        HungerB.setForeground(Color.ORANGE);
        HungerB.setPreferredSize(new Dimension(150, 5));
        HungerP.add(HungerL, BorderLayout.NORTH);
        HungerP.add(HungerB, BorderLayout.CENTER);
        stats.add(HungerP);

        stats.add(Box.createVerticalStrut(30));

        //Happy
        JPanel HappyP = StyleSheet.createTransparentPanel();
        HappyP.setLayout(new BorderLayout());
        HappyP.setOpaque(false);
        JLabel HappyL = StyleSheet.createStyledLabel("Happiness", 14f, Color.WHITE);
        HappyL.setHorizontalAlignment(SwingConstants.CENTER);
        HappyB.setValue(Home.HappinessBar());
        HappyB.setForeground(Color.GREEN);
        HappyB.setPreferredSize(new Dimension(150,5));
        HappyP.add(HappyL, BorderLayout.NORTH);
        HappyP.add(HappyB, BorderLayout.CENTER);
        stats.add(HappyP);

        stats.add(Box.createVerticalStrut(30));

        //Sleep
        JPanel SleepP = StyleSheet.createTransparentPanel();
        SleepP.setLayout(new BorderLayout());
        SleepP.setOpaque(false);
        JLabel SleepL = StyleSheet.createStyledLabel("Sleep", 14f, Color.WHITE);
        SleepL.setHorizontalAlignment(SwingConstants.CENTER);
        SleepB.setValue(Home.SleepBar());
        SleepB.setForeground(Color.BLUE);
        SleepB.setPreferredSize(new Dimension(150, 5));
        SleepP.add(SleepL, BorderLayout.NORTH);
        SleepP.add(SleepB, BorderLayout.CENTER);
        stats.add(SleepP);
        stats.setOpaque(false);
        
        add(stats, BorderLayout.WEST);

        //truck interaction menu at the bottom
        JPanel bottomPanel = new JPanel(new GridLayout(1, 7));

        JButton FeedButton = StyleSheet.createStyledButton("Feed (F)");
        JButton DriveButton = StyleSheet.createStyledButton("Drive (D)");
        JButton WashButton = StyleSheet.createStyledButton("Wash (W)");
        JButton GiftButton = StyleSheet.createStyledButton("Gift (G)");
        JButton RestButton = StyleSheet.createStyledButton("Rest (R)");
        JButton PlayButton = StyleSheet.createStyledButton("Play (P)");
        JButton MechanicButton = StyleSheet.createStyledButton("Doctor Mechanic (M)");
        
        // Add keyboard shortcuts for the action buttons
        FeedButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("F"), "feedAction");
        FeedButton.getActionMap().put("feedAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FeedButton.doClick();
            }
        });
        
        DriveButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("D"), "driveAction");
        DriveButton.getActionMap().put("driveAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DriveButton.doClick();
            }
        });
        
        WashButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("W"), "washAction");
        WashButton.getActionMap().put("washAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                WashButton.doClick();
            }
        });
        
        GiftButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("G"), "giftAction");
        GiftButton.getActionMap().put("giftAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GiftButton.doClick();
            }
        });
        
        RestButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("R"), "restAction");
        RestButton.getActionMap().put("restAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RestButton.doClick();
            }
        });
        
        PlayButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("P"), "playAction");
        PlayButton.getActionMap().put("playAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PlayButton.doClick();
            }
        });
        
        MechanicButton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("M"), "mechanicAction");
        MechanicButton.getActionMap().put("mechanicAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MechanicButton.doClick();
            }
        });

        //buttion actions
        FeedButton.addActionListener(e -> {
            command.feed();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        DriveButton.addActionListener(e -> {
            command.exercize();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        WashButton.addActionListener(e -> {
            command.wash();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        GiftButton.addActionListener(e -> {
            command.giveGift();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        RestButton.addActionListener(e -> {
            command.goToBed();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        PlayButton.addActionListener(e -> {
            command.play();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });

        MechanicButton.addActionListener(e -> {
            command.takeToMechanic();
            command.UpdateState();
            updateStats(stats, pet.getHealth(), 1);
            updateStats(stats, pet.getFullness(), 2);
            updateStats(stats, pet.getHappiness(), 3);
            updateStats(stats, pet.getSleep(), 4);
            updateTruckImage();
            score.setText("score: " + pet.getScore());
        });
     
        //adds buttons to panel
        bottomPanel.add(FeedButton);
        bottomPanel.add(DriveButton);
        bottomPanel.add(WashButton);
        bottomPanel.add(GiftButton);
        bottomPanel.add(RestButton);
        bottomPanel.add(PlayButton);
        bottomPanel.add(MechanicButton);
        bottomPanel.setOpaque(false);
        add(bottomPanel, BorderLayout.SOUTH);
    }
        
        
    

    private void updateStats(JPanel stats, int value, int type){ //Function to update the stat bars
        if (type == 1){ //health
            HealthB.setValue(value);
        } else if (type == 2){ //hunger
            HungerB.setValue(value);
        } else if (type == 3){ //happy
            HappyB.setValue(value);
        } else if (type == 4){ //sleep
            SleepB.setValue(value);
        }
    }
    private void updateTruckImage() {
        String petsprite = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";
        truckImage = new ImageIcon(petsprite).getImage().getScaledInstance(truckWidth, truckHeight, Image.SCALE_SMOOTH);
    
        centerPanel.repaint(); // Force the panel to repaint with the new image
    }
    private void SaveGame(){
        System.out.println("Saving game...");
        petToJson.updateJsonPet(pet.getSlot(), pet.getPetType(), pet.getName(), pet.getHealth(), pet.getSleep(), pet.getFullness(), pet.getHappiness(), pet.getState(), pet.getScore());
        System.out.println("pet name: " + pet.getName());
        System.out.println("pet slot: " + pet.getSlot());

        //
        gasoline = 0;
        diesel = 0;
        xlDiesel = 0;
        tireTuneUp = 0;
        windowCleaning = 0;
        oilChange = 0;
        //
        
        ArrayList<String> foodItems = inventory.getFoodItems();
        for (String food : foodItems) {
            if (food.equals("Gasoline")) {
                gasoline++;
            } else if (food.equals("Diesel")) {
                diesel++;
            } else if (food.equals("XL Diesel")) {
                xlDiesel++;
            }
        }

        ArrayList<String> giftItems = inventory.getGiftItems();
        for (String gift : giftItems) {
            if (gift.equals("Tire Tune-up")) {
                tireTuneUp++;
            } else if (gift.equals("Window Cleaning")) {
                windowCleaning++;
            } else if (gift.equals("Oil Change")) {
                oilChange++;
            }
        }

        //
        String invNum = String.valueOf(pet.getSlot().charAt(4));
        //

        petToJson.updateJsonInventory("inventory" + invNum, gasoline, diesel, xlDiesel, tireTuneUp, windowCleaning, oilChange, inventory.getNumWrenches());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}