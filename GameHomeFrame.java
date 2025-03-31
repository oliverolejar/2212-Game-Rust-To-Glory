import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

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
    private JLabel truckLabel; // JLabel for the pet sprite
    private Timer bounceTimer; // Timer for bounce animation
    private JPanel centerPanel;
    private JLabel score;

    public GameHomeFrame(GameHome home, GameFrame parent) {
        this.Home = home;
        this.parentframe = parent;
        this.pet = Home.getPet();
        setLayout(new BorderLayout());
        this.inventory = home.getGameHomeInv();
        this.command = new Commands(pet, inventory);
        this.petToJson = new PetToJson(); // Initialize petToJson
        
        score = new JLabel("score: " + pet.getScore());
        backgroundImage = new ImageIcon("images/background.jpg").getImage();
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top panel with pet name and buttons
        JPanel topPanel = new JPanel(new FlowLayout());
        JLabel petNameLabel = StyleSheet.createStyledLabel("Pet Name: " + pet.getName(), 16f, Color.WHITE);
        topPanel.add(petNameLabel);

        JButton settingsButton = StyleSheet.createStyledButton("Settings");
        settingsButton.addActionListener(e -> parentframe.showScreen("Settings"));
        topPanel.add(settingsButton);

        JButton inventoryButton = StyleSheet.createStyledButton("Inventory");
        inventoryButton.addActionListener(e -> parentframe.enterInventory(inventory));
        topPanel.add(inventoryButton);

        JButton miniGameButton = StyleSheet.createStyledButton("Get Items for your Truck");
        miniGameButton.addActionListener(e -> parentframe.enterMinigame(inventory, pet));
        topPanel.add(miniGameButton);

        JButton exitGameButton = StyleSheet.createStyledButton("Exit Game");
        exitGameButton.addActionListener(e -> parentframe.showScreen("MainMenu"));
        topPanel.add(exitGameButton);

        add(topPanel, BorderLayout.NORTH);

        JButton saveGameButton = StyleSheet.createStyledButton("Save Game");
        saveGameButton.addActionListener(e -> SaveGame());
        topPanel.setOpaque(false);
        topPanel.add(saveGameButton);

        //truck icon in the middle of screen
        centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false); // Make panel transparent

        // Set truck dimensions based on pet type
        if (pet.getPetType().equals("delivery_truck")) {
            truckWidth = 600;
            truckHeight = 400;
        } else {
            truckWidth = 400;
            truckHeight = 400;
        }

        this.SaveGame();

        // Load and scale the pet sprite
        String petsprite = "sprites/" + pet.getPetType() + "_" + pet.getState() + ".png";
        ImageIcon truckIcon = new ImageIcon(new ImageIcon(petsprite).getImage().getScaledInstance(truckWidth, truckHeight, Image.SCALE_SMOOTH));
        truckLabel = new JLabel(truckIcon);

        // Add bounce animation using a Swing Timer
        bounceTimer = new Timer(30, new ActionListener() {
            private double angle = 0; // Used for sine wave calculation

            @Override
            public void actionPerformed(ActionEvent e) {
                angle += 0.05; // Adjust to change bounce speed
                int offsetY = (int) (20 * Math.sin(angle)); // Calculate vertical offset
                truckLabel.setLocation(truckLabel.getX(), centerPanel.getHeight() / 2 - truckHeight / 2 + offsetY);
            }
        });
        bounceTimer.start();

        centerPanel.add(truckLabel);
        add(centerPanel, BorderLayout.CENTER);

        //statspanel
        JPanel stats = new JPanel(new GridLayout(8,1)); //extra rows for extra space to make lines smaller

        JPanel scoreP = new JPanel(new BorderLayout());
        scoreP.add(score);
        stats.add(scoreP);
        //stats.add(new JPanel()); //spacer
        //sets progress bars
        //HealthB = new JProgressBar(0, 100);
        //HungerB = new JProgressBar(0, 100);
        //HappyB = new JProgressBar(0, 100);
        //SleepB = new JProgressBar(0, 100);

        if (pet.getPetType() == "delivery_truck"){
            HealthB = new JProgressBar(0, 100);
            HungerB = new JProgressBar(0, 100);
            HappyB = new JProgressBar(0, 100);
            SleepB = new JProgressBar(0, 100);
        } else if (pet.getPetType() == "food_truck"){
            HealthB = new JProgressBar(0, 120);
            HungerB = new JProgressBar(0, 120);
            HappyB = new JProgressBar(0, 90);
            SleepB = new JProgressBar(0, 90);
        } else if (pet.getPetType() == "monster_truck"){
            HealthB = new JProgressBar(0, 90);
            HungerB = new JProgressBar(0, 90);
            HappyB = new JProgressBar(0, 120);
            SleepB = new JProgressBar(0, 120);
        }

        //Health
        JPanel healthP = new JPanel(new BorderLayout());
        JLabel healthL = new JLabel("Health");
        HealthB.setValue(Home.HealthBar());
        HealthB.setForeground(Color.RED);
        HealthB.setPreferredSize(new Dimension(150, 5));
        healthP.add(healthL, BorderLayout.NORTH);
        healthP.add(HealthB, BorderLayout.CENTER);
        stats.setOpaque(false);
        stats.add(healthP);

        stats.add(new JPanel()); //spacer

        //Hunger
        JPanel HungerP = new JPanel(new BorderLayout());
        JLabel HungerL = new JLabel("Hunger");
        HungerB.setValue(Home.HungerBar());
        HungerB.setForeground(Color.ORANGE);
        HungerB.setPreferredSize(new Dimension(150, 5));
        HungerP.add(HungerL, BorderLayout.NORTH);
        HungerP.add(HungerB, BorderLayout.CENTER);
        stats.add(HungerP);

        stats.add(new JPanel()); //spacer

        //Happy
        JPanel HappyP = new JPanel(new BorderLayout());
        JLabel HappyL = new JLabel("Happy");
        HappyB.setValue(Home.HappinessBar());
        HappyB.setForeground(Color.GREEN);
        HappyB.setPreferredSize(new Dimension(150,5));
        HappyP.add(HappyL, BorderLayout.NORTH);
        HappyP.add(HappyB, BorderLayout.CENTER);
        stats.add(HappyP);

        stats.add(new JPanel()); //spacer

        //Sleep
        JPanel SleepP = new JPanel(new BorderLayout());
        JLabel SleepL = new JLabel("Sleep");
        SleepB.setValue(Home.SleepBar());
        SleepB.setForeground(Color.BLUE);
        SleepB.setPreferredSize(new Dimension(150, 5));
        SleepP.add(SleepL, BorderLayout.NORTH);
        SleepP.add(SleepB, BorderLayout.CENTER);
        stats.add(SleepP);
        

        

        
        add(stats, BorderLayout.WEST);

        //truck interaction menu at the bottom
        JPanel bottomPanel = new JPanel(new GridLayout(1, 7));

        JButton FeedButton = StyleSheet.createStyledButton("Feed (F)");
        JButton DriveButton = StyleSheet.createStyledButton("Drive (D)");
        JButton WashButton = StyleSheet.createStyledButton("Wash (W)");
        JButton GiftButton = StyleSheet.createStyledButton("Gift (G)");
        JButton RestButton = StyleSheet.createStyledButton("Rest (R)");
        JButton PlayButton = StyleSheet.createStyledButton("Play (P)");
        JButton MechanicButton = StyleSheet.createStyledButton("Mechanic (M)");
        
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
        FeedButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                command.feed();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        }); //get fullness placeholder for feed command
        DriveButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                command.exercize();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        });
        WashButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                //pet.getHealth(); 
                command.wash();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        });
        GiftButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                //pet.getHappiness();
                command.giveGift();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        });
        RestButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                //pet.getSleep(); 
                command.goToBed();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        });
        PlayButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                //pet.getHappiness(); 
                command.play();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
        });
        MechanicButton.addActionListener(new ActionListener(){ //multi action function
            @Override
            public void actionPerformed(ActionEvent e) {
                //pet.getHealth();
                command.takeToMechanic();
                command.UpdateState();
                updateStats(stats, pet.getHealth(), 1);
                updateStats(stats, pet.getFullness(), 2);
                updateStats(stats, pet.getHappiness(), 3);
                updateStats(stats, pet.getSleep(), 4);
                updateTruckImage();
                score.setText("score: " + pet.getScore());
            } 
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
        ImageIcon truckIcon = new ImageIcon(new ImageIcon(petsprite).getImage().getScaledInstance(truckWidth, truckHeight, Image.SCALE_SMOOTH));
        truckLabel.setIcon(truckIcon); // Update the JLabel's icon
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
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), new Color(255, 255, 255, 200), this); // Opaque background
        }
    }
}