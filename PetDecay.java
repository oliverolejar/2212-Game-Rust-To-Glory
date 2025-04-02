import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * The PetDecay class handles the logic for applying time-based decay to the stats
 * of pets stored in different slots. It calculates the time elapsed since the last
 * login and reduces the pet's stats accordingly. If a pet's stats reach critical
 * levels, the pet is marked as "dead."
 */
public class PetDecay{
    private PetToJson petToJson; 

    /**
     * Constructs a PetDecay instance and initializes the PetToJson object
     * for reading and updating pet data.
     */
    public PetDecay() {
        this.petToJson = new PetToJson();
    }

    /**
     * Updates the last login time to the current time.
     * This is used to track the time elapsed between game sessions.
     */
    // Update the last login time
    public void updateLastLoginTime() {
        LocalDateTime now = LocalDateTime.now();
        petToJson.saveLastLoginTime(now.toString());
    }

    /**
     * Applies time-based decay to all pet slots based on the time elapsed
     * since the last login. If no last login time is found, it initializes
     * the last login time to the current time.
     */
    public void applyTimeDecay() {
        String lastLoginStr = petToJson.readLastLoginTime();
        LocalDateTime lastLogin = null;
        
        if (lastLoginStr != null) {
            try {
                lastLogin = LocalDateTime.parse(lastLoginStr);
            } catch (Exception e) {
                System.err.println("Error parsing last login time: " + e.getMessage());
            }
        }
        
        LocalDateTime now = LocalDateTime.now();
        
        if (lastLogin == null) {
            // First time running the game or corrupted data
            updateLastLoginTime();
            return;
        }
        
        // Calculate hours elapsed since last login
        long hoursElapsed = ChronoUnit.HOURS.between(lastLogin, now);
        
        if (hoursElapsed <= 0) {
            return; // No time has passed or the clock was set back
        }
        
        // Apply decay to each slot
        applyDecayToSlot("slot1", hoursElapsed);
        applyDecayToSlot("slot2", hoursElapsed);
        applyDecayToSlot("slot3", hoursElapsed);
        
        // Update the last login time
        updateLastLoginTime();
    }
    
    /**
     * Applies time-based decay to a specific pet slot. The decay rates for
     * health, sleep, fullness, and happiness are applied based on the hours
     * elapsed since the last login.
     *
     * @param slot         The slot identifier (e.g., "slot1", "slot2").
     * @param hoursElapsed The number of hours elapsed since the last login.
     */
    private void applyDecayToSlot(String slot, long hoursElapsed) {
        // Check if this slot has a pet
        String petType = petToJson.readJsonPetType(slot);
        if (petType == null || petType.equals("N/A")) {
            return; // No pet in this slot
        }
        
        // Read current stats
        String name = petToJson.readJsonName(slot);
        int health = petToJson.readJsonHealth(slot);
        int sleep = petToJson.readJsonSleep(slot);
        int fullness = petToJson.readJsonFullness(slot);
        int happiness = petToJson.readJsonHappiness(slot);
        String state = petToJson.readJsonState(slot);
        int playerScore = petToJson.readJsonPlayerScore(slot);
        
        // Skip if pet is already dead
        if (state.equalsIgnoreCase("dead")) {
            return;
        }
        
        // Apply decay rates - you can adjust these values
        // Let's say pets lose stats at these rates per hour:
        int healthDecay = (int)(hoursElapsed * 1);    // 1 point per hour
        int sleepDecay = (int)(hoursElapsed * 2);     // 2 points per hour
        int fullnessDecay = (int)(hoursElapsed * 3);  // 3 points per hour
        int happinessDecay = (int)(hoursElapsed * 2); // 2 points per hour
        
        // Apply the decay
        health = Math.max(0, health - healthDecay);
        sleep = Math.max(0, sleep - sleepDecay);
        fullness = Math.max(0, fullness - fullnessDecay);
        happiness = Math.max(0, happiness - happinessDecay);
        
        // Check if pet has died 
        if (health <= 0 || sleep <= 0 || fullness <= 0 || happiness <= 0) {
            state = "dead";
        }
        
        // Update the pet with new stats
        petToJson.updateJsonPet(
            slot,
            petType,
            name,
            health,
            sleep,
            fullness,
            happiness,
            state,
            playerScore
        );
        
        System.out.println("Applied time decay to " + name + " in " + slot + ". Hours elapsed: " + hoursElapsed);
    }
}