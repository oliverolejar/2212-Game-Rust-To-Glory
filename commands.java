import java.util.ArrayList;
public class Commands{

    private ArrayList<String> useableComs = new ArrayList<String>();

    private int playCooldownTimer;
    public Pet pet = new Pet();

    public Commands(){
        if (pet.getFullness() < 100){
            useableComs.add("feed");
        }
        if (pet.getHappiness() < 100){
            useableComs.add("play");
        }
        if (pet.getSleep() < 100){
            useableComs.add("goToBed");
        }
        if (pet.getHealth() < 100){
            useableComs.add("takeToVet");
        }
        if (pet.getHappiness() > 100){
            useableComs.add("giveGift");
        }
        if (pet.getHappiness() > 100){
            useableComs.add("exersize");
        }
        
        playCooldownTimer = 0;
    }   

    public void goToBed(){

    }

    public void feed(){

    }
    public void giveGift(){

    }
    public void takeToVet(){

    }   
    public void play(){

    }
    public void exersize(){

    }
    private String checkState(){
        return "hello";
    }
}