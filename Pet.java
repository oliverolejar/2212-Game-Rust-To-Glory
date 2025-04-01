/**
 * This class will represent an instance of a pet and it will hold all of it's stats
 * associated with it.
 * @author Oliver Olejar
 */
public class Pet {
    
    private String slot;    // which save to store pet
    private String petType;     // type of pet
    private String name;    // name of pet provided by user
    private int health;     // health stat of pet
    private int sleep;      // sleep stat of pet
    private int fullness;   // hunger stat of pet
    private int happiness;  // happiness stat of pet
    private String state;   // holds which state of wellbeing the pet is in
    private int playerScore;    // keeps track of points gained or lost by player

    /**
     * This constructor is used to initialize a pet when the slot choice is unknown
     * @param petType dictates the individual stats for the pet based on type of pet
     * @param name name given by user on the selection screen
     */
    public Pet(String petType, String name){
        this.slot = "slot0";    // assign default/provided values
        this.petType = petType;
        this.name = name;
        state = "normal";
        playerScore = 0;
        if ( petType.equals("delivery_truck") ){    // basic stats for delivery truck
            health = 100;
            sleep = 100;
            fullness = 100;
            happiness = 100;
        } else if ( petType.equals("food_truck") ){     // better health/happiness, worse sleep and hunger for food truck
            health = 120;
            sleep = 90;
            fullness = 90;
            happiness = 120;
        } else if ( petType.equals("monster_truck") ){      // better sleep/hunger, worse happiness and health for monster truck
            health = 90;
            sleep = 120;
            fullness = 120;
            happiness = 90;
        }
    }

    /**
     * Used to initialize a pet when it's slot choice is know
     * @param slot where the user wants to save the pet
     * @param petType will dictate the pets stats
     * @param name chosen by user for the pet
     */
    public Pet(String slot, String petType, String name){
        this.slot = slot;       // assign default/provided values
        this.petType = petType;
        this.name = name;
        state = "normal";
        playerScore = 0;
        if ( petType.equals("delivery_truck") ){    // basic stats for delivery truck
            health = 100;
            sleep = 100;
            fullness = 100;
            happiness = 100;
        } else if ( petType.equals("food_truck") ){     // better health/happiness, worse sleep and hunger for food truck
            health = 120;
            sleep = 90;
            fullness = 90;
            happiness = 120;
        } else if ( petType.equals("monster_truck") ){      // better sleep/hunger, worse happiness and health for monster truck
            health = 90;    
            sleep = 120;
            fullness = 120;
            happiness = 90;
        }
    }

    /**
     * This constructor is for when all of the information about a pet that
     * needs to be initialized is known.
     * @param slot where pet will be saved
     * @param petType type of pet
     * @param name name given by user
     * @param health stat for health
     * @param sleep stat for how awake
     * @param fullness stat for how hungry the pet is
     * @param happiness stat for how happy
     * @param state shows the wellbeing of the pet truck
     * @param playerScore keeps track of score for the user
     */
    public Pet(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        this.slot = slot;           // assign provided values for instance of pet
        this.petType = petType;
        this.name = name;
        this.health = health;
        this.sleep = sleep;
        this.fullness = fullness;
        this.happiness = happiness;
        this.state = state;
        this.playerScore = playerScore;
    }

    /**
     * Setter method for the slot the pet is saved in
     * @param newSlot if the slot needs to be updated
     */
    public void setSlot(String newSlot){
        slot = newSlot;
    }

    /**
     * Getter method for the slot of the pet
     * @return the slot for the instance of pet
     */
    public String getSlot(){
        return slot;
    }

    /**
     * Setter method for type of pet
     * @param newPetType new pet type is passed
     */
    public void setPetType(String newPetType){
        petType = newPetType;
    }

    /**
     * Getter method for pet type
     * @return the type of pet at this instance
     */
    public String getPetType(){
        return petType;
    }

    /**
     * Setter method for name
     * @param newName new name passed by someone
     */
    public void setName(String newName){
        name = newName;
    }

    /**
     * Getter method for name
     * @return the name of the pet in that instance
     */
    public String getName(){
        return name;
    }

    /**
     * Setter method for health stat of pet
     * @param newHealth updated health value
     */
    public void setHealth(int newHealth){
        health = newHealth;
    }

    /**
     * Getter method for health of pet
     * @return the current value of health
     */
    public int getHealth(){
        return health;
    }

    /**
     * Setter method for sleep stat of pet
     * @param newSleep updated stat for sleep
     */
    public void setSleep(int newSleep){
        sleep = newSleep;
    }

    /**
     * Getter method for sleep stat of pet
     * @return current value of sleep stat
     */
    public int getSleep(){
        return sleep;
    }

    /**
     * Setter method for hunger stat
     * @param newFullness updated pet hunger value
     */
    public void setFullness(int newFullness){
        fullness = newFullness;
    }

    /**
     * Getter method for hunger stat
     * @return current value of hunger 
     */
    public int getFullness(){
        return fullness;
    }

    /**
     * Setter for happiness
     * @param newHappiness updated happy stat
     */
    public void setHappiness(int newHappiness){
        happiness = newHappiness;
    }

    /**
     * Getter for happiness
     * @return most recent value of pet happiness
     */
    public int getHappiness(){
        return happiness;
    }

    /**
     * Setter method for state of pet
     * @param newState updated state for the pet
     */
    public void setState(String newState){
        state = newState;
    }

    /**
     * Getter method for state
     * @return current state of pet
     */
    public String getState(){
        return state;
    }

    /**
     * Setter method for player score
     * @param newScore updated value for player score
     */
    public void setScore(int newScore){
        playerScore = newScore;
    }

    /**
     * Getter method for score
     * @return current value of score for the certain pet
     */
    public int getScore(){
        return playerScore;
    }

    /**
     * Checks if the health has fallen under a certain threshold
     * @return true if the health is too low meaning the pet is dead, false otherwise
     */
    public boolean isDead(){
        return health <= 0;
    }
    
}