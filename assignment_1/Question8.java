package assignment_1;

public class Question8 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 8: Find the index of a given value in a linked list
    public static int findIndex(Node head, int value) {

        Node current = head;
        int index = 0;

        while (current != null) {

            if (current.data == value) {
                return index;
            }

            current = current.next;
            index++;
        }

        return -1;
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        System.out.println("Index of 30: " + findIndex(head, 30));
        System.out.println("Index of 50: " + findIndex(head, 50));
    }
}