public class TestPetStatsToJson {
    public static void main(String[] args) {
        Pet pet = new Pet("slot1", "monsterTruck", "Joe");
        PetToJson petToJson = new PetToJson();
        petToJson.updateJson("slot1", "monsterTruck", "Servos" , 100, 90, 100, 80, "Normal", 1000);
    }
}
