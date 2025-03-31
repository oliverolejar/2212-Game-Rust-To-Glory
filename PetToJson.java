import java.io.IOException;
import java.nio.file.*;
import java.util.regex.*;

public class PetToJson {
    
    private String jsonFileStr;

    public void updateJsonPet(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String updatedPet = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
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

            Files.write(Path.of("PetSaveFile.json"), updatedPet.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public void updateJsonInventory(String inventory, int gasoline, int regularDiesel, int xlDiesel, int tireTuneUp, int windowCleaning, int oilChange, int wrench){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String updatedInventory = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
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

            Files.write(Path.of("PetSaveFile.json"), updatedInventory.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public void updateJsonSettings(String settings, int volume, int brightness){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String updatedSettings = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
                "\"" + settings + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + settings + "\": {\n" +
                "\t\t\"volume\":" + volume + ",\n" +
                "\t\t\"brightness\":" + brightness + "\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedSettings.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public void updateJsonPControls(String pControls,String password, String timeRestrictions){
        try {
            jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));

            String updatedpControls = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
                "\"" + pControls + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + pControls + "\": {\n" +
                "\t\t\"password\":\"" + password + "\",\n" +
                "\t\t\"time restrictions\":\"" + timeRestrictions + "\"\n" +
                "\t}"
            );

            Files.write(Path.of("PetSaveFile.json"), updatedpControls.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public void saveLastLoginTime(String timestamp) {
    try {
        jsonFileStr = Files.readString(Path.of("PetSaveFile.json"));
        
        // Check if lastLogin key already exists
        if (jsonFileStr.contains("\"lastLogin\"")) {
            // Replace existing timestamp
            String updatedJson = jsonFileStr.replaceAll(
                "\"lastLogin\"\\s*:\\s*\"[^\"]*\"",
                "\"lastLogin\": \"" + timestamp + "\""
            );
            Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());
        } else {
            // Add new timestamp at the end of the JSON object (before the last })
            String updatedJson = jsonFileStr.replaceAll(
                "}\\s*$", 
                ",\n\t\"lastLogin\": \"" + timestamp + "\"\n}"
            );
            Files.write(Path.of("PetSaveFile.json"), updatedJson.getBytes());
        }
        
    } catch (IOException e) {
        System.err.println("Error saving last login time: " + e.getMessage());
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

            String locateStr = "\"" + pControls + "\"\\s*:\\s*\\{.*?\"timeRestrictions\"\\s*:\\s*\"([^\"]+)\".*?\\}";
            Pattern pattern = Pattern.compile(locateStr, Pattern.DOTALL);
            Matcher matcher = pattern.matcher(jsonFileStr);

            if (matcher.find()) {
                return matcher.group(1); 
            } else {
                // Default if not found
                return "None";
            }

        } catch (Exception e) {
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
}
