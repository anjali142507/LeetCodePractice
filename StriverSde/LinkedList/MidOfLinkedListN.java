package LinkedList;

public class MidOfLinkedListN {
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

    // Function to find the middle node of a linked list
    public static Node findMiddle(Node head) {
        // If the list is empty or has only one element, return the head as it's the middle.
        if (head == null || head.next == null) {
            return head;
        }
        Node temp = head;
        int count = 0;
        // Count the number of nodes in the linked list.
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        // Calculate the position of the middle node.
        int mid = (count / 2) + 1;
        temp = head;

        while (temp != null) {
            mid = mid - 1;
            // Check if the middle position is reached.
            if (mid == 0) {
                // break out of the loop to return temp
                break;
            }
            temp = temp.next;
        }
        return temp;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        Node middleNode = findMiddle(head);
        System.out.println(middleNode.data);
    }
}
