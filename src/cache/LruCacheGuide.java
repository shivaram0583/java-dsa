package cache;

import java.util.HashMap;
import java.util.Map;

/**
 * LRU cache with hash map and doubly linked list.
 */
public class LruCacheGuide {

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public static class LruCache {
        private final int capacity;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(-1, -1);
        private final Node tail = new Node(-1, -1);

        public LruCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null) {
                return -1;
            }
            moveToFront(node);
            return node.value;
        }

        public void put(int key, int value) {
            Node node = map.get(key);
            if (node != null) {
                node.value = value;
                moveToFront(node);
                return;
            }

            if (map.size() == capacity) {
                Node leastRecent = tail.prev;
                removeNode(leastRecent);
                map.remove(leastRecent.key);
            }

            Node fresh = new Node(key, value);
            addAfterHead(fresh);
            map.put(key, fresh);
        }

        private void moveToFront(Node node) {
            removeNode(node);
            addAfterHead(node);
        }

        private void addAfterHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }

        private void removeNode(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }

    public static void main(String[] args) {
        LruCache cache = new LruCache(2);
        cache.put(1, 100);
        cache.put(2, 200);
        System.out.println("Get 1: " + cache.get(1));
        cache.put(3, 300);
        System.out.println("Get 2 after eviction: " + cache.get(2));
        cache.put(4, 400);
        System.out.println("Get 1 after eviction: " + cache.get(1));
        System.out.println("Get 3: " + cache.get(3));
        System.out.println("Get 4: " + cache.get(4));
    }
}