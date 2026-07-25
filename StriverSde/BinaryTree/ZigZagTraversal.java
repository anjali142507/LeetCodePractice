package BinaryTree;

import java.util.*;

public class ZigZagTraversal {
    static class Node{
        int data ;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public List<List<Integer>> zigzagLevelOrder(Node root){
        List<List<Integer>> res = new ArrayList<>();

        if(root == null)return res;
        Queue<Node>q = new LinkedList<>();
        q.add(root);

        boolean leftToright = true;

        while(!q.isEmpty()){
            int size = q.size();

            Integer[] level = new Integer[size];

            for(int i = 0; i < size; i++){
                Node node = q.remove();
                int idx = 0;
                if(leftToright){
                    idx = i;
                }else{
                    idx = size -1-i;
                }
                level[idx] = node.data;

                if(node.left != null)q.add(node.left);
                if(node.right != null)q.add(node.right);
            }
            leftToright = !leftToright;
            res.add(Arrays.asList(level));
        }
        return res;
    }
    public static void main(String[] args) {
        // Create binary tree:
        //        1
        //      /   \
        //     2     3
        //    / \     \
        //   4   5     6
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        // Create solution object
        ZigZagTraversal tree = new ZigZagTraversal();

        // Get zigzag traversal
        List<List<Integer>> ans = tree.zigzagLevelOrder(root);

        // Print result
        System.out.println(ans);
    }
}