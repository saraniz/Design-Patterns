package Structural.Adapter.ObjectAdapter;

// this is the adapter class that implements the target interface and holds a reference to an instance of the adaptee class. The WavAdapter class translates the request from the client to the adaptee by calling the playWavFile() method of the WavPlayer class.
public class WavAdapter implements MediaPlayer {

    //private mean only accessible within this class. wavPlayer hold object of the adaptee class
    private WavPlayer wavPlayer;

    //when creating adapter object, The adapter is being given the old class object so it can reuse it.
    public WavAdapter(WavPlayer wavPlayer) {
        this.wavPlayer = wavPlayer;
    }

    //override the play method from the MediaPlayer interface. This is the method that the client will call to play a media file.
    //inside this method, the adapter translates the request from the client to the adaptee by calling the playWavFile() method of the WavPlayer class. This allows the client to use the new interface (MediaPlayer) while still being able to work with the old implementation (WavPlayer).
    @Override
    public void play(String fileName) {
        wavPlayer.playWavFile(fileName); // translating request
    }
}
