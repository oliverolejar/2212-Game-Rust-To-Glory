import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PetToJsonTest {

    private PetToJson petToJson;
    private Path testJsonPath;
    private String originalJsonContent;

    @BeforeEach
    public void setup() throws IOException {
        // Create a temporary JSON file for testing
        testJsonPath = Files.createTempFile("TestPetSaveFile", ".json");
        
        // Initialize test JSON content
        originalJsonContent = "{\n" +
            "    \"slot1\": {\n" +
            "        \"petType\":\"delivery_truck\",\n" +
            "        \"name\":\"New Pet\",\n" +
            "        \"health\":61,\n" +
            "        \"sleep\":22,\n" +
            "        \"fullness\":0,\n" +
            "        \"happiness\":22,\n" +
            "        \"state\":\"dead\",\n" +
            "        \"playerScore\":0\n" +
            "    },\n" +
            "    \"slot2\": {\n" +
            "        \"petType\":\"food_truck\",\n" +
            "        \"name\":\"Timmy\",\n" +
            "        \"health\":81,\n" +
            "        \"sleep\":12,\n" +
            "        \"fullness\":0,\n" +
            "        \"happiness\":42,\n" +
            "        \"state\":\"dead\",\n" +
            "        \"playerScore\":0\n" +
            "    },\n" +
            "    \"slot3\": {\n" +
            "        \"petType\":\"monster_truck\",\n" +
            "        \"name\":\"Jerome\",\n" +
            "        \"health\":51,\n" +
            "        \"sleep\":42,\n" +
            "        \"fullness\":3,\n" +
            "        \"happiness\":12,\n" +
            "        \"state\":\"normal\",\n" +
            "        \"playerScore\":0\n" +
            "    },\n" +
            "    \"inventory1\": {\n" +
            "        \"gasoline\":0,\n" +
            "        \"regularDiesel\":0,\n" +
            "        \"xlDiesel\":0,\n" +
            "        \"tireTuneUp\":0,\n" +
            "        \"windowCleaning\":0,\n" +
            "        \"oilChange\":0,\n" +
            "        \"wrench\":0\n" +
            "    },\n" +
            "    \"inventory2\": {\n" +
            "        \"gasoline\":0,\n" +
            "        \"regularDiesel\":0,\n" +
            "        \"xlDiesel\":1,\n" +
            "        \"tireTuneUp\":2,\n" +
            "        \"windowCleaning\":1,\n" +
            "        \"oilChange\":0,\n" +
            "        \"wrench\":0\n" +
            "    },\n" +
            "    \"inventory3\": {\n" +
            "        \"gasoline\":1,\n" +
            "        \"regularDiesel\":2,\n" +
            "        \"xlDiesel\":1,\n" +
            "        \"tireTuneUp\":1,\n" +
            "        \"windowCleaning\":1,\n" +
            "        \"oilChange\":2,\n" +
            "        \"wrench\":1\n" +
            "    },\n" +
            "    \"settings\": {\n" +
            "        \"volume\":24,\n" +
            "        \"brightness\":18\n" +
            "    },\n" +
            "    \"parentalControls\": {\n" +
            "        \"password\":\"Robert\",\n" +
            "        \"time restrictions\":\"05:25-23:59\"\n" +
            "    },\n" +
            "    \"lastLogin\": \"2025-04-02T13:46:07.005491\"\n" +
            ",\n" +
            "    \"playTime\": {\"2025-03-31\":6}\n" +
            "}";
        
        // Write initial content to the temporary file
        Files.writeString(testJsonPath, originalJsonContent);
        
        // Create a mock file for PetSaveFile.json
        Files.copy(testJsonPath, Path.of("PetSaveFile.json"), StandardCopyOption.REPLACE_EXISTING);
        
        petToJson = new PetToJson();
    }

    @AfterEach
    public void cleanup() throws IOException {
        // Restore the original JSON content instead of deleting the file
        Files.writeString(Path.of("PetSaveFile.json"), originalJsonContent);
        
        // Delete only the temporary file
        Files.deleteIfExists(testJsonPath);
    }

    @Test
    public void testUpdateJsonPet() throws IOException {
        // Arrange
        String slot = "slot1";
        String petType = "tank_truck";
        String name = "TankTruck1";
        int health = 90;
        int sleep = 85;
        int fullness = 70;
        int happiness = 95;
        String state = "happy";
        int playerScore = 1000;

        // Act
        petToJson.updateJsonPet(slot, petType, name, health, sleep, fullness, happiness, state, playerScore);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert
        assertTrue(updatedJson.contains("\"petType\":\"tank_truck\""));
        assertTrue(updatedJson.contains("\"name\":\"TankTruck1\""));
        assertTrue(updatedJson.contains("\"health\":90"));
        assertTrue(updatedJson.contains("\"sleep\":85"));
        assertTrue(updatedJson.contains("\"fullness\":70"));
        assertTrue(updatedJson.contains("\"happiness\":95"));
        assertTrue(updatedJson.contains("\"state\":\"happy\""));
        assertTrue(updatedJson.contains("\"playerScore\":1000"));
    }

    @Test
    public void testUpdateJsonInventory() throws IOException {
        // Arrange
        String inventory = "inventory1";
        int gasoline = 5;
        int regularDiesel = 3;
        int xlDiesel = 2;
        int tireTuneUp = 4;
        int windowCleaning = 3;
        int oilChange = 2;
        int wrench = 1;

        // Act
        petToJson.updateJsonInventory(inventory, gasoline, regularDiesel, xlDiesel, tireTuneUp, windowCleaning, oilChange, wrench);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert
        assertTrue(updatedJson.contains("\"gasoline\":5"));
        assertTrue(updatedJson.contains("\"regularDiesel\":3"));
        assertTrue(updatedJson.contains("\"xlDiesel\":2"));
        assertTrue(updatedJson.contains("\"tireTuneUp\":4"));
        assertTrue(updatedJson.contains("\"windowCleaning\":3"));
        assertTrue(updatedJson.contains("\"oilChange\":2"));
        assertTrue(updatedJson.contains("\"wrench\":1"));
    }

    @Test
    public void testUpdateJsonSettings() throws IOException {
        // Arrange
        String settings = "settings";
        int volume = 50;
        int brightness = 75;

        // Act
        petToJson.updateJsonSettings(settings, volume, brightness);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert
        assertTrue(updatedJson.contains("\"volume\":50"));
        assertTrue(updatedJson.contains("\"brightness\":75"));
    }

    @Test
    public void testUpdateJsonPControls() throws IOException {
        // Arrange
        String pControls = "parentalControls";
        String password = "NewPassword123";
        String timeRestrictions = "09:00-17:00";

        // Act
        petToJson.updateJsonPControls(pControls, password, timeRestrictions);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert
        assertTrue(updatedJson.contains("\"password\":\"NewPassword123\""));
        assertTrue(updatedJson.contains("\"time restrictions\":\"09:00-17:00\""));
    }

    @Test
    public void testSaveLastLoginTime() throws IOException {
        // Arrange
        String timestamp = "2025-04-03T10:00:00.000000";

        // Act
        petToJson.saveLastLoginTime(timestamp);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert
        assertTrue(updatedJson.contains("\"lastLogin\": \"2025-04-03T10:00:00.000000\""));
    }

    @Test
    public void testUpdateJsonPlayTimes() throws IOException {
        // Arrange
        String key = "playTime";
        Map<String, Integer> playTimes = new HashMap<>();
        playTimes.put("2025-04-01", 10);
        playTimes.put("2025-04-02", 15);

        // Act
        petToJson.updateJsonPlayTimes(key, playTimes);
        
        // Read the updated file
        String updatedJson = Files.readString(Path.of("PetSaveFile.json"));
        
        // Assert - check if the timestamps are in the file now
        assertTrue(updatedJson.contains("\"2025-04-01\":10"));
        assertTrue(updatedJson.contains("\"2025-04-02\":15"));
        // Original entry should be removed when the entire object is replaced
        assertFalse(updatedJson.contains("\"2025-03-31\":6"));
    }

    @Test
    public void testReadJsonName() {
        // Act
        String name1 = petToJson.readJsonName("slot1");
        String name2 = petToJson.readJsonName("slot2");
        String name3 = petToJson.readJsonName("slot3");
        
        // Assert
        assertEquals("New Pet", name1);
        assertEquals("Timmy", name2);
        assertEquals("Jerome", name3);
    }

    @Test
    public void testReadJsonHealth() {
        // Act
        int health1 = petToJson.readJsonHealth("slot1");
        int health2 = petToJson.readJsonHealth("slot2");
        int health3 = petToJson.readJsonHealth("slot3");
        
        // Assert
        assertEquals(61, health1);
        assertEquals(81, health2);
        assertEquals(51, health3);
    }

    @Test
    public void testReadJsonSleep() {
        // Act
        int sleep1 = petToJson.readJsonSleep("slot1");
        int sleep2 = petToJson.readJsonSleep("slot2");
        int sleep3 = petToJson.readJsonSleep("slot3");
        
        // Assert
        assertEquals(22, sleep1);
        assertEquals(12, sleep2);
        assertEquals(42, sleep3);
    }

    @Test
    public void testReadJsonFullness() {
        // Act
        int fullness1 = petToJson.readJsonFullness("slot1");
        int fullness2 = petToJson.readJsonFullness("slot2");
        int fullness3 = petToJson.readJsonFullness("slot3");
        
        // Assert
        assertEquals(0, fullness1);
        assertEquals(0, fullness2);
        assertEquals(3, fullness3);
    }

    @Test
    public void testReadJsonHappiness() {
        // Act
        int happiness1 = petToJson.readJsonHappiness("slot1");
        int happiness2 = petToJson.readJsonHappiness("slot2");
        int happiness3 = petToJson.readJsonHappiness("slot3");
        
        // Assert
        assertEquals(22, happiness1);
        assertEquals(42, happiness2);
        assertEquals(12, happiness3);
    }

    @Test
    public void testReadJsonState() {
        // Act
        String state1 = petToJson.readJsonState("slot1");
        String state2 = petToJson.readJsonState("slot2");
        String state3 = petToJson.readJsonState("slot3");
        
        // Assert
        assertEquals("dead", state1);
        assertEquals("dead", state2);
        assertEquals("normal", state3);
    }

    @Test
    public void testReadJsonPlayerScore() {
        // Act
        int score1 = petToJson.readJsonPlayerScore("slot1");
        int score2 = petToJson.readJsonPlayerScore("slot2");
        int score3 = petToJson.readJsonPlayerScore("slot3");
        
        // Assert
        assertEquals(0, score1);
        assertEquals(0, score2);
        assertEquals(0, score3);
    }

    @Test
    public void testReadJsonInventoryItems() {
        // Act & Assert for inventory1
        assertEquals(0, petToJson.readJsonGasoline("inventory1"));
        assertEquals(0, petToJson.readJsonRegularDiesel("inventory1"));
        assertEquals(0, petToJson.readJsonXLDiesel("inventory1"));
        assertEquals(0, petToJson.readJsonTireTuneUp("inventory1"));
        assertEquals(0, petToJson.readJsonWindowCleaining("inventory1"));
        assertEquals(0, petToJson.readJsonOilChange("inventory1"));
        assertEquals(0, petToJson.readJsonWrench("inventory1"));
        
        // Act & Assert for inventory2
        assertEquals(0, petToJson.readJsonGasoline("inventory2"));
        assertEquals(0, petToJson.readJsonRegularDiesel("inventory2"));
        assertEquals(1, petToJson.readJsonXLDiesel("inventory2"));
        assertEquals(2, petToJson.readJsonTireTuneUp("inventory2"));
        assertEquals(1, petToJson.readJsonWindowCleaining("inventory2"));
        assertEquals(0, petToJson.readJsonOilChange("inventory2"));
        assertEquals(0, petToJson.readJsonWrench("inventory2"));
        
        // Act & Assert for inventory3
        assertEquals(1, petToJson.readJsonGasoline("inventory3"));
        assertEquals(2, petToJson.readJsonRegularDiesel("inventory3"));
        assertEquals(1, petToJson.readJsonXLDiesel("inventory3"));
        assertEquals(1, petToJson.readJsonTireTuneUp("inventory3"));
        assertEquals(1, petToJson.readJsonWindowCleaining("inventory3"));
        assertEquals(2, petToJson.readJsonOilChange("inventory3"));
        assertEquals(1, petToJson.readJsonWrench("inventory3"));
    }

    @Test
    public void testReadJsonSettings() {
        // Act & Assert
        assertEquals(24, petToJson.readJsonVolume("settings"));
        assertEquals(18, petToJson.readJsonBrightness("settings"));
    }

    @Test
    public void testReadJsonParentalControls() {
        // Act & Assert
        assertEquals("Robert", petToJson.readJsonPassword("parentalControls"));
        assertEquals("05:25-23:59", petToJson.readJsonTimeRestrictions("parentalControls"));
    }

    @Test
    public void testReadLastLoginTime() {
        // Act
        String lastLogin = petToJson.readLastLoginTime();
        
        // Assert
        assertEquals("2025-04-02T13:46:07.005491", lastLogin);
    }

    @Test
    public void testReadJsonPlayTimes() {
        // Act
        Map<String, Integer> playTimes = petToJson.readJsonPlayTimes("playTime");
        
        // Assert
        assertEquals(1, playTimes.size());
        assertEquals(6, playTimes.get("2025-03-31"));
    }

    @Test
    public void testReadJsonPetType() {
        // Act
        String petType1 = petToJson.readJsonPetType("slot1");
        String petType2 = petToJson.readJsonPetType("slot2");
        String petType3 = petToJson.readJsonPetType("slot3");
        
        // Assert
        assertEquals("delivery_truck", petType1);
        assertEquals("food_truck", petType2);
        assertEquals("monster_truck", petType3);
    }

    @Test
    public void testNonExistentSlot() {
        // Act & Assert
        assertEquals("N/A", petToJson.readJsonName("slot4"));
        assertEquals(-1, petToJson.readJsonHealth("slot4"));
        assertEquals(-1, petToJson.readJsonSleep("slot4"));
        assertEquals("N/A", petToJson.readJsonPetType("slot4"));
    }

    @Test
    public void testUpdateAndReadCycle() throws IOException {
        // Test updating a pet and then reading the updated values
        
        // Arrange
        String slot = "slot1";
        String petType = "cement_truck";
        String name = "Cementy";
        int health = 95;
        int sleep = 90;
        int fullness = 80;
        int happiness = 85;
        String state = "happy";
        int playerScore = 500;

        // Act - Update
        petToJson.updateJsonPet(slot, petType, name, health, sleep, fullness, happiness, state, playerScore);
        
        // Act - Read
        String readPetType = petToJson.readJsonPetType(slot);
        String readName = petToJson.readJsonName(slot);
        int readHealth = petToJson.readJsonHealth(slot);
        int readSleep = petToJson.readJsonSleep(slot);
        int readFullness = petToJson.readJsonFullness(slot);
        int readHappiness = petToJson.readJsonHappiness(slot);
        String readState = petToJson.readJsonState(slot);
        int readPlayerScore = petToJson.readJsonPlayerScore(slot);
        
        // Assert
        assertEquals(petType, readPetType);
        assertEquals(name, readName);
        assertEquals(health, readHealth);
        assertEquals(sleep, readSleep);
        assertEquals(fullness, readFullness);
        assertEquals(happiness, readHappiness);
        assertEquals(state, readState);
        assertEquals(playerScore, readPlayerScore);
    }

    @Test
    public void testMalformedJson() throws IOException {
        // Arrange - Create a malformed JSON file
        String malformedJson = "{ This is not valid JSON }";
        Files.writeString(Path.of("PetSaveFile.json"), malformedJson);
        
        // Act & Assert - Methods should handle the error gracefully
        assertEquals("N/A", petToJson.readJsonName("slot1"));
        assertEquals(-1, petToJson.readJsonHealth("slot1"));
        assertEquals("N/A", petToJson.readJsonState("slot1"));
        assertNull(petToJson.readLastLoginTime());
        
        // Test the update methods don't throw exceptions with malformed JSON
        assertDoesNotThrow(() -> petToJson.updateJsonPet("slot1", "truck", "Name", 100, 100, 100, 100, "normal", 0));
        assertDoesNotThrow(() -> petToJson.updateJsonInventory("inventory1", 1, 2, 3, 4, 5, 6, 7));
        assertDoesNotThrow(() -> petToJson.updateJsonSettings("settings", 50, 75));
        assertDoesNotThrow(() -> petToJson.updateJsonPControls("parentalControls", "pass", "00:00-23:59"));
    }

    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            "--select-class", "ParentalControlsTests",
            "--class-path", "."
        );
    }
}