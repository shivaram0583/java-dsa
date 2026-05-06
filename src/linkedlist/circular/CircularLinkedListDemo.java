package linkedlist.circular;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates a circular singly linked list with a tail pointer.
 */
public class CircularLinkedListDemo {

    private static class Node {
        private int value;
        private Node next;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node tail;
    private int size;

    public void addLast(int value) {
        Node node = new Node(value);

        if (tail == null) {
            tail = node;
            tail.next = tail;
        } else {
            node.next = tail.next;
            tail.next = node;
            tail = node;
        }

        size++;
    }

    public int removeFirst() {
        if (tail == null) {
            throw new IllegalStateException("List is empty");
        }

        Node head = tail.next;
        int removed = head.value;

        if (head == tail) {
            tail = null;
        } else {
            tail.next = head.next;
        }

        size--;
        return removed;
    }

    public List<Integer> toList() {
        List<Integer> values = new ArrayList<>();
        if (tail == null) {
            return values;
        }

        Node current = tail.next;
        for (int visited = 0; visited < size; visited++) {
            values.add(current.value);
            current = current.next;
        }
        return values;
    }

    public static void main(String[] args) {
        CircularLinkedListDemo list = new CircularLinkedListDemo();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        System.out.println("Circular list view: " + list.toList());
        System.out.println("Removed first: " + list.removeFirst());
        System.out.println("After removal: " + list.toList());
    }
}