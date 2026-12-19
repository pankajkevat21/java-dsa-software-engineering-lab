package data.structures.linkedlist;

public class LinkedListNodeDemo {
   static  class Node{
        int data;
        Node next;
        Node(int data, Node next){
            this.data =data;
            this.next = next;
        }

    }
    public static void main(String[] args) {
      Node n = new Node(12,null);
    }
}
