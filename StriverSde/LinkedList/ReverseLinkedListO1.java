package LinkedList;
//Reverse Links in place (Iterative)
    class Nodee{
        int data;
        Nodee next;

        Nodee(int data, Nodee next) {
            this.data = data;
            this.next = next;
        }
        Nodee(int data) {
            this.data = data;
            this.next = null;
        }
    }
public class ReverseLinkedListO1 {
    // Function to reverse a linked list using the 3-pointer approach
      public static Nodee reverse(Nodee head){
          Nodee temp = head;
          Nodee prev = null;

      while(temp != null){
          // Store the next node in 'front' to preserve the reference
          Nodee front = temp.next;
          temp.next = prev;
          prev = temp;
          temp = front;
      }
          // Return the new head of the reversed linked list
      return prev;
      }
    public static void printList(Nodee head) {
        Nodee temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Nodee head = new Nodee(1);
        head.next = new Nodee(2);
        head.next.next = new Nodee(3);
        head.next.next.next = new Nodee(4);
        printList(head);
        System.out.println();
        head = reverse(head);
        printList(head);
    }
}
