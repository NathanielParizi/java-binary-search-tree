import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class BinarySearchTree {
    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.key) root.left = insert(root.left, key);
        if (key > root.key) root.right = insert(root.right, key);
        return root;
    }

    static boolean contains(Node root, int key) {
        while (root != null) {
            if (key == root.key) return true;
            root = key < root.key ? root.left : root.right;
        }
        return false;
    }

    static Node delete(Node root, int key) {
        if (root == null) return null;
        if (key < root.key) {
            root.left = delete(root.left, key);
        } else if (key > root.key) {
            root.right = delete(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node successor = root.right;
            while (successor.left != null) successor = successor.left;
            root.key = successor.key;
            root.right = delete(root.right, successor.key);
        }
        return root;
    }

    static boolean isValid(Node root) {
        return withinBounds(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean withinBounds(Node node, long lower, long upper) {
        if (node == null) return true;
        return lower < node.key && node.key < upper
            && withinBounds(node.left, lower, node.key)
            && withinBounds(node.right, node.key, upper);
    }

    static List<Integer> inorder(Node root) {
        List<Integer> keys = new ArrayList<>();
        collect(root, keys);
        return keys;
    }

    private static void collect(Node node, List<Integer> keys) {
        if (node == null) return;
        collect(node.left, keys);
        keys.add(node.key);
        collect(node.right, keys);
    }

    static int kthSmallest(Node root, int k) {
        if (k < 1) throw new IllegalArgumentException("Rank starts at 1");
        Deque<Node> pending = new ArrayDeque<>();
        while (root != null || !pending.isEmpty()) {
            while (root != null) {
                pending.push(root);
                root = root.left;
            }
            Node next = pending.pop();
            if (--k == 0) return next.key;
            root = next.right;
        }
        throw new IllegalArgumentException("Rank exceeds tree size");
    }

    public static void main(String[] args) {
        Node root = null;
        for (int key : new int[] {8, 3, 10, 1, 6, 14, 4, 7, 13}) {
            root = insert(root, key);
        }
        System.out.println(contains(root, 6));
        System.out.println(kthSmallest(root, 4));
        root = delete(root, 8);
        System.out.println(inorder(root));
        System.out.println(isValid(root));
    }
}
