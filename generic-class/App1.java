
import java.util.ArrayList;
import java.util.Collection;

public class App1 {

    public static void main(String[] args) {
        // Create a resizable collection of Strings using ArrayList
        Collection<String> stringCollection = new ArrayList<>();

        // Add elements to the collection
        stringCollection.add("Apple");
        stringCollection.add("Banana");
        stringCollection.add("Cherry");
        stringCollection.add("Date");

        // Print the size of the collection
        System.out.println("Total elements: " + stringCollection.size());

        // Iterate and print each element
        System.out.println("Fruits in the collection:");
        for (String fruit : stringCollection) {
            System.out.println("- " + fruit);
        }

        // Check if a specific element exists
        if (stringCollection.contains("Banana")) {
            System.out.println("Banana is in the collection.");
        }

        // Remove an element
        stringCollection.remove("Date");
        System.out.println("After removing 'Date': " + stringCollection);

        // Clear the collection
        stringCollection.clear();
        System.out.println("Collection cleared. Is empty? " + stringCollection.isEmpty());
    }
}
