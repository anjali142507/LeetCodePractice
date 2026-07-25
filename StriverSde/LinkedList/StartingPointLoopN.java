package LinkedList;

import java.util.HashMap;

public class StartingPointLoopN {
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
    public static Node detectLoop(Node head){
        Node temp = head;
        HashMap<Node , Integer> map = new HashMap<>();
        while(temp != null){
            // Check if temp has been encountered again
            if(map.containsKey(temp)){
                // A loop is detected, hence return temp
                return temp;
            }
            map.put(temp , 1);
            temp = temp.next;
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
 /*
 1 → 2 → 15 → 4 → 13 → 6 → 7 → 8 → 9
                         ↑        |
                         |________|
  */
        Node loopStart = detectLoop(head1);
        if(loopStart != null){
            System.out.println(loopStart.data);
        }else{
            System.out.println("No Loop detected");
        }
    }
}
