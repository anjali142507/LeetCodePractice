package BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrder {
    static class Node{
        int data ;
        Node left ;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public List<List<Integer>>levelOrder(Node root){
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }
        Queue<Node>q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> level = new ArrayList<>();

            for(int  i = 0; i < size; i++){
                Node temp = q.remove();
                level.add(temp.data);

                if(temp.left != null){
                    q.add(temp.left);
                }
                if(temp.right != null){
                    q.add(temp.right);
                }
            }
            ans.add(level);
        }
        return ans;
    }

    public static void main(String[] args) {
       Node root = new Node(3);
       root.left = new Node(9);
       root.right = new Node(20);
       root.right.left = new Node(15);
       root.right.right = new Node(7);
       LevelOrder le = new LevelOrder();
       List<List<Integer>> res = le.levelOrder(root);

       for(List<Integer> level : res){
           System.out.println(level);
       }
    }
}
