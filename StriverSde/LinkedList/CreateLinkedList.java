package LinkedList;
//delete given node
public class CreateLinkedList {
    static class NodeC {
        int data;
        NodeC next;

        NodeC(int data, NodeC next) {
            this.data = data;
            this.next = next;
        }

        NodeC(int data) {
            this.data = data;
            this.next = null;
        }
    }

    //function to insert node at the end of the list
    public static NodeC insertNode(NodeC head, int data) {
        NodeC newNode = new NodeC(data);
        if (head == null) {
            head = newNode;
            return head;
        }
        NodeC temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    //function to get reference of the node to delete --
    // "Woh function jo us node ka reference (pointer) return karega jisko delete karna hai."
    public static NodeC getNode(NodeC head, int data) {
        if (head == null) {
            return null;
        }
        while (head.data != data) {
            head = head.next;
        }
        return head;
    }

    //delete function as per the question
    public static void deleteNode(NodeC head) {
        if (head == null) {
            return;
        }
        head.data = head.next.data;
        head.next = head.next.next;
        return;
    }

    //printing the list function
    static void printList(NodeC head) {
        if (head == null)
            return;
        while (head.next != null) {
            System.out.print(head.data + "->");
            head = head.next;
        }
        System.out.println(head.data); // print last node data manually
    }
//    static void printList(NodeC head) {
//        while (head != null) {
//            System.out.print(head.data);
//            if (head.next != null) {
//                System.out.print("->");
//            }
//            head = head.next;
//        }
//        System.out.println();
//    }

    public static void main(String args[]) {
        NodeC head = null;
        //inserting node
        head=insertNode(head,1);
        head=insertNode(head,4);
        head=insertNode(head,2);
        head=insertNode(head,3);

        System.out.println("Given Linked List: ");
        printList(head);
        NodeC temp = getNode(head,2);
        //delete node
        deleteNode(temp);
        //list after deletion operation
        System.out.println("Linked List after deletion: ");
        printList(head);
    }
}
