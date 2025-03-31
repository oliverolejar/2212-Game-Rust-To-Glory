
import java.util.ArrayList;

public class Commands {

    private ArrayList<String> useableComs = new ArrayList<String>();

    private int playCooldownTimer;
    public Pet pet;
    public int type;

    public Commands(Pet pett) {
        this.pet = pett;
        if (pet.getPetType() == "delivery_truck"){
            this.type = 1;
        } else if (pet.getPetType() == "food_truck"){
            this.type = 2;
        } else if (pet.getPetType() == "monster_truck"){
            this.type = 3;
        }
        if (pet.getFullness() < 100) {
            useableComs.add("feed");
        }
        if (pet.getHappiness() < 100) {
            useableComs.add("play");
        }
        if (pet.getSleep() < 100) {
            useableComs.add("goToBed");
        }
        if (pet.getHealth() < 100) {
            useableComs.add("takeToVet");
        }
        if (pet.getHappiness() > 100) {
            useableComs.add("giveGift");
        }
        if (pet.getHappiness() > 100) {
            useableComs.add("exercize");
        }

        playCooldownTimer = 0;
    }

    public void goToBed() {
        if (type == 1){
            if (pet.getSleep() + 75 > 100){
                pet.setSleep(100);
                pet.setFullness(pet.getFullness() - 10);
            } else {
                pet.setSleep(pet.getSleep() + 75);
                pet.setFullness(pet.getFullness() - 10);
            }
        } else if (type == 2){
            if (pet.getSleep() + 50> 100){
                pet.setSleep(100);
                pet.setFullness(pet.getFullness() - 20);
            } else {
                pet.setSleep(pet.getSleep() + 50);
                pet.setFullness(pet.getFullness() - 20);
            }
        } else if (type == 3){
            pet.setSleep(100);
            pet.setFullness(pet.getFullness() - 5);
        }
        
        
    }

    public void feed() {
        if (type == 1){
            if (pet.getFullness() + 25 > 100) {
                pet.setFullness(100);
                pet.setSleep(pet.getSleep() - 10);
            } else
                pet.setFullness(pet.getFullness() + 25);
                pet.setSleep(pet.getSleep() - 10);
        } else if (type == 2){
            if (pet.getFullness() + 15 > 100) {
                pet.setFullness(100);
                pet.setSleep(pet.getSleep() - 15);
            } else
                pet.setFullness(pet.getFullness() + 15);
                pet.setSleep(pet.getSleep() - 15);
        } else if (type == 3){
            if (pet.getFullness() + 35 > 100) {
                pet.setFullness(100);
                pet.setSleep(pet.getSleep() - 5);
            } else
                pet.setFullness(pet.getFullness() + 35);
                pet.setSleep(pet.getSleep() - 5);
        }
        
    }

    public void giveGift() {
        if (type == 1){
            if (pet.getHappiness() + 50 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 50);
            }
        } else if (type == 2){
            if (pet.getHappiness() + 75 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 75);
            }
        } else if (type == 3){
            if (pet.getHappiness() + 25 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 25);
            }
        }
    }

    public void takeToMechanic() {
        if (type == 1){
            if (pet.getHealth() + 75 > 100){
                pet.setHealth(100);
            }
        } else if (type == 2){
            pet.setHealth(100);
        } else if (type == 3){
            if (pet.getHealth() + 50 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 50);
            }
        }
    }

    public void play() {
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
        } else if (type == 2){
            if (pet.getHappiness() + 35 > 100) {
                pet.setHappiness(100);
                pet.setSleep(pet.getSleep() - 15);
                pet.setFullness(pet.getFullness() - 15);
            } else {
                pet.setHappiness(pet.getHappiness() + 35);
                pet.setSleep(pet.getSleep() - 15);
                pet.setFullness(pet.getFullness() - 15);
            }
        } else if (type == 3){
            if (pet.getHappiness() + 15 > 100) {
                pet.setHappiness(100);
                pet.setSleep(pet.getSleep() - 5);
                pet.setFullness(pet.getFullness() - 5);
            } else {
                pet.setHappiness(pet.getHappiness() + 15);
                pet.setSleep(pet.getSleep() - 5);
                pet.setFullness(pet.getFullness() - 5);
            }
        }
        pet.setHealth(pet.getHealth() - 10);
    }

    public void exercize() {
        if (type == 1){
            if (pet.getHealth() + 20 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 20);
            }
            if (pet.getHealth() + 20 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 20);
            }
            pet.setFullness(pet.getFullness() - 15);
            pet.setSleep(pet.getSleep() + 15);

        } else if (type == 2){
            if (pet.getHealth() + 30 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 30);
            }
            if (pet.getHealth() + 30 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 30);
            }
            pet.setFullness(pet.getFullness() - 20);
            pet.setSleep(pet.getSleep() - 20);
            

        } else if (type == 3){
            if (pet.getHealth() + 10 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 10);
            }
            if (pet.getHappiness() + 10 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 10);
            }
            pet.setFullness(pet.getFullness() - 10);
            pet.setSleep(pet.getSleep() - 10);

        }
    }

    public void wash(){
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
        } else if (type == 2){
            if (pet.getHealth() + 25 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 25);
            }
            if (pet.getHappiness() + 25 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 25);
            }
        } else if (type == 3){
            if (pet.getHealth() + 8 > 100){
                pet.setHealth(100);
            } else {
                pet.setHealth(pet.getHealth() + 8);
            }
            if (pet.getHappiness() + 8 > 100){
                pet.setHappiness(100);
            } else {
                pet.setHappiness(pet.getHappiness() + 8);
            }
        }
    }
    private String checkState() {
        return "hello";
    }
}