package FinalProj;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundTest {
        public static void main(String[] args) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(
                SoundTest.class.getResource("/FinalProj/dramatic-synth-echo-43970.wav")
            );

            System.out.println(ais.getFormat());

            Clip clip = AudioSystem.getClip();
            clip.open(ais);
            clip.start();

            Thread.sleep(3000); // keep JVM alive

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
