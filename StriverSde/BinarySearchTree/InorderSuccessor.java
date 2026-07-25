package BinarySearchTree;

public class InorderSuccessor {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public Node inorderSuccessor(Node root, Node p) {
        Node successor = null;

        while (root != null) {
            if (p.data >= root.data) {
                root = root.right;
            } else {
                successor = root;
                root = root.left;
            }
        }
        return successor;
    }

    // 🔹 MAIN METHOD
    public static void main(String[] args) {

        InorderSuccessor tree = new InorderSuccessor();

        /*
              20
             /  \
           10    30
          /  \
         5   15
        */

        Node root = new Node(20);
        root.left = new Node(10);
        root.right = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(15);

        Node p = root.left; // Node with value 10

        Node successor = tree.inorderSuccessor(root, p);
        System.out.println(successor.data);
    }
}
