package LinkedList;

public class DeleteNthNodeLLN {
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
    public static Node deleteNode(Node head, int n){
        if (head == null) {
            return null;
        }
           Node temp = head;
           int count = 0;
        // Count the number of nodes in the linked list
           while(temp != null){
               count++;
               temp = temp.next;
           }
        // If N equals the total number of nodes, delete the head
//           if(count == n){
//               Node deleteNode = head;
//               head = head.next;
//               deleteNode = null;
//               return head;
//           }

          if(count == n){
              Node newHead = head.next;
              head = null;
              return newHead;
          }
        // Calculate the position of the node to delete (res)
          int res = count - n;
           temp = head;

        // Traverse to the node just before the one to delete
           while(temp != null){
               res--;
               if(res == 0){
                   break;
               }
               temp = temp.next;
           }
        // Delete the Nth node from the end
           Node deleteNode = temp.next;
           temp.next = temp.next.next;
           deleteNode = null;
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


