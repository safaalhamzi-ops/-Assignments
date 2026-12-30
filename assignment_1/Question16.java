package assignment_1;

public class Question16 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 16: Split Circular Linked List into two halves
    public static Node[] splitList(Node head) {

        if (head == null) {
            return new Node[]{null, null};
        }

        if (head.next == head) {
            return new Node[]{head, null};
        }

        Node slow = head;
        Node fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        if (fast.next.next == head) {
            fast = fast.next;
        }

        Node head1 = head;
        Node head2 = slow.next;

        slow.next = head1;
        fast.next = head2;

        return new Node[]{head1, head2};
    }

    public static void printList(Node head) {

        if (head == null) {
            System.out.println("Empty List");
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
        head.next.next.next.next = new Node(50);

        head.next.next.next.next.next = head;

        System.out.println("Original Circular List:");
        printList(head);

        Node[] result = splitList(head);

        System.out.println("First Half:");
        printList(result[0]);

        System.out.println("Second Half:");
        printList(result[1]);
    }
}