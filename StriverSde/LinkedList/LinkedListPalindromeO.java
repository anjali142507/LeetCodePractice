package LinkedList;
public class LinkedListPalindromeO {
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
    // Function to reverse a linked list using the recursive approach
        public static Node reverseLinkedList(Node head){
            // Check if the list is empty or has only one node
            if(head == null || head.next == null)
                // No change is needed return the current head
                return head;

            // Recursive step: Reverse the remaining part of the list and get the new head
            Node newHead = reverseLinkedList(head.next);
            // Store the next node in 'front' to reverse the link
            Node front = head.next;

            // Update the 'next' pointer of 'front' to
            // point to the current head, effectively
            // reversing the link direction
            front.next = head;

            // Set the 'next' pointer of the current head to 'null' to break the original link
            head.next = null;

            // Return the new head obtained from the recursion
            return newHead;
        }

        public static boolean isPalindrome(Node head) {
            // Check if the linked list is
            // empty or has only one node
            if (head == null || head.next == null) {
                // It's a palindrome by definition
                return true;
            }
            Node slow = head;
            Node fast = head;

            while(fast.next != null && fast.next.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
            Node newHead = reverseLinkedList(slow.next);
            Node first = head;
            Node second = newHead;
            while(second != null){
                if(first.data != second.data){
                   reverseLinkedList(newHead);
                   return false;
                }
                first = first.next;
                second = second.next;
            }
            reverseLinkedList(newHead);
            return true;
        }
        public static void printLinkedList(Node head) {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        public static void main(String[] args) {
            // Create a linked list with
            // values 1, 5, 2, 5, and 1 (15251, a palindrome)
            Node head = new Node(1);
            head.next = new Node(5);
            head.next.next = new Node(2);
            head.next.next.next = new Node(5);
            head.next.next.next.next = new Node(1);

            System.out.print("Original Linked List: ");
            printLinkedList(head);

            // Check if the linked list is a palindrome
            if (isPalindrome(head)) {
                System.out.println("Palindrome.");
            } else {
                System.out.println("Not a palindrome.");
            }
        }
    }
