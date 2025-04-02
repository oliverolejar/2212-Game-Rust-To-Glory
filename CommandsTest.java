import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommandsTest {
    
    @Test
    public void testDeadState(){
        Pet pet = new Pet("slot0", "delivery_truck", "Test", 0, 100, 100, 100, "normal", 0);
        Commands commands = new Commands(pet, null);
        commands.UpdateState();
        assertTrue(pet.getState().equals("dead"));
    }

    public static void main(String[] args) {
        org.junit.platform.console.ConsoleLauncher.main(
            "--select-class", "CommandsTest",
            "--class-path", "."
        );
    }
}
