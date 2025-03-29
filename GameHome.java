public class GameHome {
    private Pet pet;
    private int buttontype;
    public GameHome(Pet Pet){ //starts at max values and initializes gui
        this.pet = Pet;
    }
    //following bar commands act as get's to send ints to the ui
    public int HealthBar(){
        return pet.getHealth();
    }
    public int HappinessBar(){
        return pet.getHappiness();
    }
    public int HungerBar(){
        return pet.getFullness();
    }
    public int SleepBar(){
        return pet.getSleep();
    }
    public Pet getPet(){
        return pet;
    }
}