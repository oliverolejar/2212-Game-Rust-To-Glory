/**
 * The GameHome class represents the main game logic for managing the pet's stats,
 * inventory, and interactions. It initializes the pet's stats and inventory from
 * saved data and provides methods to retrieve the pet's current state for the UI.
 */
public class GameHome {

    private Pet pet;
    private int buttontype;
    private Inventory inv;

 /**
     * Constructs a GameHome instance with the specified pet.
     * Initializes the pet's stats and inventory.
     *
     * @param Pet The pet object to be managed in the game.
     */
    public GameHome(Pet Pet){ //starts at max values and initializes gui
        initPetStatsInv(Pet);
        this.pet = Pet;
    }

    //following bar commands act as get's to send ints to the ui
    /**
     * Retrieves the pet's current health value.
     *
     * @return The health value of the pet.
     */
    public int HealthBar(){
        return pet.getHealth();
    }

    /**
     * Retrieves the pet's current happiness value.
     *
     * @return The happiness value of the pet.
     */
    public int HappinessBar(){
        return pet.getHappiness();
    }

    /**
     * Retrieves the pet's current hunger (fullness) value.
     *
     * @return The fullness value of the pet.
     */
    public int HungerBar(){
        return pet.getFullness();
    }

    /**
     * Retrieves the pet's current sleep value.
     *
     * @return The sleep value of the pet.
     */
    public int SleepBar(){
        return pet.getSleep();
    }

    /**
     * Retrieves the pet's current score value.
     *
     * @return The score value of the pet.
     */
    public Pet getPet(){
        return pet;
    }

    /**
     * Retrieves the pet's current state (status).
     *
     * @return The state of the pet.
     */
    public Inventory getGameHomeInv(){
        return inv;
    }

    /**
     * Retrieves the type of button pressed (used for UI interactions).
     *
     * @return The button type.
     */
    private void initPetStatsInv(Pet pet){
        PetToJson petToJson = new PetToJson();
        
        // int jsonHealth = petToJson.readJsonHealth(pet.getSlot());
        // pet.setHealth(jsonHealth);

        // int jsonSleep = petToJson.readJsonSleep(pet.getSlot());
        // pet.setSleep(jsonSleep);

        // int jsonFullness = petToJson.readJsonFullness(pet.getSlot());
        // pet.setFullness(jsonFullness);

        // int jsonHappiness = petToJson.readJsonHappiness(pet.getSlot());
        // pet.setHappiness(jsonHappiness);

        // String jsonState = petToJson.readJsonState(pet.getSlot());
        // pet.setState(jsonState);

        // int jsonPlayerScore = petToJson.readJsonPlayerScore(pet.getSlot());
        // pet.setScore(jsonPlayerScore);

        inv = new Inventory();
        String invNum = String.valueOf(pet.getSlot().charAt(4));
        String inventorySlot = "inventory" + invNum;
        
        for ( int i = 0 ; i < petToJson.readJsonGasoline(inventorySlot) ; i++ ){
            inv.addFoodItem("Gasoline");
        }

        for ( int i = 0 ; i < petToJson.readJsonRegularDiesel(inventorySlot) ; i++ ){
            inv.addFoodItem("Diesel");
        }

        for ( int i = 0 ; i < petToJson.readJsonXLDiesel(inventorySlot) ; i++ ){
            inv.addFoodItem("XL Diesel");
        }

        for ( int i = 0 ; i < petToJson.readJsonTireTuneUp(inventorySlot) ; i++ ){
            inv.addGiftItem("Tire Tune-up");
        }

        for ( int i = 0 ; i < petToJson.readJsonWindowCleaining(inventorySlot) ; i++ ){
            inv.addGiftItem("Window Cleaning");
        }

        for ( int i = 0 ; i < petToJson.readJsonOilChange(inventorySlot) ; i++ ){
            inv.addGiftItem("Oil Change");;
        }

        for ( int i = 0 ; i < petToJson.readJsonWrench(inventorySlot) ; i++ ){
            inv.addWrench();
        }
    }

}