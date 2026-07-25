package LinkedList;

public class MergeSortedLLO {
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

    public static Node mergeListt(Node l1, Node l2) {
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;

        // Traverse both lists simultaneously
        while (l1 != null && l2 != null) {
            // Compare elements of both lists and link the smaller node to the merged list
            if (l1.data <= l2.data) {
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }
        // If any list still has remaining elements, append them to the merged list
        if (l1 != null) {
            temp.next = l1;
        }else {
            temp.next = l2;
        }
        return dummyNode.next;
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

      Node mergeList = mergeListt(l1, l2);
      printList(mergeList);
    }
}

//    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
//        if (list1 == null) return list2;
//        if (list2 == null) return list1;
//
//        if (list1.val <= list2.val) {
//            list1.next = mergeTwoLists(list1.next, list2);
//            return list1;
//        } else {
//            list2.next = mergeTwoLists(list1, list2.next);
//            return list2;
//        }
//    }
