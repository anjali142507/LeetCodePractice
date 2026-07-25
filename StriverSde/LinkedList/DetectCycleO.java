package LinkedList;

public class DetectCycleO {
    static class Node{
        int data;
        Node next;
        Node(int data , Node next){
            this.data = data;
            this.next = next;
        }
        Node(int data){
            this.data = data;
            this.next =  null;
        }
    }
    public static Node insertNode(Node head , int data){
        Node newNode = new Node(data);
        if(head ==  null){
            newNode = head;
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
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            while(temp.next != null){
                System.out.println("->");
            }
            temp = temp.next;
        }
    }
    public static boolean detectLoop(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null ){
            //Move slow one step
            slow = slow.next;
            // Move fast two steps
            fast = fast.next.next;
            // Check if slow and fast pointers meet
            if(slow == fast){
                return true; // loop detected
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);
        Node fifth = new Node(5);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;

        // Create a loop
        fifth.next = third;

        if(detectLoop(head)){
            System.out.println("Loop Detected in list");
        }else{
            System.out.println("No Loop Detected");
        }
    }
}


