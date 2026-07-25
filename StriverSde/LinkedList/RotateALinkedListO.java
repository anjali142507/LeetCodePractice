package LinkedList;

public class RotateALinkedListO {
    static class Node {
        int num;
        Node next;
        Node(int a) {
            num = a;
            next = null;
        }
    }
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
    public static Node rotateRight(Node head , int k ){
        if(head ==  null || head.next == null){
            return head;
        }
        Node temp = head;
        int len = 1;
        while(temp.next != null){
            len++;
            temp = temp.next;
        }
        //link last node to first node
        temp.next = head;
        k = k%len; //when k is more than length of list
        k = len - k;

        while(k-- >0) temp = temp.next;

        head = temp.next;
        temp.next = null;
        return head;
    }
  public  static void printList(Node head) {
      while (head.next != null) {
          System.out.print(head.num + "->");
          head = head.next;
      }
      System.out.println(head.num);

  }
        public static void main(String[] args) {
           Node head = null;
           head = insertNode(head ,1 );
           head = insertNode(head ,2);
           head = insertNode(head ,3 );
           head = insertNode(head ,4 );
           head = insertNode(head ,5 );

           printList(head);
           int k = 2;
           Node newHead = rotateRight(head , k);
           printList(newHead);
    }
}
