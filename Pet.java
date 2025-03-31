public class Pet {
    
    private String slot;
    private String petType;
    private String name;
    private int health;
    private int sleep;
    private int fullness;
    private int happiness;
    private String state;
    private int playerScore;

    public Pet(String petType, String name){
        this.slot = "slot0";
        this.petType = petType;
        this.name = name;
        state = "normal";
        playerScore = 0;
        if ( petType.equals("delivery_truck") ){
            health = 100;
            sleep = 100;
            fullness = 100;
            happiness = 100;
        } else if ( petType.equals("food_truck") ){
            health = 120;
            sleep = 90;
            fullness = 90;
            happiness = 120;
        } else if ( petType.equals("monster_truck") ){
            health = 90;
            sleep = 120;
            fullness = 120;
            happiness = 90;
        }
    }

    public Pet(String slot, String petType, String name){
        this.slot = slot;
        this.petType = petType;
        this.name = name;
        state = "normal";
        playerScore = 0;
        if ( petType.equals("delivery_truck") ){
            health = 100;
            sleep = 100;
            fullness = 100;
            happiness = 100;
        } else if ( petType.equals("food_truck") ){
            health = 120;
            sleep = 90;
            fullness = 90;
            happiness = 120;
        } else if ( petType.equals("monster_truck") ){
            health = 90;
            sleep = 120;
            fullness = 120;
            happiness = 90;
        }
    }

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