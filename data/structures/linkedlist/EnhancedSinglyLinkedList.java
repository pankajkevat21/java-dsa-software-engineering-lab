package data.structures.linkedlist;



public class EnhancedSinglyLinkedList {

    public static class Node {
        public int data;
        public Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Get head
    public Node getHead() {
        return head;
    }

    // Get tail
    public Node getTail() {
        return tail;
    }

    // Size of list
    public int size() {
        return size;
    }

    // Check empty
    public boolean isEmpty() {
        return head == null;
    }

    // Add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }

        size++;
    }

    // Add at end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    // Insert at index (0-based)
    public void insertAt(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        if (index == size) {
            addLast(data);
            return;
        }

        Node curr = head;

        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }

        Node newNode = new Node(data);
        newNode.next = curr.next;
        curr.next = newNode;

        size++;
    }

    // Get value at index
    public int get(int index) {
        checkIndex(index);

        Node curr = head;

        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }

        return curr.data;
    }

    // Search value, return index or -1
    public int search(int data) {
        Node curr = head;
        int index = 0;

        while (curr != null) {
            if (curr.data == data) {
                return index;
            }

            curr = curr.next;
            index++;
        }

        return -1;
    }

    // Delete first node
    public int removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        int removed = head.data;
        head = head.next;
        size--;

        if (head == null) {
            tail = null;
        }

        return removed;
    }

    // Delete last node
    public int removeLast() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        if (head == tail) {
            return removeFirst();
        }

        Node curr = head;

        while (curr.next != tail) {
            curr = curr.next;
        }

        int removed = tail.data;
        curr.next = null;
        tail = curr;
        size--;

        return removed;
    }

    // Delete at index
    public int removeAt(int index) {
        checkIndex(index);

        if (index == 0) {
            return removeFirst();
        }

        Node curr = head;

        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }

        Node removedNode = curr.next;
        curr.next = removedNode.next;

        if (removedNode == tail) {
            tail = curr;
        }

        size--;
        return removedNode.data;
    }

    // Delete first occurrence of value
    public boolean removeValue(int data) {
        if (head == null) {
            return false;
        }

        if (head.data == data) {
            removeFirst();
            return true;
        }

        Node curr = head;

        while (curr.next != null) {
            if (curr.next.data == data) {
                if (curr.next == tail) {
                    tail = curr;
                }

                curr.next = curr.next.next;
                size--;
                return true;
            }

            curr = curr.next;
        }

        return false;
    }

    // Reverse list
    public void reverse() {
        Node prev = null;
        Node curr = head;

        tail = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    // Print list
    public void printList() {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }

    // Clear list
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }
}
