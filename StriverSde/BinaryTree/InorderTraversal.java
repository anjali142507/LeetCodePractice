package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class InorderTraversal {
    static class Node{
        int data;
        Node left ;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right=  null;
        }
    }
    //recursive
    public static void recursiveInorder(Node root, List<Integer> arr){
        if(root == null){
            return;
        }
        recursiveInorder(root.left, arr);
        System.out.println(root.data);
        recursiveInorder(root.right, arr);
    }
    // Function to initiate inorder traversal and return the resulting list
   public List<Integer>inorder(Node root){
        List<Integer>arr = new ArrayList<>();
        recursiveInorder(root, arr);
        return arr;
   }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        InorderTraversal tree = new InorderTraversal();
        List<Integer>res = tree.inorder(root);
    }
}
