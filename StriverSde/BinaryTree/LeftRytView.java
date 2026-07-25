package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class LeftRytView {
    static class Node{
        int data;
        Node left ;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public void leftDFS( Node root , int level , List<Integer> res){
        if(root == null)return;
        if(res.size() == level){
            res.add(root.data);
        }
        // Recurse left
        leftDFS(root.left, level+1, res);
        // Recurse right
        leftDFS(root.right, level +1 , res);
    }
    public void rytDFS(Node root , int level, List<Integer> res){
        if(root == null)return;
        if(res.size()== level){
            res.add(root.data);
        }
        // Recurse right
        rytDFS(root.right, level+ 1, res);
        // Recurse left
        rytDFS(root.left , level + 1, res);
    }
    // Wrapper for left view
     public List<Integer>leftView(Node root){
        List<Integer> res = new ArrayList<>();
        leftDFS(root, 0 , res);
        return res;
     }
    // Wrapper for right view
    public List<Integer>rightView(Node root){
        List<Integer>res = new ArrayList<>();
        rytDFS(root, 0 , res);
        return res;
    }

    public static void main(String[] args) {
        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(5);
        root.left.left = new Node(3);
        root.left.left.right = new Node(9);
        root.left.left.right.left = new Node(1);
        root.right.left = new Node(7);
        root.right.right = new Node(6);
        root.right.right.left = new Node(8);

        LeftRytView lr = new LeftRytView();
        List<Integer> left = lr.leftView(root);
        List<Integer>right = lr.rightView(root);

        // Print left view
        System.out.print("Left View: ");
        for (int val : left)
            System.out.print(val + " ");

        // Print right view
        System.out.print("\nRight View: ");
        for (int val : right)
            System.out.print(val + " ");
    }
}