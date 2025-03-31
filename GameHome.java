public class GameHome {

    private Pet pet;
    private int buttontype;

    //
    private Inventory inv;
    //

    public GameHome(Pet Pet){ //starts at max values and initializes gui
        initPetStatsInv(Pet);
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

    public Inventory getGameHomeInv(){
        return inv;
    }

    private void initPetStatsInv(Pet pet){
        PetToJson petToJson = new PetToJson();
        
        // int jsonHealth = petToJson.readJsonHealth(pet.getSlot());
        // pet.setHealth(jsonHealth);

        // int jsonSleep = petToJson.readJsonSleep(pet.getSlot());
        // pet.setSleep(jsonSleep);

        // int jsonFullness = petToJson.readJsonFullness(pet.getSlot());
        // pet.setFullness(jsonFullness);

        // int jsonHappiness = petToJson.readJsonHappiness(pet.getSlot());
        // pet.setHappiness(jsonHappiness);

        // String jsonState = petToJson.readJsonState(pet.getSlot());
        // pet.setState(jsonState);

        // int jsonPlayerScore = petToJson.readJsonPlayerScore(pet.getSlot());
        // pet.setScore(jsonPlayerScore);

        inv = new Inventory();
        String invNum = String.valueOf(pet.getSlot().charAt(4));
        String inventorySlot = "inventory" + invNum;

        for ( int i = 0 ; i < petToJson.readJsonGasoline(inventorySlot) ; i++ ){
            inv.addFoodItem("Gasoline");
        }

        for ( int i = 0 ; i < petToJson.readJsonRegularDiesel(inventorySlot) ; i++ ){
            inv.addFoodItem("Diesel");
        }

        for ( int i = 0 ; i < petToJson.readJsonXLDiesel(inventorySlot) ; i++ ){
            inv.addFoodItem("XL Diesel");
        }

        for ( int i = 0 ; i < petToJson.readJsonTireTuneUp(inventorySlot) ; i++ ){
            inv.addGiftItem("Tire Tune-up");
        }

        for ( int i = 0 ; i < petToJson.readJsonWindowCleaining(inventorySlot) ; i++ ){
            inv.addGiftItem("Window Cleaning");
        }

        for ( int i = 0 ; i < petToJson.readJsonOilChange(inventorySlot) ; i++ ){
            inv.addGiftItem("Oil Change");;
        }

        for ( int i = 0 ; i < petToJson.readJsonWrench(inventorySlot) ; i++ ){
            inv.addWrench();
        }
    }

}