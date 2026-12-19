package data.structures.linkedlist;

public class LinkedListUtilities {
    static Node head;
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    static Node length(Node head,int n){
        int count =0;
        Node curr = head;
        while (curr != null){
            curr = curr.next;
            count++;
        }
        curr = head;
        Node prev = curr;
        for (int i = 1; i <= count-n; i++) {
            prev = curr;
            curr = curr.next;
        }
        prev.next = prev.next.next;
        return head;
    }
    public static int getDecimalValue(Node head) {
        Node curr = head;
        int decimal = 0;

        while (curr != null) {
            decimal = decimal * 2 + curr.data;
            curr = curr.next;
        }

        return decimal;
    }
    static void CreatList(int data){
        Node newNode = new Node(data);
        if(head== null){
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;
    }
    static void Printlist(Node head){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node curr = head;
        while (curr != null){
            System.out.print(curr.data+"->");
            curr = curr.next;
        }
        System.out.print("null");
    }
    public static void main(String[] args){
        int arr[] = {1,0,0,1,0,0,1,1,1,0,0,0,0,0,0};
        int n =2;
        for (int k : arr){
            CreatList(k);
        }

        getDecimalValue(head);

    }

}
