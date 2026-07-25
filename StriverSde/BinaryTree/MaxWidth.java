package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class MaxWidth {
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
    class Pair{
        Node node;
        long idx;
        Pair(Node node, long idx){
            this.node = node;
            this.idx = idx;
        }
    }
    public int widthOfBinaryTree(Node root){
        //If the root is null , return 0
        if(root == null)return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        int maxWidth = 0;
        // BFS traversal
        while(!q.isEmpty()){

            // Get size of current level
               int size = q.size();
            // Get the minimum index at this level
               long minIdx = q.peek().idx;
            // Variables to store first and last index
               long first = 0 , last = 0;

               for(int i = 0; i < size; i++){
                   Pair curr = q.poll();
                   long idx = curr.idx  - minIdx;

                   // Update first index
                   if(i == 0) first = idx;
                   // Update last index
                   if(i == size - 1) last = idx;

                   // Push left child if exists
                   if(curr.node.left != null){
                       q.add(new Pair(curr.node.left , 2 * idx + 1));
                   }
                   // Push right child if exists
                   if(curr.node.right !=null){
                       q.add(new Pair(curr.node.right, 2 *idx + 2));
                   }
               }
                   maxWidth = Math.max(maxWidth, (int)(last - first + 1));
        }
        return maxWidth;
    }
    public static void main(String[] args) {

        // Create the tree
        Node root = new Node(1);
        root.left = new Node(3);
        root.right = new Node(2);
        root.left.left = new Node(5);
        root.left.right = new Node(3);
        root.right.right = new Node(9);

      MaxWidth mw = new MaxWidth();

        // Call the function and print result
        System.out.println("Maximum width: " +
                mw.widthOfBinaryTree(root));
    }
}