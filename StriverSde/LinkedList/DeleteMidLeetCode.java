package LinkedList;

import java.util.List;

class ListNode{
    int data;
    ListNode next;

    ListNode(int data , ListNode next){
        this.data = data;
        this.next = next;
    }
    ListNode(int data){
        this.data = data;
        this.next = null;
    }
}
public class DeleteMidLeetCode {
    public static ListNode deleteMid(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while(fast != null && fast.next != null && slow != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = slow.next;
        return head;
    }
 public static void printList(ListNode head){
        while(head != null){
            System.out.print(head.data + " ");
            if(head.next != null){
                System.out.print("->");
            }
            head = head.next;
        }
 }
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);

        ListNode newNode = deleteMid(head);
        printList(newNode);
    }
}
