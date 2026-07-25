package BinarySearchTree;

public class PopulateNxtPtrO {
    static class Node{
        int data;
        Node left;
        Node right;
        Node next;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
            this.next = null;
        }
    }
    public Node connect(Node root) {
        if (root == null) return null;
        Node leftMost = root;

        while (leftMost.left != null) {
            Node curr = leftMost;

            while (curr != null) {
                curr.left.next = curr.right;

                if (curr.next != null) {
                    curr.right.next = curr.next.left;
                }
                curr = curr.next;
            }
            leftMost = leftMost.left;
        }
        return root;
    }
    public static void printUsingNext(Node root) {
        Node level = root;

        while (level != null) {
            Node curr = level;
            while (curr != null) {
                System.out.print(curr.data + " -> ");
                curr = curr.next;
            }
            System.out.println("NULL");
            level = level.left;
        }
    }

    public static void main(String[] args) {
            PopulateNxtPtrO p = new PopulateNxtPtrO();

        /*
              1
            /   \
           2     3
          / \   / \
         4   5  6   7
        */

            Node root = new Node(1);
            root.left = new Node(2);
            root.right = new Node(3);
            root.left.left = new Node(4);
            root.left.right = new Node(5);
            root.right.left = new Node(6);
            root.right.right = new Node(7);

            Node temp = p.connect(root);
            printUsingNext(temp);

        }
    }








