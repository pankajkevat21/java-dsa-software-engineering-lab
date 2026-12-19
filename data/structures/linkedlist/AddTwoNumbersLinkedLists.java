package data.structures.linkedlist;

import java.util.Scanner;

public class AddTwoNumbersLinkedLists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Adds two numbers whose digits are stored in reverse order.
    // Example: 2 -> 4 -> 3 represents 342.
    public static Node addTwoNumbers(Node head1, Node head2) {
        Node dummy = new Node(0);
        Node curr = dummy;
        int carry = 0;

        while (head1 != null || head2 != null || carry != 0) {
            int sum = carry;

            if (head1 != null) {
                sum += head1.data;
                head1 = head1.next;
            }

            if (head2 != null) {
                sum += head2.data;
                head2 = head2.next;
            }

            int digit = sum % 10;
            carry = sum / 10;

            curr.next = new Node(digit);
            curr = curr.next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        Node head1 = createList(new int[]{2, 4, 3});
        Node head2 = createList(new int[]{5, 6, 4});

        Node result = addTwoNumbers(head1, head2);
        printList(result);
    }

    private static Node createList(int[] values) {
        Node head = null;
        Node tail = null;

        for (int value : values) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
            } else {
                tail.next = newNode;
            }
            tail = newNode;
        }

        return head;
    }

    private static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data);
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next;
        }
    }
}
