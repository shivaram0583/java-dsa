package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * Dedicated guide for the root Collection interface.
 */
public class CollectionInterfaceGuide {

    public static void main(String[] args) {
        Collection<String> topics = new ArrayList<>();

        // Add elements through the Collection interface.
        topics.add("arrays");
        topics.add("linked list");
        topics.add("heap");
        System.out.println("Collection after add: " + topics);

        // Search and remove using interface-level methods.
        System.out.println("Contains heap: " + topics.contains("heap"));
        topics.remove("linked list");
        System.out.println("After remove: " + topics);

        // Update usually happens through a more specific subtype like List.
        System.out.println("Collection size: " + topics.size());

        // Iterate using the common Iterator contract.
        Iterator<String> iterator = topics.iterator();
        System.out.print("Iterator output: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // Print through toString, which many collections implement usefully.
        topics.clear();
        System.out.println("After clear: " + topics);
    }
}