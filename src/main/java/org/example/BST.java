package org.example;

public class BST {
    Node root;

    public BST() {
        root = null;
    }

    // Insertion operation
    void insert(int key) {
        root = insertRec(root, key);
    }

    Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);

        return root;
    }

    // Inorder Traversal (prints elements in ascending order)
    void inorder() {
        inorderRec(root);
    }

    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }

    // Search operation
    boolean search(int key) {
        return searchRec(root, key);
    }

    boolean searchRec(Node root, int key) {
        if (root == null || root.key == key)
            return root != null;

        if (key < root.key)
            return searchRec(root.left, key);
        else
            return searchRec(root.right, key);
    }
    public int getHeight() {
        return calculateHeightRecursive(root);
    }

    private int calculateHeightRecursive(Node node) {
        // Base case: if the node is null, its height is -1
        if (node == null) {
            return -1;
        }

        // Recursively calculate the height of the left and right subtrees
        int leftHeight = calculateHeightRecursive(node.left);
        int rightHeight = calculateHeightRecursive(node.right);

        // The height of the current node is 1 + the maximum of its subtree heights
        return 1 + Math.max(leftHeight, rightHeight);
    }

}
