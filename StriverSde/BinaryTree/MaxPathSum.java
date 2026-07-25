package BinaryTree;

public class MaxPathSum {
    int maxSum = Integer.MIN_VALUE;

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

    public int maxPathSum(Node root) {
        dfs(root);
        return maxSum;
    }

    private int dfs(Node root) {
        if (root == null) return 0;

        int left = Math.max(0, dfs(root.left));
        int right = Math.max(0, dfs(root.right));

        maxSum = Math.max(maxSum, left + right + root.data);
        return Math.max(left, right) + root.data;
    }

    public static void main(String[] args) {
        // Creating test tree
        Node root = new Node(-10);
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);

        MaxPathSum max = new MaxPathSum();
        System.out.println(
                        max.maxPathSum(root));
    }
}
