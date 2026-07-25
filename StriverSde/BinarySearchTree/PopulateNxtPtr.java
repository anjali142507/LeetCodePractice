package BinarySearchTree;

import java.util.LinkedList;
import java.util.Queue;

public class PopulateNxtPtr {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public Node connect(Node root) {
        if (root == null) return null;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int size = q.size();
            Node prev = null;

            for (int i = 0; i < size; i++) {
                Node curr = q.remove();
                if (i < size - 1)
                    System.out.print(curr.data + "->");
                else
                    System.out.print(curr.data + "-> NULL");

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
            System.out.println();
        }
        return root;
    }

    public static void main(String[] args) {
        PopulateNxtPtr p = new PopulateNxtPtr();

        /*
              1
            /   \
           2     3
          / \   / \
         4   5  6   7
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        p.connect(root);
    }
}








