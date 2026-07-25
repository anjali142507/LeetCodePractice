package BinarySearchTree;

public class LCAOfTwoNodes {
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
    public Node lowestCommonAncestor(Node root , Node p , Node q){
        if(root == null) return null;
        int curr = root.data;
        //If both of them lie on the right  subtree
        if(curr< p.data && curr < q.data){
            return lowestCommonAncestor(root.right,p,q);
        }
        //If both of them lie on the left  subtree
        if(curr>p.data && curr > q.data){
            return lowestCommonAncestor(root.left,p,q);
        }
        return root;
    }
    public static void main(String[] args) {

        LCAOfTwoNodes tree = new LCAOfTwoNodes();

        Node root = new Node(6);
        root.left = new Node(2);
        root.right = new Node(8);
        root.left.left = new Node(0);
        root.left.right = new Node(4);
        root.left.right.left = new Node(3);
        root.left.right.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(9);

        // Nodes for which LCA is required
        Node p = root.left;          // Node 2
        Node q = root.right;         // Node 8

        Node lca = tree.lowestCommonAncestor(root, p, q);

        System.out.println("LCA of " + p.data + " and " + q.data + " is: " + lca.data);
    }
}