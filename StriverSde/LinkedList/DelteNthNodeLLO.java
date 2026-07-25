package LinkedList;

public class DelteNthNodeLLO {
    static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node deleteNode(Node head, int n) {
        Node fastp = head;
        Node slowp = head;

        // Move the fastp pointer N nodes ahead
        for (int i = 0; i < n; i++) {
            fastp = fastp.next;
        }
        // If fastp becomes null, the Nth node from the end is the head
        if (fastp == null) return head.next;

        // Move both pointers until fastp reaches the end
        while (fastp.next != null) {
            fastp = fastp.next;
            slowp = slowp.next;
        }
        // Delete the Nth node from the end
        Node delNode = slowp.next;
        slowp.next = slowp.next.next;
//        delNode = null;
        return head;
    }
    public static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 3;
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        Node newhead = deleteNode(head, n);
        printList(newhead);
    }
}
