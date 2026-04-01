# Adapter Pattern - Object Adapter (Composition)

## What this example shows

This folder demonstrates the **Object Adapter** version of the Adapter Pattern.

Here, the adapter:
- implements the target interface
- contains an object of the adaptee class

## Scenario

The client works with `MediaPlayer`, but an existing WAV-only class `WavPlayer` uses a different method signature.

The adapter (`WavAdapter`) translates client calls to the adaptee.

## Files

- `MediaPlayer.java` - target interface expected by the client
- `WavPlayer.java` - old incompatible class (adaptee)
- `WavAdapter.java` - adapter that wraps `WavPlayer`
- `Main.java` - client using `MediaPlayer` reference

## Flow

1. Client creates `WavAdapter` with `WavPlayer`
2. Client calls `play(fileName)` through `MediaPlayer`
3. Adapter delegates to `playWavFile(fileName)`
4. WAV file plays through old implementation

## Expected Output

Playing WAV file: song.wav
