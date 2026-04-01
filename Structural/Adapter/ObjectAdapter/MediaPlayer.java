package Structural.Adapter.ObjectAdapter;

/**
 * This is the target interface that the client expects to work with. It defines the method play() that takes a file name as an argument. The MediaPlayer interface is implemented by the AudioPlayer class, which is the concrete implementation of the target interface.
 */
public interface MediaPlayer {

    void play(String fileName);

}