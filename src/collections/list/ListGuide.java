package collections.list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

/**
 * Covers the List interface and major built-in implementations.
 */
public class ListGuide {

    public static void main(String[] args) {
        List<String> arrayList = new ArrayList<>();
        arrayList.add("ArrayList");
        arrayList.add("supports");
        arrayList.add("fast index access");
        System.out.println("ArrayList: " + arrayList);

        List<String> linkedList = new LinkedList<>();
        linkedList.add("LinkedList");
        linkedList.add("supports");
        linkedList.add("deque behavior");
        System.out.println("LinkedList: " + linkedList);

        Vector<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);
        System.out.println("Vector: " + vector);

        ListIterator<String> iterator = arrayList.listIterator();
        System.out.print("ListIterator traversal: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }
}