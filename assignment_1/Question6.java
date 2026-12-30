package assignment_1;

public class Question6 {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 6: Rotate a linked list to the right by k places
    public static Node rotateRight(Node head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        Node current = head;
        int length = 1;

        while (current.next != null) {
            current = current.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        current.next = head;

        int steps = length - k;

        Node newTail = current;

        while (steps > 0) {
            newTail = newTail.next;
            steps--;
        }

        Node newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Print linked list
    public static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        System.out.println("Original List:");
        printList(head);

        head = rotateRight(head, 2);

        System.out.println("After Rotation:");
        printList(head);
    }
}