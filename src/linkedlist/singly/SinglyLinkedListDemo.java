package linkedlist.singly;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom singly linked list implementation with beginner-friendly operations.
 */
public class SinglyLinkedListDemo {

    /**
     * Node stores one value and a reference to the next node.
     */
    private static class Node {
        private int value;
        private Node next;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void addFirst(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;

        if (tail == null) {
            tail = newNode;
        }

        size++;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    public int removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        int removed = head.value;
        head = head.next;
        size--;

        if (head == null) {
            tail = null;
        }

        return removed;
    }

    public boolean removeValue(int target) {
        if (head == null) {
            return false;
        }

        if (head.value == target) {
            removeFirst();
            return true;
        }

        Node previous = head;
        Node current = head.next;

        while (current != null) {
            if (current.value == target) {
                previous.next = current.next;

                if (current == tail) {
                    tail = previous;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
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

    public void set(int index, int newValue) {
        Node current = nodeAt(index);
        current.value = newValue;
    }

    public int get(int index) {
        return nodeAt(index).value;
    }

    public int size() {
        return size;
    }

    public List<Integer> toList() {
        List<Integer> values = new ArrayList<>();
        Node current = head;
        while (current != null) {
            values.add(current.value);
            current = current.next;
        }
        return values;
    }

    private Node nodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        Node current = head;
        for (int step = 0; step < index; step++) {
            current = current.next;
        }
        return current;
    }

    public void printList() {
        System.out.println(toList());
    }

    public static void main(String[] args) {
        SinglyLinkedListDemo list = new SinglyLinkedListDemo();

        // Add values at both ends.
        list.addFirst(20);
        list.addFirst(10);
        list.addLast(30);
        list.addLast(40);
        System.out.print("After addFirst/addLast: ");
        list.printList();

        // Access and update by index through traversal.
        System.out.println("Value at index 2: " + list.get(2));
        list.set(2, 35);
        System.out.print("After update: ");
        list.printList();

        // Search and remove a value.
        System.out.println("Contains 35: " + list.contains(35));
        list.removeValue(35);
        System.out.print("After removeValue(35): ");
        list.printList();

        // Remove from the front.
        System.out.println("Removed first value: " + list.removeFirst());
        System.out.print("Final list: ");
        list.printList();
    }
}