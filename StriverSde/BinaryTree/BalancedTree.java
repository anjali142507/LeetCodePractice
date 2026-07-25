package BinaryTree;

public class BalancedTree {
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
    public boolean isBalanced(Node root){
        // Check if the tree's height difference between subtrees is less than 2
        // If not, return false; otherwise, return true
        return dfsHeight(root) != -1;
    }
    public int dfsHeight(Node root){
        // Base case: if the current node is NULL, return 0 (height of an empty tree)
        if(root ==null)return 0;
        int leftHeight = dfsHeight(root.left);
        if(leftHeight ==-1)
            return -1;
        int rightHeight = dfsHeight(root.right);
        if(rightHeight ==-1)
            return -1;
        // Check if the difference in height between left and right subtrees is greater than 1
        // If it's greater, the tree is unbalanced, return -1 to propagate the unbalance status
        if(Math.abs(leftHeight - rightHeight) > 1)
            return -1;
        // Return the maximum height of left and right subtrees plus 1 (for the current node)
        return Math.max(leftHeight, rightHeight) + 1;
    }
    public static void main(String[] args) {
        // Creating a sample binary tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);
         BalancedTree tree = new BalancedTree();
        // Checking if the tree is balanced
        if (tree.isBalanced(root)) {
            System.out.println("The tree is balanced.");
        } else {
            System.out.println("The tree is not balanced.");
        }
    }
}
