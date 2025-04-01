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
     * 
     * @param slot
     * @param petType
     * @param name
     * @param health
     * @param sleep
     * @param fullness
     * @param happiness
     * @param state
     * @param playerScore
     */
    public Pet(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        this.slot = slot;
        this.petType = petType;
        this.name = name;
        this.health = health;
        this.sleep = sleep;
        this.fullness = fullness;
        this.happiness = happiness;
        this.state = state;
        this.playerScore = playerScore;
    }

    public void setSlot(String newSlot){
        slot = newSlot;
    }

    public String getSlot(){
        return slot;
    }

    public void setPetType(String newPetType){
        petType = newPetType;
    }

    public String getPetType(){
        return petType;
    }

    public void setName(String newName){
        name = newName;
    }

    public String getName(){
        return name;
    }

    public void setHealth(int newHealth){
        health = newHealth;
    }

    public int getHealth(){
        return health;
    }

    public void setSleep(int newSleep){
        sleep = newSleep;
    }

    public int getSleep(){
        return sleep;
    }

    public void setFullness(int newFullness){
        fullness = newFullness;
    }

    public int getFullness(){
        return fullness;
    }

    public void setHappiness(int newHappiness){
        happiness = newHappiness;
    }

    public int getHappiness(){
        return happiness;
    }

    public void setState(String newState){
        state = newState;
    }

    public String getState(){
        return state;
    }

    public void setScore(int newScore){
        playerScore = newScore;
    }

    public int getScore(){
        return playerScore;
    }

    public boolean isDead(){
        return health <= 0;
    }
    
}