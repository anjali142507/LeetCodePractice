package BinarySearchTree;

public class CeilInBst {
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

    public static int ceilInBST(Node root, int key) {
        int ceil = -1;
        while (root != null) {
            if (root.data == key) {
                ceil = root.data;
                return ceil;
            }
            if (key < root.data) {
                ceil = root.data;
                root = root.left;
            } else {
                root = root.right;
            }

            /*if (key > root.data) {
                 root = root.right;
              } else {
                 ceil = root.data;
                 root = root.left;
               }*/
        }
        return ceil;
    }

    public static void main(String[] args) {
        CeilInBst fb = new CeilInBst();
        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(7);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        int key = 6;

        int ans = ceilInBST(root, key);
        System.out.println(ans);
    }
}
