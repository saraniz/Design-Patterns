package Structural.Adapter.ObjectAdapter;

/* This the adaptee class. that mean this is the old existinng incompatible class */
public class WavPlayer {

    // this is the different method that the client want to use but it is not compatible with the target interface
    public void playWavFile(String fileName) {
        System.out.println("Playing WAV file: " + fileName);
    }
}
