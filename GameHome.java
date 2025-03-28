public class GameHome {
    private int health;
    private int happy;
    private int hunger;
    private Pet pet;
    private int sleep;
    private int buttontype;
    public GameHome(){ //starts at max values and initializes gui
        this.pet = new Pet();
        this.health = pet.getHealth();
        this.happy = pet.getHappiness();
        this.hunger = pet.getFullness();
        this.sleep = pet.getSleep();
    }
    public void HealthBar(){
        this.health = pet.getHealth();
        //display health as value out of max value in bar
    }
    public void HappinessBar(){
        this.happy = pet.getHappiness();
        //display happiness as value out of max value in bar
    }
    public void HungerBar(){
        this.hunger = pet.getFullness();
        //display hunger as value out of max value in bar
    }
    public void SleepBar(){
        this.sleep = pet.getSleep();
        //display sleep as value out of max value in bar
    }
    public void actionButtons(){
        //depending on button clicked i.e feed or sleep update the bars and maybe change screens
    }
    public void enterSettings(){
        //if action button was options button send here
        //change screens to settings screens
    }
    public void inventory(){
        //if action button clicked was inventory send here
        //swap screens to inventory
    }
    public void exitGame(){
        //save then send to main menu
        //or save then close game
    }

}