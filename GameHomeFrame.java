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
    private Image truckImage;
    private JPanel centerPanel;
    private JLabel score;

    public GameHomeFrame(GameHome home, GameFrame parent){
        //sets gamehome and parentframe objects
        this.Home = home;
        this.parentframe = parent; 
        this.pet = Home.getPet();
        setLayout(new BorderLayout());
        this.inventory = home.getGameHomeInv();
        this.command = new Commands(pet, inventory);
        this.petToJson = new PetToJson(); // Initialize petToJson
        
        score = new JLabel("score: " + pet.getScore());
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
        JLabel petNameLabel = new JLabel("Pet Name: " + pet.getName());
        topPanel.add(petNameLabel);

        JButton SettingsButton = new JButton("Settings");
        SettingsButton.addActionListener(e -> parentframe.showSettings("GameHome"));
        topPanel.add(SettingsButton);
        JButton InventoryButton = new JButton("Inventory");
        InventoryButton.addActionListener(e -> parentframe.enterInventory(inventory));
        topPanel.add(InventoryButton);
        JButton MiniGameButton = new JButton("Get Items for your Truck");
        MiniGameButton.addActionListener(e -> parentframe.enterMinigame(inventory, pet));
        topPanel.add(MiniGameButton);
        JButton ExitGame = new JButton("Exit Game");
        ExitGame.addActionListener(e -> parentframe.showScreen("MainMenu"));
        topPanel.add(ExitGame);
        add(topPanel, BorderLayout.NORTH);{
        JButton SaveGame = new JButton("Save Game");
        SaveGame.addActionListener(e -> SaveGame());
        topPanel.setOpaque(false);
        topPanel.add(SaveGame);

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

        JPanel scoreP = new JPanel(new BorderLayout());
        scoreP.add(score);
        stats.add(scoreP);
        //tats.add(new JPanel()); //spacer

        //ts progress bars
        HealthB = new JProgressBar(0, 100);
        HungerB = new JProgressBar(0, 100);
        HappyB = new JProgressBar(0, 100);
        SleepB = new JProgressBar(0, 100);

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
// */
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

        JButton FeedButton = new JButton("Feed (F)");
        JButton DriveButton = new JButton("Drive (D)");
        JButton WashButton = new JButton("Wash (W)");
        JButton GiftButton = new JButton("Gift (G)");
        JButton RestButton = new JButton("Rest (R)");
        JButton PlayButton = new JButton("Play (P)");
        JButton MechanicButton = new JButton("Mechanic (M)");
        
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