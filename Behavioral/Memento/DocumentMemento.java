package Behavioral.Memento;

// Purpose: Memento class that stores a snapshot of the Originator's state.
// Syntax: This class is immutable; state cannot be modified after creation.
public class DocumentMemento {
    private String content;

    // Purpose: Capture and store the document state at a specific point in time.
    public DocumentMemento(String content) {
        this.content = content;
    }

    // Purpose: Allow Originator (and only Originator) to retrieve the saved state.
    public String getSavedContent() {
        return content;
    }
}
