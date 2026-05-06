package linkedlist.doubly;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates a custom doubly linked list and its bidirectional nature.
 */
public class DoublyLinkedListDemo {

    private static class Node {
        private int value;
        private Node prev;
        private Node next;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;

        if (head != null) {
            head.prev = node;
        } else {
            tail = node;
        }

        head = node;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        node.prev = tail;

        if (tail != null) {
            tail.next = node;
        } else {
            head = node;
        }

        tail = node;
    }

    public int removeLast() {
        if (tail == null) {
            throw new IllegalStateException("List is empty");
        }

        int removed = tail.value;
        tail = tail.prev;

        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }

        return removed;
    }

    public boolean contains(int target) {
        Node current = head;
        while (current != null) {
            if (current.value == target) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public List<Integer> forward() {
        List<Integer> values = new ArrayList<>();
        Node current = head;
        while (current != null) {
            values.add(current.value);
            current = current.next;
        }
        return values;
    }

    public List<Integer> backward() {
        List<Integer> values = new ArrayList<>();
        Node current = tail;
        while (current != null) {
            values.add(current.value);
            current = current.prev;
        }
        return values;
    }

    public static void main(String[] args) {
        DoublyLinkedListDemo list = new DoublyLinkedListDemo();
        list.addFirst(20);
        list.addFirst(10);
        list.addLast(30);
        list.addLast(40);

        System.out.println("Forward traversal: " + list.forward());
        System.out.println("Backward traversal: " + list.backward());
        System.out.println("Contains 30: " + list.contains(30));
        System.out.println("Removed last: " + list.removeLast());
        System.out.println("After removeLast: " + list.forward());
    }
}