package trees.binarytree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Demonstrates binary tree construction and major traversals.
 */
public class BinaryTreeGuide {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public static void preorder(Node node, List<Integer> visit) {
        if (node == null) {
            return;
        }
        visit.add(node.value);
        preorder(node.left, visit);
        preorder(node.right, visit);
    }

    public static void inorder(Node node, List<Integer> visit) {
        if (node == null) {
            return;
        }
        inorder(node.left, visit);
        visit.add(node.value);
        inorder(node.right, visit);
    }

    public static void postorder(Node node, List<Integer> visit) {
        if (node == null) {
            return;
        }
        postorder(node.left, visit);
        postorder(node.right, visit);
        visit.add(node.value);
    }

    public static List<Integer> levelOrder(Node root) {
        List<Integer> values = new ArrayList<>();
        if (root == null) {
            return values;
        }

        Deque<Node> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            values.add(current.value);
            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        return values;
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(3);
        root.left.right = new Node(7);
        root.right.right = new Node(20);

        List<Integer> preorder = new ArrayList<>();
        List<Integer> inorder = new ArrayList<>();
        List<Integer> postorder = new ArrayList<>();

        preorder(root, preorder);
        inorder(root, inorder);
        postorder(root, postorder);

        System.out.println("Preorder:   " + preorder);
        System.out.println("Inorder:    " + inorder);
        System.out.println("Postorder:  " + postorder);
        System.out.println("Levelorder: " + levelOrder(root));
    }
}