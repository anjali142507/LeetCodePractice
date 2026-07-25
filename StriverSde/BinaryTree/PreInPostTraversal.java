package BinaryTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreInPostTraversal {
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
    // Pair class
    static class Pair {
        Node node;
        int state;

        Pair(Node node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public List<List<Integer>>preInPost(Node root ){
        // Lists to store traversals
        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();
        // If the tree is empty, return empty traversals
        if(root == null){
            return new ArrayList<>();
        }
        // Stack to maintain nodes and their traversal state
        Stack<Pair>st = new Stack<>();
        // Start with the root node state 1 (preorder)
        st.push(new Pair(root, 1));

        while(!st.isEmpty()){
            Pair it = st.pop();
            // Preorder
            if(it.state == 1){
                pre.add(it.node.data);
                // Move to state 2 (inorder) for this node
                it.state = 2;
                // Push the updated state back onto the stack
                st.push(it);
                // Push left child onto the stack for processing
                if(it.node.left != null){
                    st.push(new Pair(it.node.left , 1));
                }
            }
            //Inorder
            else if(it.state ==2){
                // Store the node's data  in the inorder traversal
                in.add(it.node.data);
                // Move to state 3 (postorder) for this node
                it.state = 3;
                // Push the updated state back onto the stack
                st.push(it);
                // Push right child onto the stack for processing
                if(it.node.right != null){
                    st.push(new Pair(it.node.right , 1));
                }
            }
            //PostOrder
            else{
                // Store the node's data in the postorder traversal
                post.add(it.node.data);
            }
        }
        // Returning the traversals
        List<List<Integer>> result = new ArrayList<>();
        result.add(pre);
        result.add(in);
        result.add(post);
        return result;
    }
    public void printList(List<Integer> list){
        for(int num: list){
            System.out.print( num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
      Node root = new Node(1);
      root.left = new Node(2);
      root.right = new Node(3);
      root.left.left = new Node(4);
      root.left.right = new Node (5);
        PreInPostTraversal obj = new PreInPostTraversal();
        List<List<Integer>> res = obj.preInPost(root);
        obj.printList(res.get(0));
        obj.printList(res.get(1));
        obj.printList(res.get(2));
    }
}
