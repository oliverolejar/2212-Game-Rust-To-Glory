import java.io.FileWriter;
import java.io.IOException;

public class PetToJson {
    
    private static final String FILE = "PetSaveFile.json";

    // public void updateJson(int health, int sleep, int fullness, int happiness, String state, int playerScore){
    //     try {
    //         FileWriter fileWriter = new FileWriter(FILE);
    //         String block = "{\n" + 
    //                        "\t\"health\":" + health + ",\n" +
    //                        "\t\"sleep\":" + sleep + ",\n" +
    //                        "\t\"fullness\":" + fullness + ",\n" +
    //                        "\t\"happiness\":" + happiness + ",\n" +
    //                        "\t\"state\":" + "\"" + state + "\"" + ",\n" +
    //                        "\t\"playerScore\":" + playerScore + "\n" +
    //                        "}";
    //         fileWriter.write(block);
    //         fileWriter.close();
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    public void updateJson(String slot, int health, int sleep, int fullness, int happiness, String state, int playerScore){
        
    }

}
