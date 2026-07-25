package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class HeightOfBinaryTree {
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
    public int height(Node root){
        if(root == null) return 0;
        // Create a queue for
        // level order traversal
        Queue<Node> q = new LinkedList<>();
        int level = 0;
        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                Node front = q.remove();

                if(front.left != null){
                    q.add(front.left);
                }
                if(front.right != null){
                    q.add(front.right);
                }
            }
            level++;
        }
        return level;
    } public static void main(String[] args) {
        // Creating a sample binary tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);

        HeightOfBinaryTree tree = new HeightOfBinaryTree();
        int depth = tree.height(root);

        System.out.println("Maximum depth of the binary tree: " + depth);
    }
}
