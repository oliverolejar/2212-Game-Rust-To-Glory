import java.util.ArrayList;

public class Inventory {
    private ArrayList<String> foodItems;
    private ArrayList<String> giftItems;
    private int numWrenches;

    public Inventory(){
        foodItems = new ArrayList<>();
        giftItems = new ArrayList<>();
        numWrenches = 0;
    }

    public void addFoodItem(String food){
        if (food != null && !food.isEmpty()) {
            foodItems.add(food);
        }
    }

    public void addGiftItem(String gift){
        if (gift != null && !gift.isEmpty()) {
            giftItems.add(gift);
        }
    }

    public void addWrench(){
        numWrenches++;
    }

    public ArrayList<String> getFoodItems() {
        return new ArrayList<>(foodItems);
    }

    public ArrayList<String> getGiftItems() {
        return new ArrayList<>(giftItems);
    }

    public int getNumWrenches() {
        return numWrenches;
    }

    public boolean removeFoodItem(String food){
        return foodItems.remove(food);
    }

    public boolean removeGiftItem(String gift){
        return giftItems.remove(gift);
    }

    public boolean removeWrench(){
        if (numWrenches > 0) {
            numWrenches--;
            return true;
        }
        return false;
    }

}
