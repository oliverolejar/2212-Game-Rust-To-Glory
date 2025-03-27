import java.nio.file.*;
import java.io.IOException;

public class PetToJson {
    
    private String jsonFileStr;

    public void updateJson(String slot, String petType, String name, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        try {
            jsonFileStr = Files.readString(Path.of("group83/PetSaveFile.json"));

            String updatedStats = jsonFileStr.replaceAll(       // VERY CAREFULL WHEN EDITING FILE, REMOVING 1 CHARACTER CAN CURRUPT SAVE FUNCTION
                "\"" + slot + "\"\\s*:\\s*\\{[^}]*\\}",
                "\"" + slot + "\": {\n" +
                "\t\t\"petType\":\"" + petType + "\",\n" +
                "\t\t\"name\":\"" + name + "\",\n" +
                "\t\t\"health\":\"" + health + "\",\n" +
                "\t\t\"sleep\":\"" + sleep + "\",\n" +
                "\t\t\"fullness\":\"" + fullness + "\",\n" +
                "\t\t\"happiness\":\"" + happiness + "\",\n" +
                "\t\t\"state\":\"" + state + "\",\n" +
                "\t\t\"playerScore\":\"" + playerScore + "\"\n" +
                "\t}"
            );

            Files.write(Path.of("group83/PetSaveFile.json"), updatedStats.getBytes());

        } catch (IOException e){
            // FILL ERROR CASE
        }
    }

}
