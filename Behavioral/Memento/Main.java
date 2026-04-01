package Behavioral.Memento;

// Purpose: Client code demonstrating the Memento pattern with undo/redo capability.
public class Main {
    public static void main(String[] args) {
        // Create originator with initial content.
        Document document = new Document("Initial content\n");
        
        // Create caretaker to store history.
        History history = new History();

        // Modify document and save state to history.
        document.write("Additional content\n");
        history.addMemento(document.createMemento());

        // Modify again and save another state.
        document.write("More content\n");
        history.addMemento(document.createMemento());

        // Restore document to the second saved state (index 1).
        // Syntax: Index 0 = first memento, Index 1 = second memento.
        document.restoreFromMemento(history.getMemento(1));

        // Display result after restoration.
        System.out.println(document.getContent());
    }
}
