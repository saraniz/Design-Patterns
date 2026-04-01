package Behavioral.Memento;

import java.util.ArrayList;
import java.util.List;

// Purpose: Caretaker class that manages a collection of mementos (history).
// Syntax: Stores mementos but does not modify them; treats them as opaque objects.
public class History {
    
    // Purpose: Maintain an ordered list of document states.
    private List<DocumentMemento> mementos = new ArrayList<>();

    // Purpose: Add a new snapshot to the history.
    public void addMemento(DocumentMemento memento) {
        mementos.add(memento);
    }

    // Purpose: Retrieve a specific historical state by index.
    public DocumentMemento getMemento(int index) {
        return mementos.get(index);
    }
}
