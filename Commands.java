
import java.util.ArrayList;

public class Commands {

    private ArrayList<String> useableComs = new ArrayList<String>();

    private int playCooldownTimer;
    public Pet pet;

    public Commands(Pet pett) {
        this.pet = pett;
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
        pet.setSleep(100);
    }

    public void feed() {
        if (pet.getFullness() + 25 > 100) {
            pet.setFullness(100);
        } else
            pet.setFullness(pet.getFullness() + 25);
    }

    public void giveGift() {
        pet.setHappiness(100);
    }

    public void takeToMechanic() {
        pet.setHealth(100);
    }

    public void play() {
        if (pet.getHappiness() + 25 <= 100) {
            pet.setHappiness(100);
        } else {
            pet.setHappiness(pet.getHappiness() + 25);
        }
    }

    public void exercize() {
        pet.setHealth(pet.getHealth() + 10);
        pet.setHappiness(pet.getHappiness() + 10);
        pet.setFullness(pet.getFullness() - 10);
    }

    public void wash(){
        pet.setHappiness(pet.getHappiness() + 25);
        pet.setHealth(pet.getHealth() + 25);
    }
    private String checkState() {
        return "hello";
    }
}