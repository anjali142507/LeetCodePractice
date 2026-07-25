package BinarySearchTree;

public class SearchInBst {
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
    public Node searchBST(Node root, int val){
        while(root != null && root.data != val) {
            if (val < root.data) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(7);
        root.left.left = new Node(1);
        root.left.right = new Node(3);

        int val = 2;
        SearchInBst sb = new SearchInBst();
        Node temp = sb.searchBST(root , val);
        if(temp != null)
            System.out.println(temp.data);
        else
            System.out.println("val not found");
    }
}
