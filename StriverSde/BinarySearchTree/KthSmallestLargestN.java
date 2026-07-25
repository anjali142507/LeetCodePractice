package BinarySearchTree;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestLargestN {
    static class Node{
        int data;
        Node left ;
        Node right;
        Node(int data ){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public void inorder(Node root , List<Integer> values){
        if(root == null)return;
        inorder(root.left, values);
        values.add(root.data);
        inorder(root.right , values);
    }
public List<Integer>kSmallLarge(Node root, int k){
    // List to store the node values
        List<Integer> values = new ArrayList<>();
        inorder(root , values);

        int kth_Smallest = values.get(k-1);
        int kth_Largest = values.get(values.size() - k);

        List<Integer> res = new ArrayList<>();
        res.add(kth_Smallest);
        res.add(kth_Largest);

        return res;
}
    public static void main(String[] args) {
        Node root = new Node(3);
        root.left = new Node(1);
        root.left.right = new Node(2);
        root.right = new Node(4);

        KthSmallestLargestN sl = new KthSmallestLargestN();
        int k = 1;
        List<Integer> res = sl.kSmallLarge(root , k);
        System.out.println(res);
    }
}
