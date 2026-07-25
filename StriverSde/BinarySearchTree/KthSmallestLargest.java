package BinarySearchTree;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestLargest {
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
    int count , ans;
    public void inorder(Node root , int k){
        if(root == null)return;

        inorder(root.left , k);

        count++; //increment counter
        if(count == k){ //check for kth node
            ans = root.data;
            return;
        }
        inorder(root.right, k);
    }
    public int kthSmallest(Node root , int k){
        count = 0;
        inorder(root , k);
        return ans;
    }
    public void reverseInorder(Node root , int k){
        if(root == null)return;

        reverseInorder(root.right, k);

        count ++;
        if(count == k){
            ans = root.data;
            return;
        }
        reverseInorder(root.left , k);
    }
    public int kthLargest(Node root , int k){
        count = 0;
        reverseInorder(root , k);
        return ans;
    }
    public List<Integer> kSmallLarge(Node root , int k){
        List<Integer> res = new ArrayList<>();
        res.add(kthSmallest(root , k));
        res.add(kthLargest(root , k));
        return res;
    }

    public static void main(String[] args) {
       Node root = new Node(3);
       root.left = new Node(1);
       root.left.right = new Node(2);
       root.right = new Node(4);

        KthSmallestLargest sl = new KthSmallestLargest();
        int k = 1;
        List<Integer> res = sl.kSmallLarge(root , k);
        System.out.println(res);
    }
    }
