public class TestPetStatsToJson {
    public static void main(String[] args) {
        // Pet pet = new Pet("slot1", "monsterTruck", "Joe");
        PetToJson petToJson = new PetToJson();
        // petToJson.updateJsonPet("slot3", "monsterTruck", "Servos" , 99, 90, 100, 80, "Normal", 1000);
        // petToJson.updateJsonInventory("inventory2", 6, 5, 10,2, 22, 0);
    //     System.out.println(petToJson.readJsonPetType("slot1"));
    //     System.out.println(petToJson.readJsonName("slot1"));
    //     System.out.println(petToJson.readJsonHealth("slot1"));
    //     System.out.println(petToJson.readJsonSleep("slot1"));
    //     System.out.println(petToJson.readJsonFullness("slot1"));
    //     System.out.println(petToJson.readJsonHappiness("slot1"));
    //     System.out.println(petToJson.readJsonState("slot1"));
    //     System.out.println(petToJson.readJsonPlayerScore("slot1"));
    //     System.out.println(petToJson.readJsonGasoline("inventory3"));
    //     System.out.println(petToJson.readJsonRegularDiesel("inventory3"));
    //     System.out.println(petToJson.readJsonXLDiesel("inventory3"));
    //     System.out.println(petToJson.readJsonTireTuneUp("inventory3"));
    //     System.out.println(petToJson.readJsonWindowCleaining("inventory3"));
    //     System.out.println(petToJson.readJsonOilChange("inventory3"));
        System.out.println(petToJson.readJsonPassword("parentalControls"));
        System.out.println(petToJson.readJsonTimeRestrictions("parentalControls"));
        System.out.println(petToJson.readLastLoginTime());
        petToJson.updateJsonPControls("parentalControls", "test", "Five");
        petToJson.saveLastLoginTime("today");
        System.out.println(petToJson.readJsonPassword("parentalControls"));
        System.out.println(petToJson.readJsonTimeRestrictions("parentalControls"));
        System.out.println(petToJson.readLastLoginTime());
    }
}
