package trees.trie;

import java.util.HashMap;
import java.util.Map;

/**
 * Basic trie for insert, search, and prefix search.
 */
public class TrieGuide {

    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean endOfWord;
    }

    public static class Trie {
        private final TrieNode root = new TrieNode();

        public void insert(String word) {
            TrieNode current = root;
            for (char ch : word.toCharArray()) {
                current = current.children.computeIfAbsent(ch, ignored -> new TrieNode());
            }
            current.endOfWord = true;
        }

        public boolean search(String word) {
            TrieNode node = findNode(word);
            return node != null && node.endOfWord;
        }

        public boolean startsWith(String prefix) {
            return findNode(prefix) != null;
        }

        private TrieNode findNode(String text) {
            TrieNode current = root;
            for (char ch : text.toCharArray()) {
                current = current.children.get(ch);
                if (current == null) {
                    return null;
                }
            }
            return current;
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("cat");
        trie.insert("car");
        trie.insert("care");
        System.out.println("Search cat: " + trie.search("cat"));
        System.out.println("Search can: " + trie.search("can"));
        System.out.println("Starts with ca: " + trie.startsWith("ca"));
    }
}