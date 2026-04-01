package Behavioral.Memento;

// Purpose: Originator class that maintains the actual state (document content).
// Syntax: Creates mementos to save state and restores from them.
public class Document {
    private String content;

    // Purpose: Initialize document with starting content.
    public Document(String content) {
        this.content = content;
    }

    // Purpose: Modify the document state.
    public void write(String text) {
        this.content += text;
    }

    // Purpose: Expose current state for inspection.
    public String getContent() {
        return content;
    }

    // Purpose: Create a memento snapshot of current state without exposing internals.
    // Syntax: Memento captures the state at this moment.
    public DocumentMemento createMemento() {
        return new DocumentMemento(content);
    }

    // Purpose: Restore document to a previous state stored in memento.
    // Syntax: Memento is immutable; only its saved content is used.
    public void restoreFromMemento(DocumentMemento memento) {
        this.content = memento.getSavedContent();
    }
}
