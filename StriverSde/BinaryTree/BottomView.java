package BinaryTree;

import java.util.*;

public class BottomView {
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

    static class Pair {
        Node node;
        int hd;

        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public List<Integer> bottomView(Node root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        // Map to store the bottom view nodes
        // based on their vertical positions
        Map<Integer, Integer> map = new TreeMap<>();
        // Queue for BFS traversal, each
        // element is a pair containing node
        // and its vertical position
        Queue<Pair> q = new LinkedList<>();
        // Push the root node with its vertical
        // position (0) into the queue
        q.add(new Pair(root, 0));
        // BFS traversal
        while (!q.isEmpty()) {
            // Retrieve the node and its vertical
            // position from the front of the queue

            Pair curr = q.remove();
            Node node = curr.node;
            int line = curr.hd;

            // Update the map with the node's data
            // for the current vertical position
            map.put(line, node.data);

            if (node.left != null) {
                // Push the left child with a decreased
                // vertical position into the queue
                q.add(new Pair(node.left, line - 1));
            }
            if (node.right != null) {
                //push the right child with a increased
                //vertical position into the queue
                q.add(new Pair(node.right, line + 1));
            }
        }
        // Transfer values from the
        // map to the result list
        ans.addAll(map.values());
        return ans;

    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(10);
        root.left.left.right = new Node(5);
        root.left.left.right.right = new Node(6);
        root.right = new Node(3);
        root.right.right = new Node(11);
        root.right.left = new Node(9);
        BottomView b = new BottomView();
        List<Integer>bw = b.bottomView(root);

        for(int node: bw){
            System.out.print(node + " ");
        }
    }
}
