package LinkedList;

public class StartingPointLoopO {
    static class Node {
        int data;
        Node next;

        Node(int data1, Node next1) {
            data = data1;
            next = next1;
        }

        Node(int data1) {
            data = data1;
            next = null;
        }
    }

    public static Node detectLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // If slow and fast meet, a loop is detected
            if (fast == slow) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                    // When slow and fast meet again,
                    // it's the first node of the loop
                }
                // Return the first node of the loop
                return slow;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Node head1 = new Node(1);
        Node head2 = new Node(2);
        Node head3 = new Node(15);
        Node head4 = new Node(4);
        Node head5 = new Node(13);
        Node head6 = new Node(6);
        Node head7 = new Node(7);
        Node head8 = new Node(8);
        Node head9 = new Node(9);

        head1.next = head2;
        head2.next = head3;
        head3.next = head4;
        head4.next = head5;
        head5.next = head6;
        head6.next = head7;
        head7.next = head8;
        head8.next = head9;
        head9.next = head3;

        Node loopStart = detectLoop(head1);
        if (loopStart != null) {
            System.out.println(loopStart.data);
        } else {
            System.out.println("No Loop detected");
        }
    }
}


