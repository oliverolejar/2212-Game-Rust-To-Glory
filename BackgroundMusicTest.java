import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class BackgroundMusicTest {

    private Clip backgroundClip;

    public BackgroundMusicTest() {
        playBackgroundMusic();
    }

    private void playBackgroundMusic() {
        try {
            File musicFile = new File("background_music.wav");
            System.out.println("Looking for music file at: " + musicFile.getAbsolutePath());
            if (!musicFile.exists()) {
                System.err.println("Music file not found!");
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            System.out.println("Audio input stream loaded successfully.");
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioInputStream);
            System.out.println("Audio clip opened successfully.");
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundClip.start();
            System.out.println("Background music is playing...");
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Unsupported audio file format.");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Error reading the audio file.");
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            System.err.println("Audio line unavailable.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new BackgroundMusicTest();
        try {
            Thread.sleep(10000); // Keep the program running for 10 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}