package data.structures.linkedlist;

public class LinkedListUsageDemo {
    public static void main(String[] args){
        EnhancedSinglyLinkedList list = new EnhancedSinglyLinkedList();
        list.addFirst(10);
        list.addLast(20);
        System.out.println(list.get(0));
        System.out.println(list.isEmpty());
       list.printList();
    }
}
