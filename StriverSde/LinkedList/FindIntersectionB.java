package LinkedList;
//Time Complexity: O(n+m)
import java.util.HashSet;

public class FindIntersectionB {
    static class Node{
        int data;
        Node next;
        Node(int data , Node next){
            this.data = data;
            this.next = next;
        }
        Node(int data ){
            this.data = data;
            this.next = null;
        }
    }
    public static Node insertNode(Node head, int data){
        Node newNode = new Node(data);
        if(head == null ){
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
    public static Node findIntersection(Node head1 , Node head2){
        HashSet<Node> st = new HashSet<>();
        while(head1 != null){
            st.add(head1);
            head1 = head1.next;
        }
        while(head2 != null){
            if(st.contains(head2)){
                return head2;
            }
            head2 = head2.next;
        }
        return null;
    }
    public static void printList(Node head){
        while(head != null){
            System.out.print(head.data);
            if(head.next != null) System.out.print("->");
            head = head.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node head = null;
        head = insertNode(head, 1);
        head = insertNode(head, 3);
        head = insertNode(head, 1);
        head = insertNode(head, 2);
        head = insertNode(head,4); //1-3-1-2-4
        Node head1 = head;
        head = head.next.next.next; //set intersection point --2 -4
        Node headSec = null;
        headSec = insertNode(headSec , 3); //3
        Node head2 = headSec;
        headSec.next = head;// 3-2-4  here 2-4 are the part of first linked list which have same memory location

        Node ans = findIntersection(head1, head2);
        if(ans == null)
            System.out.println("No intersection");
        else
            System.out.println("intersection point  "+ans.data);
    }
}
