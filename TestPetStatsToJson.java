public class TestPetStatsToJson {
    public static void main(String[] args) {
        Pet pet = new Pet("slot1", "monsterTruck", "Joe");
        PetToJson petToJson = new PetToJson();
        petToJson.updateJson("slot1",pet.getHealth(),pet.getSleep(),pet.getSleep(),pet.getFullness(),pet.getState(),pet.getScore());
    }
}
