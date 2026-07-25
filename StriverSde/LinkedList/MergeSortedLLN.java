package LinkedList;

import java.util.ArrayList;
import java.util.Collections;

public class MergeSortedLLN {
    static class Node{
        int data;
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
    // Function to convert an array to a linked list
    public static Node arrToLinkedList(ArrayList<Integer>list){
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;
        // Iterate through the array and create nodes with array elements
        for(int i = 0;i < list.size(); i++){
            // Create a new node with the array element
            temp.next = new Node(list.get(i));
            temp = temp.next;
        }
        // Return the linked list starting from the next of the dummy node
        return dummyNode.next;
    }
    // Function to merge two sorted linked lists
    public static Node mergeSortedList(Node l1, Node l2){
        ArrayList<Integer> list = new ArrayList<>();
        Node temp1 = l1;
        Node temp2 = l2;
        // Storing elements of both lists into an array
        // Add elements from list1 to the array
        while(temp1 != null){
            list.add(temp1.data);
            temp1 = temp1.next;
        }
        // Add elements from list2 to the array
        while(temp2 != null){
            list.add(temp2.data);
            temp2 = temp2.next;
        }
        // Sorting the array in ascending order
        Collections.sort(list);

        // Converting the sorted array back to a linked list
        Node head = arrToLinkedList(list);
        // Return the head of the merged sorted linked list
        return head;
    }
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(5);
        l1.next.next.next = new Node(8);
        l1.next.next.next.next = new Node(10);

        Node l2 = new Node(1);
        l2.next = new Node(3);
        l2.next.next = new Node(3);
        l2.next.next.next = new Node(6);
        l2.next.next.next.next = new Node(7);
        l2.next.next.next.next.next = new Node(11);

        Node mergeList = mergeSortedList(l1, l2);
        printList(mergeList);
    }
}
