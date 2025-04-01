/**
 * This class is used to update the save files, settings, and parental controls
 * stored in the json file. It is also used to read values from certain save locations
 * on the json file
 * @see PetSaveFile.json
 * @author Oliver Olejar, (Updated by John Macphie)
 */

 // import neccessary libraries
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.*;

public class PetToJson {
    
    private String jsonFileStr;     // will hold the entirety of the json file as a string

    /**
     * This method is used to save values related to a pet to a certain save slot
     * within the 3 spots
     * @param slot which save slot the values belong too
     * @param petType the type related to the pet
     * @param name the name provided by user
     * @param health current health of pet at save time
     * @param sleep current sleep value of pet at save time
     * @param fullness current hunger level at save time
     * @param happiness current happiness level at save time
     * @param state current state of pet at save time
     * @param playerScore current score for the player for that pet at save time
     * 
     * @throws IOException if reading or writing is corrupted
     */
    public void updateJsonPet(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            // first arguement is to locate the specific slot the update needs to go to, and the second is to replace the saved values with the updated ones
            String updatedPet = jsonFileStr.replaceAll(       
                "\"" + slot + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + slot + "\": {\n" +
                "\t\t\"petType\":\"" + petType + "\",\n" +
                "\t\t\"name\":\"" + name + "\",\n" +
                "\t\t\"health\":" + health + ",\n" +
                "\t\t\"sleep\":" + sleep + ",\n" +
                "\t\t\"fullness\":" + fullness + ",\n" +
                "\t\t\"happiness\":" + happiness + ",\n" +
                "\t\t\"state\":\"" + state + "\",\n" +
                "\t\t\"playerScore\":" + playerScore + "\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedPet.getBytes());    // write the updated version to the json file

        } catch (IOException e){
            System.out.println("Unable to save the updated pet values");    // print to terminal if reading or writing to json is corrupted
        }
    }

    /**
     * This method is used to update the inventory related to the pet
     * @param inventory used to identify which save slot this update belongs too
     * @param gasoline number of gas items
     * @param regularDiesel number of diesel items
     * @param xlDiesel number of xl diesel items
     * @param tireTuneUp number of tire fixes
     * @param windowCleaning number of window cleanings
     * @param oilChange number of oil changes
     * @param wrench number of wrenches
     * 
     * @throws IOException if reading or writing is corrupted
     */
    public void updateJsonInventory(String inventory, int gasoline, int regularDiesel, int xlDiesel, int tireTuneUp, int windowCleaning, int oilChange, int wrench){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            // first arguement is to locate the specific slot the update needs to go to, and the second is to replace the saved values with the updated ones
            String updatedInventory = jsonFileStr.replaceAll(       
                "\"" + inventory + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + inventory + "\": {\n" +
                "\t\t\"gasoline\":" + gasoline + ",\n" +
                "\t\t\"regularDiesel\":" + regularDiesel + ",\n" +
                "\t\t\"xlDiesel\":" + xlDiesel + ",\n" +
                "\t\t\"tireTuneUp\":" + tireTuneUp + ",\n" +
                "\t\t\"windowCleaning\":" + windowCleaning + ",\n" +
                "\t\t\"oilChange\":" + oilChange + ",\n" +
                "\t\t\"wrench\":" + wrench + "\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedInventory.getBytes());  // write the updated version to the json file

        } catch (IOException e){
            System.out.println("Unable to save the updated inventory values");    // print to terminal if reading or writing to json is corrupted
        }
    }

    /**
     * This method is used to save the updated settings values
     * @param settings to loacate settings area on json file
     * @param volume value of volume
     * @param brightness value of brightness
     * 
     * @throws IOException if reading or writing is corrupted
     */
    public void updateJsonSettings(String settings, int volume, int brightness){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));     // save json file as string

            // first arguement is to locate the specific area of json the update needs to go to, and the second is to replace the saved values with the updated ones
            String updatedSettings = jsonFileStr.replaceAll(       
                "\"" + settings + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + settings + "\": {\n" +
                "\t\t\"volume\":" + volume + ",\n" +
                "\t\t\"brightness\":" + brightness + "\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedSettings.getBytes());   // write the updated version to the json file

        } catch (IOException e){
            System.out.println("Unable to save the updated inventory values");    // print to terminal if reading or writing to json is corrupted
        }
    }

    /**
     * This method is used to updated the parental control values
     * @param pControls to locate where in the json file
     * @param password new password string
     * @param timeRestrictions new time restriction values
     */
    public void updateJsonPControls(String pControls,String password, String timeRestrictions){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            // first arguement is to locate the specific area of json the update needs to go to, and the second is to replace the saved values with the updated ones
            String updatedpControls = jsonFileStr.replaceAll(       
                "\"" + pControls + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + pControls + "\": {\n" +
                "\t\t\"password\":\"" + password + "\",\n" +
                "\t\t\"time restrictions\":\"" + timeRestrictions + "\"\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedpControls.getBytes());  // write the updated version to the json file

        } catch (IOException e){
            System.out.println("Unable to save the updated inventory values");    // print to terminal if reading or writing to json is corrupted
        }
    }

    /**
     * This method is used to update the time of last login
     * @param timestamp updated timestamp
     */
    public void saveLastLoginTime(String timestamp) {
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string
            
            // Check if lastLogin key already exists
            if (jsonFileStr.contains("\"lastLogin\"")) {
                // Replace existing timestamp
                String updatedJson = jsonFileStr.replaceAll(
                    "\"lastLogin\"\\s*:\\s*\"[^\"]*\"",
                    "\"lastLogin\": \"" + timestamp + "\""
                );
                Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());   // write the updated version to the json file
            } else {
                // Add new timestamp at the end of the JSON object (before the last })
                String updatedJson = jsonFileStr.replaceAll(
                    "}\\s*$", 
                    ",\n\t\"lastLogin\": \"" + timestamp + "\"\n}"
                );
                Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());   // write the updated version to the json file
            }
            
        } catch (IOException e) {
            System.err.println("Error saving last login time: " + e.getMessage());  // print to terminal if reading or writing to json is corrupted
        }
    }

    


    /**
     * Updates the play time data in the JSON file.
     * Assumes your PetToJson class already has methods to handle JSON files.
     * 
     * @param key The JSON key for play time data
     * @param playTimes Map containing date -> minutes played
     */
    public void updateJsonPlayTimes(String key, Map<String, Integer> playTimes) {
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));     // save json file as string
            
            // Convert the playtime map to a JSON-formatted string
            StringBuilder playTimeData = new StringBuilder();
            playTimeData.append("{");
            
            boolean first = true;
            for (Map.Entry<String, Integer> entry : playTimes.entrySet()) {
                if (!first) {
                    playTimeData.append(",");
                }
                playTimeData.append("\"").append(entry.getKey()).append("\":");
                playTimeData.append(entry.getValue());
                first = false;
            }
            
            playTimeData.append("}");
            
            String playTimeJson = playTimeData.toString();
            System.out.println("Saving play time data: " + playTimeJson);
            
            // Check if playTime key already exists in the JSON
            if (jsonFileStr.contains("\"" + key + "\"")) {
                // Update existing playTime data
                String updatedJson = jsonFileStr.replaceAll(
                    "\"" + key + "\"\\s*:\\s*\\{[^}]*\\}",
                    "\"" + key + "\": " + playTimeJson
                );
                Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());   // write the updated version to the json file
            } else {
                // Add new playTime data at the end of the JSON file (before the last })
                String updatedJson = jsonFileStr.replaceAll(
                    "}\\s*$", 
                    ",\n\t\"" + key + "\": " + playTimeJson + "\n}"
                );
                Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());   // write the updated version to the json file
            }
        } catch (Exception e) {
            System.err.println("Error updating play time data: " + e.getMessage()); // print to terminal if reading or writing to json is corrupted
            e.printStackTrace();
        }
    }

    public String readJsonName(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"name\"\\s*:\\s*\"([^\"]+)\".*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return matcher.group(1); 
            } else {
                // Fill case
                return "N/A";
            }

        } catch (Exception e) {
            // TODO: handle exception
            return "test";
        }
    }

    public int readJsonHealth(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"health\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonSleep(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"sleep\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonFullness(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"fullness\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonHappiness(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"happiness\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public String readJsonState(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"state\"\\s*:\\s*\"([^\"]+)\".*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return matcher.group(1); 
            } else {
                // Fill case
                return "N/A";
            }

        } catch (Exception e) {
            // TODO: handle exception
            return "test";
        }
    }

    public int readJsonPlayerScore(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"playerScore\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonGasoline(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"gasoline\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonRegularDiesel(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"regularDiesel\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonXLDiesel(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"xlDiesel\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonTireTuneUp(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"tireTuneUp\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonWindowCleaining(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"windowCleaning\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonOilChange(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"oilChange\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonWrench(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"wrench\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonVolume(String settings){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + settings + "\"\\s*:\\s*\\{.*?\"volume\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }

    public int readJsonBrightness(String settings){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String locateStr = "\"" + settings + "\"\\s*:\\s*\\{.*?\"brightness\"\\s*:\\s*(-?\\d+).*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1)); 
            } else {
                // Fill case
                return -1;
            }

        } catch (Exception e) {
            // TODO: handle exception
            return -1;
        }
    }
    public String readJsonPassword(String pControls) {
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

        String locateStr = "\"" + pControls + "\"\\s*:\\s*\\{.*?\"password\"\\s*:\\s*\"([^\"]+)\".*?\\}";
        Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(jsonFileStr);

        if (matcher.find()) {
            return matcher.group(1); 
        } else {
            // Default password if not found
            return "defaultPassword";
        }

    } catch (Exception e) {
        // Return default on error
        return "defaultPassword";
    }
}

    public String readJsonTimeRestrictions(String pControls) {
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

        // Changed from "timeRestrictions" to "time restrictions" to match your JSON structure
        String locateStr = "\"" + pControls + "\"\\s*:\\s*\\{.*?\"time restrictions\"\\s*:\\s*\"([^\"]+)\".*?\\}";
        Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(jsonFileStr);

        if (matcher.find()) {
            System.out.println("Found time restrictions: " + matcher.group(1));
            return matcher.group(1); 
        } else {
            System.out.println("No time restrictions found in JSON");
            // Default if not found
            return "None";
        }

    } catch (Exception e) {
        System.err.println("Error reading time restrictions: " + e.getMessage());
        e.printStackTrace();
        // Return default on error
        return "None";
    }
}

    public String readLastLoginTime() {
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));
        
        // Find the lastLogin timestamp
        Pattern pattern = Pattern.compile("\"lastLogin\"\\s*:\\s*\"([^\"]+)\"", Pattern.DOTALL);
        Matcher matcher = pattern.matcher(jsonFileStr);
        
        if (matcher.find()) {
            return matcher.group(1);
        }
        
    } catch (Exception e) {
        System.err.println("Error reading last login time: " + e.getMessage());
    }
    
    return null;
    }

    public Map<String, Integer> readJsonPlayTimes(String key) {
    Map<String, Integer> playTimes = new HashMap<>();
    
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));
        
        // Check if the key exists in the JSON
        String pattern = "\"" + key + "\"\\s*:\\s*(\\{[^}]*\\})";
        Pattern r = Pattern.compile(pattern, Pattern.DOTALL);
        Matcher m = r.matcher(jsonFileStr);
        
        if (m.find()) {
            String playTimeJson = m.group(1);
            System.out.println("Found play time data: " + playTimeJson);
            
            // Extract key-value pairs using a more robust pattern
            Pattern kvPattern = Pattern.compile("\"([^\"]+)\"\\s*:\\s*(\\d+)");
            Matcher kvMatcher = kvPattern.matcher(playTimeJson);
            
            while (kvMatcher.find()) {
                String date = kvMatcher.group(1);
                int minutes = Integer.parseInt(kvMatcher.group(2));
                playTimes.put(date, minutes);
                System.out.println("Added play time entry: " + date + " = " + minutes + " minutes");
            }
        } else {
            System.out.println("No play time data found for key: " + key);
        }
        
    } catch (Exception e) {
        System.err.println("Error reading play time data: " + e.getMessage());
        e.printStackTrace();
    }
    
    return playTimes;
}
    /**
     * Reads generic data from the JSON file.
     * This assumes you already have a way to read specific keys from your JSON.
     * 
     * @param key The JSON key
     * @return The data as a string, or null if not found
     */
    public String readJsonData(String key) {
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));
        
        // Check if the key exists in the JSON
        String pattern = "\"" + key + "\"\\s*:\\s*(\\{[^}]*\\})";
        Pattern r = Pattern.compile(pattern, Pattern.DOTALL);
        Matcher m = r.matcher(jsonFileStr);
        
        if (m.find()) {
            return m.group(1);
        } else {
            System.out.println("No data found for key: " + key);
            return null;
        }
        
    } catch (Exception e) {
        System.err.println("Error reading JSON data: " + e.getMessage());
        return null;
    }
}

public String readJsonPetType(String slot){
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

        String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"petType\"\\s*:\\s*\"([^\"]+)\".*?\\}";
        Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(jsonFileStr);
    
        if (matcher.find()) {
            return matcher.group(1); 
        } else {
            // Fill case
            return "N/A";
        }

    } catch (Exception e) {
        // TODO: handle exception
        return "N/A";
    }
}
}
