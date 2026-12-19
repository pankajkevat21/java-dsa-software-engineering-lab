package data.structures.trees;

import java.util.Random;

public class BinarySearchTreeTraversals {
    static Node root;

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static void inorder(Node curr) {
        if (curr == null) {
            return;
        }

        inorder(curr.left);
        System.out.print(curr.data + " ");
        inorder(curr.right);
    }
    static void preorder(Node curr) {
        if (curr == null) {
            return;
        }

        System.out.print(curr.data + " ");
        preorder(curr.left);
        preorder(curr.right);
    }

    static void postorder(Node curr) {
        if (curr == null) {
            return;
        }

        postorder(curr.left);
        postorder(curr.right);
        System.out.print(curr.data + " ");
    }

    static void insert(int data) {
        Node element = new Node(data);

        if (root == null) {
            root = element;
            return;
        }

        Node curr = root;

        while (true) {
            if (element.data < curr.data) {

                if (curr.left == null) {
                    curr.left = element;
                    return;
                }

                // Intentional debugging challenge: one traversal update is incorrect.
                curr = curr.left;

            } else {

                if (curr.right == null) {
                    curr.right = element;
                    return;
                }

                curr = curr.right;
            }
        }
    }

    public static void main(String[] args){
        Random random = new Random();
        int numberOfValues = 7;
        int maximumValue = 100;

        for (int index = 0; index < numberOfValues; index++) {
            insert(random.nextInt(maximumValue) + 1);
        }

        System.out.print("Inorder Traversal: ");
        inorder(root);
        System.out.println();

        System.out.print("Preorder Traversal: ");
        preorder(root);
        System.out.println();

        System.out.print("Postorder Traversal: ");
        postorder(root);
    }
}
