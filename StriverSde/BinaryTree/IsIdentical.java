package BinaryTree;

public class IsIdentical {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public boolean isIdentical(Node root1, Node root2){
        // Case 1: If both nodes are NULL, they are identical
        if(root1 == null && root2 == null)
            return true;
        // Case 2: If only one of the nodes is NULL, they are not identical
        if(root1 == null || root2 == null)
            return false;
        return (root1.data == root2.data) &&
                isIdentical(root1.left , root2.left) &&
                isIdentical(root1.right, root2.right);
    }
    public static void main(String[] args) {
        // Creating the first binary tree (Node1)
        Node root1 = new Node(1);
        root1.left = new Node(2);
        root1.right = new Node(3);
        root1.left.left = new Node(4);

        // Creating the second binary tree (Node2)
        Node root2 = new Node(1);
        root2.left = new Node(2);
        root2.right = new Node(3);
        root2.left.left = new Node(4);

        IsIdentical tree = new IsIdentical();
        System.out.println(tree.isIdentical(root1,root2));
    }
}
