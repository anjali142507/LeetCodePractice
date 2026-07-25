package LinkedList;

import java.util.Stack;

// Node class represents a node in a linked list
class Node{
    int data;
    Node next;
    Node(int data, Node next){
        this.data = data;
        this.next = next;
    }
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class ReverseLinkedListn {
    // Function to reverse the linked list using a stack
    public static Node reverse(Node head){
    Stack<Integer> st = new Stack<>();
        Node temp = head;
        while(temp != null){
            st.push(temp.data);
            temp = temp.next;
        }
        // Reset the temporary pointer to the head of the linked list
        temp = head;
        while(temp != null){
            // Set the current node's data to the value at the top of the stack
            temp.data = st.pop();
            temp = temp.next;
        }
        return head;
    }
    public static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data  + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        printList(head);
        System.out.println();
        reverse(head);
        printList(head);
    }
}
