package assignment_1;

import java.util.HashSet;

public class Question10 {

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

    // Question 10: Remove duplicates from a Doubly Linked List
    public static Node removeDuplicates(Node head) {
        HashSet<Integer> set = new HashSet<>();
        Node current = head;

        while (current != null) {
            if (set.contains(current.data)) {
                current.prev.next = current.next;

                if (current.next != null) {
                    current.next.prev = current.prev;
                }
            } else {
                set.add(current.data);
            }

            current = current.next;
        }

        return head;
    }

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
        head.next.prev = head;

        head.next.next = new Node(10);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(30);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(20);
        head.next.next.next.next.prev = head.next.next.next;

        System.out.println("Original List:");
        printList(head);

        head = removeDuplicates(head);

        System.out.println("After Removing Duplicates:");
        printList(head);
    }
}