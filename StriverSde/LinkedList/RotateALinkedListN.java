package LinkedList;

public class RotateALinkedListN {
   static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
        //utility function to insert node at the end of the list
       public static Node insertNode(Node head, int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return head;
            }
            Node temp = head;
            while (temp.next != null) temp = temp.next;

            temp.next = newNode;
            return head;
        }
   public  static void printList(Node head) {
        while (head.next != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }
        System.out.println(head.data);

    }
    public static Node rotateRight(Node head , int k){
               if(head == null || head.next == null){
                   return head;
               }
               for(int i = 0;i < k ; i++ ){
                   Node temp = head;
                   while(temp.next.next !=   null){
                       temp = temp.next;
                   }
                   Node end  = temp.next;
                   temp.next = null;
                   end.next = head;
                   head = end;
               }
               return head;
        }
    public static void main(String args[]) {
        Node head = null;
        //inserting Node
        head = insertNode(head, 1);
        head = insertNode(head, 2);
        head = insertNode(head, 3);
        head = insertNode(head, 4);
        head = insertNode(head, 5);
        printList(head);
        int k = 2;
        Node newHead = rotateRight(head, k);
        printList(newHead); //list after rotating nodes
    }
}
