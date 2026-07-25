package BinaryTree;

import java.util.*;

public class TopView {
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
    public List<Integer> topView(Node root){
        List<Integer>ans = new ArrayList<>();
        if(root == null)return ans;
        Map<Integer, Integer>map = new TreeMap<>();
        Queue<Pair> q =  new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()){
            Pair curr = q.remove();
            Node node = curr.node;
            int line = curr.hd;

            // store only first node of each vertical line
//            if (!map.containsKey(line)) {
//                map.put(line, node.data);
//            }
            map.putIfAbsent(line, node.data);

            if(node.left != null){
                q.add(new Pair(node.left , line -1));
            }
            if(node.right != null){
                q.add(new Pair(node.right, line + 1));
            }
        }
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
        TopView t = new TopView();
        List<Integer>tw = t.topView(root);

        for(int node: tw){
            System.out.print(node + " ");
        }
    }
}
