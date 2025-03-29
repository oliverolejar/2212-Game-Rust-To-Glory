import java.nio.file.*;
import java.io.IOException;
import java.util.regex.*;

public class PetToJson {
    
    private String jsonFileStr;

    public void updateJsonPet(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        try {
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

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

            Files.write(Path.of("group83/PetSaveFile.json"), updatedPet.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public void updateJsonInventory(String inventory, int gasoline, int regularDiesel, int xlDiesel, int tireTuneUp, int windowCleaning, int oilChange){
        try {
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String updatedInventory = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
                "\"" + inventory + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + inventory + "\": {\n" +
                "\t\t\"Gasoline\":" + gasoline + ",\n" +
                "\t\t\"Regular Diesel\":" + regularDiesel + ",\n" +
                "\t\t\"XL Diesel\":" + xlDiesel + ",\n" +
                "\t\t\"Tire Tune-up\":" + tireTuneUp + ",\n" +
                "\t\t\"Window Cleaning\":" + windowCleaning + ",\n" +
                "\t\t\"Oil Change\":" + oilChange + "\n" +
                "\t}"
            );

            Files.write(Path.of("group83/PetSaveFile.json"), updatedInventory.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

    public String readJsonPetType(String slot){
        try {
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"health\"\\s*:\\s*\"([^\"]+)\".*?\\}";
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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"sleep\"\\s*:\\s*\"([^\"]+)\".*?\\}";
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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"fullness\"\\s*:\\s*\"([^\"]+)\".*?\\}";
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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"happiness\"\\s*:\\s*\"([^\"]+)\".*?\\}";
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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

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
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String locateStr = "\"" + slot + "\"\\s*:\\s*\\{.*?\"playerScore\"\\s*:\\s*\"([^\"]+)\".*?\\}";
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

}
