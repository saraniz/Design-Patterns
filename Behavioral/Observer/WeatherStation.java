package Behavioral.Observer;

import java.util.ArrayList;
import java.util.List;

/* this is the subject class. the main object being observed
 * • Keeps a list of observers
    • Notifies them when something changes
 * 
 */
public class WeatherStation {
    //keep list of observers. new ArrayList<>() is used to initialize the list of observers when the WeatherStation object is created.
    //create dynamic arraylist to store observers. allows adding/removing observers at runtime.
    List<Observer> observers = new ArrayList<>();
    String weather;

    // method to add observers to the list. allows new observers to subscribe to updates from the WeatherStation.
    void addObserver(Observer o) {
        observers.add(o);
    }

    // method to change weather and notify observers. when the weather changes, this method is called to update the internal state and then notify all registered observers of the change.
    void setWeather(String weather) {
        this.weather = weather;
        notifyObservers(); // after updating the weather, notify all observers about the change.
    }

    // method to notify all observers about the change. iterates through the list of observers and calls their update() method, passing the new weather data.
    void notifyObservers() {
        //  for each observer in the list, call its update method with the new weather data. this allows observers to react to the change in weather.
        for (Observer o : observers) {
            o.update(weather);
        }
    }
}
