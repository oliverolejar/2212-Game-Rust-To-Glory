public class Pet {
    
    private int health;
    private int sleep;
    private int fullness;
    private int happiness;
    private String state;
    private int playerScore;

    public Pet(){
        health = 100;
        sleep = 100;
        fullness = 100;
        happiness = 100;
        state = "Normal";
        playerScore = 0;
    }

    public Pet(int health, int sleep, int fullness, int happiness, String state, int playerScore){
        this.health = health;
        this.sleep = sleep;
        this.fullness = fullness;
        this.happiness = happiness;
        this.state = state;
        this.playerScore = playerScore;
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
}