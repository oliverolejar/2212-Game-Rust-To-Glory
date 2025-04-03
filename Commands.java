import java.util.Random;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * The Commands class provides various actions that can be performed on a pet,
 * such as feeding, playing, exercising, and more. It also updates the pet's
 * state and stats based on the actions performed.
 * @author Max Taillon (Updated Oliver Olejar)
 */
public class Commands {

    private ArrayList<String> useableComs = new ArrayList<String>();

    public Pet pet;
    public int type;
    private int randomcheck;
    private Random random;
    private Inventory inventory;

    private LocalDateTime priorPlayTime;
    private LocalDateTime priorMechanicTime;

    /**
     * Constructs a Commands instance for the specified pet and inventory.
     * Initializes the pet type and determines available commands based on the pet's stats.
     *
     * @param pett      The pet object to manage.
     * @param inventory The inventory associated with the pet.
     */
    public Commands(Pet pett, Inventory inventory) {
        this.pet = pett;
        this.inventory = inventory;

        if ( (pet.getPetType()).equals("delivery_truck") ){
            this.type = 1;
        } else if ( (pet.getPetType()).equals("food_truck") ){
            this.type = 2;
        } else if ( (pet.getPetType()).equals("monster_truck") ){
            this.type = 3;
        }
        if (pet.getFullness() < 120) {
            useableComs.add("feed");
        }
        if (pet.getHappiness() < 120) {
            useableComs.add("play");
        }
        if (pet.getSleep() < 120) {
            useableComs.add("goToBed");
        }
        if (pet.getHealth() < 120) {
            useableComs.add("takeToVet");
        }
        if (pet.getHappiness() > 120) {
            useableComs.add("giveGift");
        }
        if (pet.getHappiness() > 120) {
            useableComs.add("exercise");
        }

    }

    /**
     * Makes the pet go to bed, restoring sleep and affecting other stats.
     * Handles different behaviors based on the pet type.
     */
    public void goToBed() {
        if (pet.getState() == "dead"){
            JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() * 2);
        } else {
            randomcheck = RandomLostValue();
        if (type == 1){
            if (pet.getSleep() + 75 > 100){
                pet.setSleep(100);
                pet.setFullness(pet.getFullness() - 10);
            } else {
                pet.setSleep(pet.getSleep() + 75);
                pet.setFullness(pet.getFullness() - 10);
            }
            if (randomcheck < 20){ // bad dream
                pet.setHappiness(pet.getHappiness() - 15);
            }
        } else if (type == 2){
            if (pet.getSleep() + 50> 90){
                pet.setSleep(90);
                pet.setFullness(pet.getFullness() - 20);
            } else {
                pet.setSleep(pet.getSleep() + 50);
                pet.setFullness(pet.getFullness() - 20);
            }
            if (randomcheck < 20){ // bad dream
                pet.setHappiness(pet.getHappiness() - 10);
            }
        } else if (type == 3){
            pet.setSleep(120);
            pet.setFullness(pet.getFullness() - 5);
            warningStats(type, pet);
            if (randomcheck < 25){ // bad dream
                pet.setHappiness(pet.getHappiness() - 20);
            }
        }
        }
        pet.setScore(pet.getScore() + 10);
        if (pet.getState() == "mad"){
            pet.setSleep(pet.getSleep() - 15); //less sleep if mad
            pet.setScore(pet.getScore() - 5);
        }
        
        
        warningStats(type, pet);
    }

    /**
     * Feeds the pet, increasing its fullness and affecting other stats.
     * Consumes a food item from the inventory.
     */
    public void feed() {
        if (pet.getState() == "dead"){
            JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() * 2);
        } else if (pet.getState() == "sleeping"){
            JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() + 100);
        } else {
            if (this.inventory.getFoodItems().isEmpty()) {
                JOptionPane.showMessageDialog(null, "You have no food to feed your pet", "No Food", JOptionPane.WARNING_MESSAGE);
                if (pet.getState() == "happy"){
                    pet.setScore(pet.getScore() - 15);
                } else if (pet.getState() == "normal"){
                    pet.setScore(pet.getScore() - 10);
                } else if (pet.getState() == "mad"){
                    pet.setScore(pet.getScore() + 20);
                }
                return;
            } else {
                String food = this.inventory.getFoodItems().get(0);
                this.inventory.removeFoodItem(food);
                JOptionPane.showMessageDialog(null, "You fed your pet " + food, "Feeding", JOptionPane.INFORMATION_MESSAGE);
            }
            if (type == 1){
                if (pet.getFullness() + 25 > 100) {
                    pet.setFullness(100);
                    pet.setSleep(pet.getSleep() - 10);
                } else
                    pet.setFullness(pet.getFullness() + 25);
                    pet.setSleep(pet.getSleep() - 10);
            } else if (type == 2){
                if (pet.getFullness() + 15 > 90) {
                    pet.setFullness(90);
                    pet.setSleep(pet.getSleep() - 15);
                } else
                    pet.setFullness(pet.getFullness() + 15);
                    pet.setSleep(pet.getSleep() - 15);
            } else if (type == 3){
                if (pet.getFullness() + 35 > 120) {
                    pet.setFullness(120);
                    pet.setSleep(pet.getSleep() - 5);
                } else
                    pet.setFullness(pet.getFullness() + 35);
                    pet.setSleep(pet.getSleep() - 5);
            }
        }
        pet.setScore(pet.getScore() + 10);

        warningStats(type, pet);        
    }

    /**
     * Command to wash the pet/truck
     * Adjusts the pet's score and stats accordingly.
     */
    public void giveGift() {
        if (pet.getState() == "dead"){
            JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() * 2);
        } else if (pet.getState() == "sleeping"){
            JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() + 100);
        } else {
            if (this.inventory.getGiftItems().isEmpty()) {
                JOptionPane.showMessageDialog(null, "You have no gifts to give your pet", "No Gifts", JOptionPane.WARNING_MESSAGE);
                if (pet.getState() == "happy"){
                    pet.setScore(pet.getScore() - 15);
                } else if (pet.getState() == "normal"){
                    pet.setScore(pet.getScore() - 10);
                } else if (pet.getState() == "mad"){
                    pet.setScore(pet.getScore() + 20);
                }
                return;
            } else {
                String food = this.inventory.getGiftItems().get(0);
                this.inventory.removeFoodItem(food);
                JOptionPane.showMessageDialog(null, "You gave your pet " + food, "Gift", JOptionPane.INFORMATION_MESSAGE);
            }
            if (type == 1){
                if (pet.getHappiness() + 50 > 100){
                    pet.setHappiness(100);
                } else {
                    pet.setHappiness(pet.getHappiness() + 50);
                }
            } else if (type == 2){
                if (pet.getHappiness() + 75 > 120){
                    pet.setHappiness(100);
                } else {
                    pet.setHappiness(pet.getHappiness() + 75);
                }
            } else if (type == 3){
                if (pet.getHappiness() + 25 > 90){
                    pet.setHappiness(100);
                } else {
                    pet.setHappiness(pet.getHappiness() + 25);
                }
            }
        }
        pet.setScore(pet.getScore() + 20);
        if (pet.getState() == "mad"){
            pet.setScore(pet.getScore() + 5);
        }
        warningStats(type, pet);
    }

    /**
     * Command to take the pet/truck to mechanic
     * Adjusts the pet's score and stats accordingly.
     */
    public void takeToMechanic() {

        if ( mechCooldown() ){
            priorMechanicTime = LocalDateTime.now();

            if (pet.getState() == "dead"){
                JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
                pet.setScore(pet.getScore() * 2);
            } else if (pet.getState() == "sleeping"){
                JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
                pet.setScore(pet.getScore() + 100);
            } else if (pet.getState() == "mad"){
                JOptionPane.showMessageDialog(null, "your pet is too angry, calm him down", "pet is angry", JOptionPane.WARNING_MESSAGE);
                pet.setScore(pet.getScore() + 20);
            } else {
                if (!this.inventory.removeWrench()) {
                    JOptionPane.showMessageDialog(null, "You have no wrenches to take your pet to the mechanic", "No wrenches", JOptionPane.WARNING_MESSAGE);
                    if (pet.getState() == "happy"){
                        pet.setScore(pet.getScore() - 15);
                    } else if (pet.getState() == "normal"){
                        pet.setScore(pet.getScore() - 10);
                    }
                    return;
                } else {
                    this.inventory.removeWrench();
                    JOptionPane.showMessageDialog(null, "You took your pet to the mechanic and used a wrench" ,"Mechanic", JOptionPane.INFORMATION_MESSAGE);
                }
                if (pet.getHealth() <= 50){
                    pet.setScore(pet.getScore() + 15);
                }
                if (type == 1){
                    if (pet.getHealth() + 75 > 100){
                        pet.setHealth(100);
                    }
                } else if (type == 2){
                    pet.setHealth(120);
                } else if (type == 3){
                    if (pet.getHealth() + 50 > 90){
                        pet.setHealth(90);
                    } else {
                        pet.setHealth(pet.getHealth() + 50);
                    }
                }
            }
            pet.setScore(pet.getScore() + 10);
            
            warningStats(type, pet);

        } else {
            JOptionPane.showMessageDialog(null, "30 second cooldown for doctor mechanic!");
            if (pet.getState() == "happy"){
                pet.setScore(pet.getScore() - 15);
            } else if (pet.getState() == "normal"){
                pet.setScore(pet.getScore() - 10);
            } else if (pet.getState() == "mad"){
                pet.setScore(pet.getScore() + 20);
            } else if (pet.getState() == "dead"){
                pet.setScore(pet.getScore() * 2);
            } else if (pet.getState() == "sleeping"){
                pet.setScore(pet.getScore() + 100);
            }
        }
    }

    /**
     * Command to play with the pet/truck
     * Adjusts the pet's score and stats accordingly.
     */
    public void play() {

        if ( playCooldown() ){
            priorPlayTime = LocalDateTime.now();

            if (pet.getState() == "dead"){
                JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
                pet.setScore(pet.getScore() * 2);
            } else if (pet.getState() == "sleeping"){
                JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
                pet.setScore(pet.getScore() + 100);
            } else {
                randomcheck = RandomLostValue();
            if (type == 1){
                if (pet.getHappiness() + 25 > 100) {
                    pet.setHappiness(100);
                    pet.setSleep(pet.getSleep() - 10);
                    pet.setFullness(pet.getFullness() - 10);
                } else {
                    pet.setHappiness(pet.getHappiness() + 25);
                    pet.setSleep(pet.getSleep() - 10);
                    pet.setFullness(pet.getFullness() - 10);
                }
                if (randomcheck < 25){ //idk hurt itself or someone was mean or smth
                    pet.setHappiness(pet.getHappiness() - 15);
                } else if (randomcheck > 85){
                    pet.setHealth(pet.getHealth() - 15);
                }
            } else if (type == 2){
                if (pet.getHappiness() + 35 > 120) {
                    pet.setHappiness(120);
                    pet.setSleep(pet.getSleep() - 15);
                    pet.setFullness(pet.getFullness() - 15);
                } else {
                    pet.setHappiness(pet.getHappiness() + 35);
                    pet.setSleep(pet.getSleep() - 15);
                    pet.setFullness(pet.getFullness() - 15);
                }
                if (randomcheck < 25){ //idk hurt itself or someone was mean or smth
                    pet.setHappiness(pet.getHappiness() - 10);
                } else if (randomcheck > 85){
                    pet.setHealth(pet.getHealth() - 10);
                }
            } else if (type == 3){
                if (pet.getHappiness() + 15 > 90) {
                    pet.setHappiness(90);
                    pet.setSleep(pet.getSleep() - 5);
                    pet.setFullness(pet.getFullness() - 5);
                } else {
                    pet.setHappiness(pet.getHappiness() + 15);
                    pet.setSleep(pet.getSleep() - 5);
                    pet.setFullness(pet.getFullness() - 5);
                }
                if (randomcheck < 30){ //idk hurt itself or someone was mean or smth
                    pet.setHappiness(pet.getHappiness() - 20);
                } else if (randomcheck > 80){
                    pet.setHealth(pet.getHealth() - 20);
                }
            }
            }
            pet.setScore(pet.getScore() + 10);
            if (pet.getState() == "mad"){
                pet.setHappiness(pet.getHappiness() - 7); //slightly worse give pet gift if he angry
                pet.setScore(pet.getScore() - 10);
            }
            warningStats(type, pet);

        } else {
            JOptionPane.showMessageDialog(null, "10 second cooldown for playing!");
            if (pet.getState() == "happy"){
                pet.setScore(pet.getScore() - 15);
            } else if (pet.getState() == "normal"){
                pet.setScore(pet.getScore() - 10);
            } else if (pet.getState() == "mad"){
                pet.setScore(pet.getScore() + 20);
            } else if (pet.getState() == "dead"){
                pet.setScore(pet.getScore() * 2);
            } else if (pet.getState() == "sleeping"){
                pet.setScore(pet.getScore() + 100);
            }
        }
    }

    /**
     * Command to exercise/drive the pet/truck
     * Adjusts the pet's score and stats accordingly.
     */
    public void exercise() {
        if (pet.getState() == "dead"){
            JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() * 2);
        } else if (pet.getState() == "sleeping"){
            JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() + 100);
        } else {
            randomcheck = RandomLostValue();
        if (type == 1){
            if (pet.getHealth() + 20 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 20);
            }
            if (pet.getHappiness() + 20 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 20);
            }
            pet.setFullness(pet.getFullness() - 15);
            pet.setSleep(pet.getSleep() + 15);
            if (randomcheck < 25){ //hurt itself or msth
                pet.setHappiness(pet.getHappiness() - 15);
            } else if (randomcheck > 85){
                pet.setHealth(pet.getHealth() - 15);
            }

        } else if (type == 2){
            if (pet.getHealth() + 30 > 120){
                pet.setHealth(120);
            } else {
                pet.setHealth(pet.getHealth() + 30);
            }
            if (pet.getHealth() + 30 > 120){
                pet.setHappiness(120);
            } else {
                pet.setHappiness(pet.getHappiness() + 30);
            }
            pet.setFullness(pet.getFullness() - 20);
            pet.setSleep(pet.getSleep() - 20);
            if (randomcheck < 25){ //hurt itself or msth
                pet.setHappiness(pet.getHappiness() - 10);
            } else if (randomcheck > 85){
                pet.setHealth(pet.getHealth() - 10);
            }
            

        } else if (type == 3){
            if (pet.getHealth() + 10 > 90){
                pet.setHealth(90);
            } else {
                pet.setHealth(pet.getHealth() + 10);
            }
            if (pet.getHappiness() + 10 > 90){
                pet.setHappiness(90);
            } else {
                pet.setHappiness(pet.getHappiness() + 10);
            }
            pet.setFullness(pet.getFullness() - 10);
            pet.setSleep(pet.getSleep() - 10);
            if (randomcheck < 30){ //hurt itself or msth
                pet.setHappiness(pet.getHappiness() - 20);
            } else if (randomcheck > 80){
                pet.setHealth(pet.getHealth() - 20);
            }

        }
        }
        pet.setScore(pet.getScore() + 10);
        if (pet.getState() == "mad"){ //additional chance to get hurt or more mad, give him gift
            if (randomcheck <= 10){ 
                pet.setHappiness(pet.getHappiness() - 8);
            } else if (randomcheck >= 90){
                pet.setHealth(pet.getHealth() - 8);
            }
            pet.setScore(pet.getScore() - 10);
        }
        warningStats(type, pet);
    }

    /**
     * Command to wash the pet/truck
     * Adjusts the pet's score and stats accordingly.
     */
    public void wash(){
        if (pet.getState() == "dead"){
            JOptionPane.showMessageDialog(null, "your pet is dead", "pet is dead", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() * 2);
        } else if (pet.getState() == "sleeping"){
            JOptionPane.showMessageDialog(null, "your pet needs to rest", "pet is sleepy", JOptionPane.WARNING_MESSAGE);
            pet.setScore(pet.getScore() + 100);
        } else {
            if (type == 1){
                if (pet.getHealth() + 15 > 100){
                    pet.setHealth(100);
                } else {
                    pet.setHealth(pet.getHealth() + 15);
                }
                if (pet.getHappiness() + 15 > 100){
                    pet.setHappiness(100);
                } else {
                    pet.setHappiness(pet.getHappiness() + 15);
                }
                pet.setFullness(pet.getFullness() - 10);
            } else if (type == 2){
                if (pet.getHealth() + 25 > 120){
                    pet.setHealth(120);
                } else {
                    pet.setHealth(pet.getHealth() + 25);
                }
                if (pet.getHappiness() + 25 > 120){
                    pet.setHappiness(120);
                } else {
                    pet.setHappiness(pet.getHappiness() + 25);
                }
                pet.setFullness(pet.getFullness() - 10);
            } else if (type == 3){
                if (pet.getHealth() + 8 > 90){
                    pet.setHealth(90);
                } else {
                    pet.setHealth(pet.getHealth() + 8);
                }
                if (pet.getHappiness() + 8 > 90){
                    pet.setHappiness(90);
                } else {
                    pet.setHappiness(pet.getHappiness() + 8);
                }
                pet.setFullness(pet.getFullness() - 10);
            }
        }
        pet.setScore(pet.getScore() + 10);

        warningStats(type, pet);
    }

    /**
     * Updates the pet's state based on its current stats.
     * Adjusts the pet's score and state accordingly.
     */
    public void UpdateState(){
        if (pet.getFullness() <= 0){
            pet.setHealth(pet.getHealth() - 10);
            pet.setScore(pet.getScore() - 25);
        }
        if (pet.getHealth() <= 0){
            pet.setHealth(0);
            pet.setState("dead");
            pet.setScore(pet.getScore()/2);
        } else if (pet.getSleep() <= 0){
            pet.setSleep(0);
            pet.setState("sleeping");
            pet.setScore(pet.getScore() - 100);
        }
        else if (pet.getHappiness() >= 85){
            pet.setState("happy");
            pet.setScore(pet.getScore() + 15);
        } else if (pet.getHappiness() < 85 && pet.getHappiness() > 35){
            pet.setState("normal");
            pet.setScore(pet.getScore() + 10);
        } else {
            pet.setState("mad");
            pet.setScore(pet.getScore() - 20);
        }
    }

    /**
     * Generates a random value between 0 and 99.
     *
     * @return A random integer between 0 and 99.
     */
    private int RandomLostValue() {
        random = new Random();
        return random.nextInt(100);
    }

    /**
     * Displays warnings for low stats based on the pet type.
     *
     * @param type The type of the pet.
     * @param pett The pet object to check stats for.
     */
    private static void warningStats(int type, Pet pett){
        if ( type == 1 ){

            if ( pett.getHealth() < 0.25 * 100 ){
                JOptionPane.showMessageDialog(null, "Health is very low!");
            }
            if ( pett.getSleep() < 0.25 * 100 ){
                JOptionPane.showMessageDialog(null, "Sleep is very low!");
            }
            if ( pett.getFullness() < 0.25 * 100 ){
                JOptionPane.showMessageDialog(null, "Hunger is very low!");
            }
            if ( pett.getHappiness() < 0.25 * 100 ){
                JOptionPane.showMessageDialog(null, "Happiness is very low!");
            }

        } else if ( type == 2 ){

            if ( pett.getHealth() < 0.25 * 120 ){
                JOptionPane.showMessageDialog(null, "Health is very low!");
            }
            if ( pett.getSleep() < 0.25 * 90 ){
                JOptionPane.showMessageDialog(null, "Sleep is very low!");
            }
            if ( pett.getFullness() < 0.25 * 90 ){
                JOptionPane.showMessageDialog(null, "Hunger is very low!");
            }
            if ( pett.getHappiness() < 0.25 * 120 ){
                JOptionPane.showMessageDialog(null, "Happiness is very low!");
            }

        } else if ( type == 3 ){

            if ( pett.getHealth() < 0.25 * 90 ){
                JOptionPane.showMessageDialog(null, "Health is very low!");
            }
            if ( pett.getSleep() < 0.25 * 120 ){
                JOptionPane.showMessageDialog(null, "Sleep is very low!");
            }
            if ( pett.getFullness() < 0.25 * 120 ){
                JOptionPane.showMessageDialog(null, "Hunger is very low!");
            }
            if ( pett.getHappiness() < 0.25 * 90 ){
                JOptionPane.showMessageDialog(null, "Happiness is very low!");
            }

        }
    }

    /**
     * checks status of cooldown for play
     * @return true if you can use the command, false if not enough time has passed
     */
    public boolean playCooldown(){
        return priorPlayTime == null || ChronoUnit.SECONDS.between(priorPlayTime, LocalDateTime.now()) > 10;
    }

    /**
     * checks status of cooldown for play
     * @return true if you can use the command, false if not enough time has passed
     */
    public boolean mechCooldown(){
        return priorMechanicTime == null || ChronoUnit.SECONDS.between(priorMechanicTime, LocalDateTime.now()) > 30;
    }

}