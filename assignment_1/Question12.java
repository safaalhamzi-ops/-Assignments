package assignment_1;

public class Question12 {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Question 12: Search for an element in a Doubly Linked List
    public static int search(Node head, int value) {
        Node current = head;
        int position = 0;

        while (current != null) {
            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(40);
        head.next.next.next.prev = head.next.next;

        System.out.println("Position of 30: " + search(head, 30));
        System.out.println("Position of 50: " + search(head, 50));
    }
}