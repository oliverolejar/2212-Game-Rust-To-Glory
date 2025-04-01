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

    /**
     * This methods will extract the name of the pet from the save file
     * @param slot determine which save slot
     * @return the name of the pet
     */
    public String readJsonName(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"name\"\\s*:\\s*\"([^\"]+)\".*?\\}";    // loacte the name section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return matcher.group(1);    // return the name
            } else {
                System.out.println("Unable to find name from this slot");
                return "N/A";
            }

        } catch (Exception e) {
            System.out.println("Unable to find name");      // print to terminal if reading or writing to json is corrupted
            return "N/A";
        }
    }

    /**
     * This method will extract the health value of the pet from save file
     * @param slot determine which save slot
     * @return the value of the saved health
     */
    public int readJsonHealth(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"health\"\\s*:\\s*(-?\\d+).*?\\}";      // loacte the health section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return the health
            } else {
                System.out.println("Unable to find health from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find health");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract the sleep value from the pet from the save file
     * @param slot determine which save slot
     * @return the value of the saved sleep 
     */
    public int readJsonSleep(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"sleep\"\\s*:\\s*(-?\\d+).*?\\}";       // loacte the sleep section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return the sleep
            } else {
                System.out.println("Unable to find sleep from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find sleep");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract the hunger value from the pet from this save file
     * @param slot dtermine which save slot
     * @return the value of saved fullness
     */
    public int readJsonFullness(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json file as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"fullness\"\\s*:\\s*(-?\\d+).*?\\}";        // loacte the fullness section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return the fullness
            } else {
                System.out.println("Unable to find fullness from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find fullness");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract the happiness value from the pet save file
     * @param slot determine which save slot
     * @return the value of saved happiness
     */
    public int readJsonHappiness(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));        // save json file as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"happiness\"\\s*:\\s*(-?\\d+).*?\\}";       // loacte the happiness section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return the happiness
            } else {
                System.out.println("Unable to find happiness from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find happiness");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract the state value from the pet save file
     * @param slot determine which save slot
     * @return the value of saved state
     */
    public String readJsonState(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));        // save json as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"state\"\\s*:\\s*\"([^\"]+)\".*?\\}";       // loacte the state section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return matcher.group(1);        // return the state
            } else {
                System.out.println("Unable to find state from this slot");
                return "N/A";
            }

        } catch (Exception e) {
            System.out.println("Unable to find state");    // print to terminal if reading or writing to json is corrupted
            return "N/A";
        }
    }

    /**
     * This method will extract the player score value from the pet save file
     * @param slot determine which save slot
     * @return the value of saved player score
     */
    public int readJsonPlayerScore(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));        // save json as string

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"playerScore\"\\s*:\\s*(-?\\d+).*?\\}";     // loacte the score section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return the score
            } else {
                System.out.println("Unable to find score from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find score");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of gas from pet save file
     * @param inventory determine which slot
     * @return the number of gasoline in pet inventory
     */
    public int readJsonGasoline(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"gasoline\"\\s*:\\s*(-?\\d+).*?\\}";   // loacte the gasoline section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));  // return number of gas
            } else {
                System.out.println("Unable to find gasoline from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find gasoline");  // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of diesel from pet save file
     * @param inventory determine which pet slot
     * @return number of regular diesel in pet inventory
     */
    public int readJsonRegularDiesel(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"regularDiesel\"\\s*:\\s*(-?\\d+).*?\\}";  // loacte the diesel section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of diesel
            } else {
                System.out.println("Unable to find diesel from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find diesel");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of xl diesel from pet save file
     * @param inventory determine which pet slot
     * @return number of xl diesel in pet inventory
     */
    public int readJsonXLDiesel(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"xlDiesel\"\\s*:\\s*(-?\\d+).*?\\}";   // loacte the xl diesel section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of xl diesel
            } else {
                System.out.println("Unable to find xl diesel from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find xl diesel");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of tune ups from pet save file
     * @param inventory determine which pet slot
     * @return number of tune ups in pet inventory
     */
    public int readJsonTireTuneUp(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"tireTuneUp\"\\s*:\\s*(-?\\d+).*?\\}";     // loacte the tune ups section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of tire tune ups
            } else {
                System.out.println("Unable to find tire tune-ups from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find tire tune-ups");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of window cleanings from pet save file
     * @param inventory determine which pet slot
     * @return number of window cleanings in pet inventory
     */
    public int readJsonWindowCleaining(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"windowCleaning\"\\s*:\\s*(-?\\d+).*?\\}";     // loacte the window cleaning section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of window cleanings
            } else {
                System.out.println("Unable to find window cleanings from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find window cleanings");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of oil changes from pet save file
     * @param inventory determine which pet slot
     * @return number of oil changes in pet inventory
     */
    public int readJsonOilChange(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));         // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"oilChange\"\\s*:\\s*(-?\\d+).*?\\}";      // loacte the oil change section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of oil changes
            } else {
                System.out.println("Unable to find oil changes from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find oil changes");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will extract number of wrenches from pet save file
     * @param inventory determine which pet slot
     * @return number of wrenches in pet inventory
     */
    public int readJsonWrench(String inventory){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));        // save json as string

            String locateStr = "\"" + inventory + "\"\\s*:\\s*\\{.*?\"wrench\"\\s*:\\s*(-?\\d+).*?\\}";     // loacte the wrench section based on slot number
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return number of wrenches
            } else {
                System.out.println("Unable to find wrenches from this slot");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find wrenches");    // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will return the volume
     * @param settings determine the area of the save file
     * @return the volume as an int
     */
    public int readJsonVolume(String settings){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + settings + "\"\\s*:\\s*\\{.*?\"volume\"\\s*:\\s*(-?\\d+).*?\\}";  // loacte the settings section
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return volume number
            } else {
                System.out.println("Unable to find volume");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find and read volume");   // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will return the brightness
     * @param settings determine the area of the save file
     * @return the brightness as an int
     */
    public int readJsonBrightness(String settings){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + settings + "\"\\s*:\\s*\\{.*?\"brightness\"\\s*:\\s*(-?\\d+).*?\\}";      // loacte the settings section
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);
    
            if (matcher.find()) {
                return Integer.parseInt(matcher.group(1));      // return brightness number
            } else {
                System.out.println("Unable to find brightness");
                return -1;
            }

        } catch (Exception e) {
            System.out.println("Unable to find and read brightness");   // print to terminal if reading or writing to json is corrupted
            return -1;
        }
    }

    /**
     * This method will return the password for parental controls
     * @param pControls determine area on the save file
     * @return the password as a string
     */
    public String readJsonPassword(String pControls) {
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));    // save json as string

            String locateStr = "\"" + pControls + "\"\\s*:\\s*\\{.*?\"password\"\\s*:\\s*\"([^\"]+)\".*?\\}";   // loacte the parental controls section
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);

            if (matcher.find()) {
                return matcher.group(1);        // return the password string
            } else {
                System.out.println("Unable to find password");
                return "defaultPassword";
            }

        } catch (Exception e) {
            System.out.println("Unable to find and read password");   // print to terminal if reading or writing to json is corrupted
            return "defaultPassword";
        }
    }

    /**
     * This method will return the time restrictions for parental controls
     * @param pControls determine area on the save file
     * @return the time restriction as a string
     */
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

    /**
     * This method gets the last login time from the save file
     * @return the last login as a string
     */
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

    /**
     * This method gets the play times from the user 
     * @param key determine spot on save file
     * @return the play times as a map
     */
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

/**
 * This method gets the pet type from a specific save slot
 * @param slot determine which save slot
 * @return return the pet type as a string
 */
public String readJsonPetType(String slot){
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

        String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"petType\"\\s*:\\s*\"([^\"]+)\".*?\\}";     // locate pet type spot on save file
        Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(jsonFileStr);
    
        if (matcher.find()) {
            return matcher.group(1);   // return pet type
        } else {
            System.out.println("Unable to find pet type from this slot");
            return "N/A";
        }

    } catch (Exception e) {                                 // when reading file corrupts
        System.out.println("Unable to find pet type");
        return "N/A";
    }
}
}
