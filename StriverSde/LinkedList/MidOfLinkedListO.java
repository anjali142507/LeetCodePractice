package LinkedList;

public class MidOfLinkedListO {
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
    static Node findMiddle(Node head){
        Node slow = head;
        Node fast = head;
        // Traverse the linked list using
        // the Tortoise and Hare algorithm.
        while(fast != null && fast.next != null && slow != null){
            // Move slow one step.
            slow = slow.next;
            // Move fast two steps.
            fast = fast.next.next;
        }
        return slow;
    }
   static void printList(Node head){
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data);
            if(temp.next != null) {
                System.out.print(",");
            }
                temp = temp.next;
        }
   }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        Node midNode = findMiddle(head);
//        printList(midNode);
        System.out.println(midNode.data);
    }
}
