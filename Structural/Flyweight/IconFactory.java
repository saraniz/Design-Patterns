package Structural.Flyweight;

import java.util.Map;
import java.util.HashMap;

// Flyweight Factory: manages and reuses Flyweight objects.
// The factory ensures that identical flyweights are shared, reducing memory usage.
public class IconFactory {
    // Cache: stores created flyweights to avoid duplication.
    private Map<String, Icon> icons = new HashMap<>();

    // getIcon method: returns cached flyweight or creates a new one.
    public Icon getIcon(String key) {
        // Check if flyweight already exists in cache.
        if (icons.containsKey(key)) {
            return icons.get(key);  // Return cached flyweight (reuse).
        }

        // Create new flyweight based on key.
        Icon icon;
        if (key.equals("file")) {
            icon = new FileIcon("document", "document.png");
        } else {
            icon = new FileIcon("folder", "folder.png");
        }

        // Cache the newly created flyweight.
        icons.put(key, icon);
        return icon;
    }
}
