import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ParentalControls {
    private static final String SAVE_FILE = "PetSaveFile.json";

    // Check if a password exists in the save file
    public boolean isPasswordSet() {
        return getPasswordFromSaveFile() != null;
    }

    // Validate the entered password
    public boolean validatePassword(String enteredPassword) {
        String existingPassword = getPasswordFromSaveFile();
        return existingPassword != null && existingPassword.equals(enteredPassword);
    }

    // Set a new password
    public void setPassword(String newPassword) {
        savePasswordToSaveFile(newPassword);
    }

    // Get usage statistics (placeholder logic)
    public String getUsageStatistics() {
        // Replace with actual logic to calculate usage statistics
        return "Total Playtime: 10 hours\nAverage Playtime: 1 hour/day";
    }

    // Set time restrictions (placeholder logic)
    public void setTimeRestrictions(String restrictions) {
        // Replace with actual logic to save time restrictions
        System.out.println("Time restrictions set to: " + restrictions);
    }

    // Revive a pet (placeholder logic)
    public void revivePet(Pet pet) {
        if (pet.isDead()) {
            pet.setFullness(100);
            pet.setHappiness(100);
            pet.setSleep(100);
            pet.setHealth(100);
            pet.setDead(false);
            System.out.println("Pet revived successfully!");
        } else {
            System.out.println("Pet is not dead and does not need revival.");
        }
    }

    // Helper method to get the password from the save file
    private String getPasswordFromSaveFile() {
        try (FileReader reader = new FileReader(SAVE_FILE)) {
            JSONObject json = new JSONObject(new JSONTokener(reader));
            return json.optString("password", null);
        } catch (IOException e) {
            // File not found or other error
            return null;
        }
    }

    // Helper method to save the password to the save file
    private void savePasswordToSaveFile(String password) {
        try (FileWriter writer = new FileWriter(SAVE_FILE)) {
            JSONObject json = new JSONObject();
            json.put("password", password);
            writer.write(json.toString(4)); // Pretty print with 4 spaces
        } catch (IOException e) {
            System.err.println("Error saving password: " + e.getMessage());
        }
    }
}