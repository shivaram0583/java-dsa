package trees.narytree;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple N-ary tree and preorder traversal.
 */
public class NaryTreeGuide {

    static class Node {
        String value;
        List<Node> children = new ArrayList<>();

        Node(String value) {
            this.value = value;
        }
    }

    public static void preorder(Node node, List<String> visit) {
        if (node == null) {
            return;
        }
        visit.add(node.value);
        for (Node child : node.children) {
            preorder(child, visit);
        }
    }

    public static void main(String[] args) {
        Node root = new Node("CEO");
        Node engineering = new Node("Engineering");
        Node sales = new Node("Sales");
        Node hr = new Node("HR");
        root.children.add(engineering);
        root.children.add(sales);
        root.children.add(hr);
        engineering.children.add(new Node("Backend"));
        engineering.children.add(new Node("Frontend"));

        List<String> visit = new ArrayList<>();
        preorder(root, visit);
        System.out.println("N-ary preorder: " + visit);
    }
}