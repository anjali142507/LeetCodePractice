package LinkedList;

public class FindIntersectionO2 {
    static class Node{
        int data ;
        Node next;
        Node(int data , Node next){
            this.data = data;
            this.next = next;
        }
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node insertNode(Node head , int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return head;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }
    public static void printList(Node head){
        while(head != null){
            System.out.print(head.data);
            if(head.next != null) System.out.print("->");
            head = head.next;
        }
        System.out.println();
    }
    public static Node findIntersection(Node head1 , Node head2){
        Node d1 = head1;
        Node d2 = head2;

        while(d1 != d2){
            if(d1 != null) d1 = d1.next;
            else d1 = head2;

            if(d2 != null) d2 = d2.next;
            else d2 = head1;
        }
        return d1;
    }
    public static void main(String args[]){
        Node head = null;
        head = insertNode(head , 1);
        head = insertNode(head , 3);
        head = insertNode(head , 1);
        head = insertNode(head , 2);
        head = insertNode(head , 4);

        Node head1 = head;
        head = head.next.next.next;

        Node headSec = null;
        headSec = insertNode(headSec, 3);
        Node head2 = headSec;

        headSec.next = head;

        Node ans = findIntersection(head1, head2);
        if(ans == null) System.out.println("No intersection");
        else System.out.println("intersection point " + ans.data);
    }

}
