package Structural.Adapter.ObjectAdapter;

// this is the client class
public class Main {
    public static void main(String[] args) {
        MediaPlayer player; //reference variable for interface type

        // Using WAV through adapter
        /* new WavPlayer() → creates adaptee object
        new WavAdapter(...) → creates adapter object and passes adaptee inside
        Adapter is assigned to MediaPlayer reference

        This is called polymorphism:
        Interface reference holding an implementing object. 
        
        MediaPlayer is an interface
        • player is a variable that can store objects
        • But it can only store objects of classes that implement MediaPlayer

        So this variable does not store a specific class type.
        It stores any object that follows the MediaPlayer rules.
        
        */
        player = new WavAdapter(new WavPlayer());
        player.play("song.wav");
    }
}
