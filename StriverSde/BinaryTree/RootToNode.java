package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class RootToNode {
    static class Node{
        int data;
        Node left;
        Node right ;
        Node(int data ){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public boolean getPth(Node root , List<Integer>arr, int x){
        //Base case
        if(root == null)return false;
        //Add current node to path
        arr.add(root.data);
        // If current node is the target
        if(root.data == x) return true;
        // Recurse into left and right children
        if(getPth(root.left,arr,x) || getPth(root.right, arr, x)) return true;
        // Backtrack if not found
        arr.remove(arr.size()-1);
        return false;
    }
    public List<Integer> returnPath(Node root , int x){
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        getPth(root , ans , x);
        return ans;
    }
        public static void main(String[] args) {
            Node root = new Node(3);
            root.left = new Node(5);
            root.right = new Node(1);
            root.left.left = new Node(6);
            root.left.right = new Node(2);
            root.right.left = new Node(0);
            root.right.right = new Node(8);
            root.left.right.left = new Node(7);
            root.left.right.right = new Node(4);

           RootToNode r = new RootToNode();

            // Target node value
            int target = 7;

            // Get path from root to target
            List<Integer> path =r.returnPath(root, target);

            // Print the path
            System.out.print("Path from root to node " + target + ": ");
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i));
                if (i < path.size() - 1)
                    System.out.print(" -> ");
            }
        }
    }