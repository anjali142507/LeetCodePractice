package BinaryTree;

public class DiameterOfTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
         public int diameterOfTree(Node root){
             // Initialize the variable to store the diameter of the tree
             int diameter[] = new int[1];
             diameter[0] = 0;
             // Call the height function to traverse the tree and calculate diameter
             height(root, diameter);
             // Return the calculated diameter
             return diameter[0];
         }
         public int height(Node root , int[] diameter){
             // Base case: If the node is null, return 0 indicating the height of an empty tree
             if(root == null){
                 return 0;
             }// Recursively calculate the
             // height of left and right subtrees
             int lh[] = new int[1];
             int rh[] = new int[1];

             lh[0] = height(root.left, diameter);
             rh[0] = height(root.right, diameter);

             // Update the diameter with the maximum of current diameter
             // or sum of left and right heights
             diameter[0] = Math.max(diameter[0] , lh[0] + rh[0]);
             // Return the height of the current node's subtree
             return 1 + Math.max(lh[0] , rh[0]);
         }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left =  new Node(2);
        root.right =  new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(7);
        root.right.left.left = new Node(5);
        root.right.right.right = new Node(8);
        root.right.left.left.left = new Node(6);
        root.right.right.right.right = new Node(9);

        DiameterOfTree tree = new DiameterOfTree();
        int diameter = tree.diameterOfTree(root);
        System.out.println(diameter);
    }
}
