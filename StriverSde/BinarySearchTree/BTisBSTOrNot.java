package BinarySearchTree;

public class BTisBSTOrNot {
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

 public boolean isValidBST(Node root) {
     return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
 }
 private boolean isValidBST(Node root, long minVal , long maxVal){
         if(root == null)return true;
         if(root.data >= maxVal || root.data <= minVal)
             return false;
         return isValidBST(root.left, minVal, root.data) &&
                  isValidBST(root.right,root.data, maxVal);
     }


    public static void main(String[] args) {
     BTisBSTOrNot bt = new BTisBSTOrNot();
       Node root = new Node(2);
       root.left = new Node(1);
       root.right = new Node(3);
       System.out.println(bt.isValidBST(root));
    }
}
