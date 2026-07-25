package LinkedList;
//Time Complexity: O(m*n)
public class FindIntersectionN {
    static class Nodes {
        int data;
        Nodes next;
        Nodes(int data , Nodes next){
            this.data = data;
            this.next = next;
        }
        Nodes(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Nodes insertNode(Nodes head, int data){
        Nodes newNode = new Nodes(data);
        if(head == null ){
            head = newNode;
            return head;
        }
        Nodes temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    public static Nodes findIntersection(Nodes head1 , Nodes head2){
        while(head2 != null){
            Nodes temp = head1;
            while(temp != null){
                //if both nodes are same
                if(head2 == temp){
                    return head2;
                }
                temp = temp.next;
            }
            head2 = head2.next;
        }
        return null;
    }
    public static void printList(Nodes head){
        while(head != null){
            System.out.print(head.data);
            if(head.next != null) System.out.print("->");
            head = head.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Nodes head = null;
        head = insertNode(head, 1);
        head = insertNode(head, 3);
        head = insertNode(head, 1);
        head = insertNode(head, 2);
        head = insertNode(head,4); //1-3-1-2-4
        Nodes head1 = head;
        head = head.next.next.next; //set intersection point --2 -4
        Nodes headSec = null;
        headSec = insertNode(headSec , 3); //3
        Nodes head2 = headSec;
        headSec.next = head;// 3-2-4  here 2-4 are the part of first linked list which have same memory location

        Nodes ans = findIntersection(head1, head2);
        if(ans == null)
            System.out.println("No intersection");
        else
            System.out.println("intersection point  "+ans.data);
    }
}
