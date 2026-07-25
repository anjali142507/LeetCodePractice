package BinarySearchTree;

public class ConstructTreePre {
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
    int idx = 0;
    public Node bstFromPreOrder(int[] preorder){
        return build(preorder, Integer.MAX_VALUE);
    }
    private Node build(int[] preorder, int bound){
        if(idx == preorder.length || preorder[idx] > bound)
            return null;

        Node root = new Node(preorder[idx++]);
        root.left = build(preorder , root.data);
        root.right = build(preorder , bound);
        return root;
    }
    static void inorder(Node root) {
        if (root == null)
            return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
         ConstructTreePre tree = new ConstructTreePre();
        int[] preorder = {8, 5, 1, 7, 10, 12};

        Node root = tree.bstFromPreOrder(preorder);

        System.out.print("Inorder Traversal: ");
        inorder(root);
    }
}