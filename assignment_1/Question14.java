package assignment_1;

public class Question14 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 14: Delete a node from a specific position
    public static Node deleteAtPosition(Node head, int position) {

        if (head == null || position < 0) {
            return head;
        }

        // Delete the first node
        if (position == 0) {

            if (head.next == head) {
                return null;
            }

            Node last = head;

            while (last.next != head) {
                last = last.next;
            }

            head = head.next;
            last.next = head;

            return head;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {
            current = current.next;

            if (current == head) {
                return head;
            }
        }

        if (current.next == head) {
            return head;
        }

        current.next = current.next.next;

        return head;
    }

    public static void printList(Node head) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        head.next.next.next.next = head;

        System.out.println("Original List:");
        printList(head);

        head = deleteAtPosition(head, 2);

        System.out.println("After Deleting Position 2:");
        printList(head);
    }
}