package LinkedList;

public class AddTwoNum {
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
    public static Node addTwoNumbers(Node l1, Node l2){
      Node dummy = new Node(0);
      Node temp = dummy;
      int carry = 0;
      while(l1 != null || l2 !=  null || carry == 1){
          int sum = 0;
          if(l1 != null){
              sum+= l1.data;
              l1 = l1.next;
          }
          if(l2 != null){
              sum+= l2.data;
              l2 = l2.next;
          }
          sum += carry;
          carry = sum /10;
          Node newNode = new Node(sum % 10);
          temp.next = newNode;
          temp = temp.next;
      }
      return dummy.next;
    }

    public static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(9);
        head.next = new Node(9);
        head.next.next = new Node(9);
        head.next.next.next = new Node(9);
        head.next.next.next.next = new Node(9);
        head.next.next.next.next.next = new Node(9);
        head.next.next.next.next.next.next = new Node(9);

        Node head2 = new Node(9);
        head2.next = new Node(9);
        head2.next.next = new Node(9);
        head2.next.next.next = new Node(9);

        Node temp = addTwoNumbers(head, head2);
        printList(temp);

    }
}
