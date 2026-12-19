package data.structures.linkedlist;

public class RemoveDuplicatesFromSortedLinkedList {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next.next = new ListNode(5);

        RemoveDuplicatesFromSortedLinkedList list = new RemoveDuplicatesFromSortedLinkedList();
        ListNode result = list.deleteDuplicates(head);

        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }

    public ListNode deleteDuplicates(ListNode head) {
        ListNode p = head;
        ListNode curr = head;
        ListNode q = p;
        while(q.next.next != null){
//            System.out.println(p.val);
            if(p.val != p.next.next.val){
                p = p.next;
                q = q.next;
            }else if(q==q.next){
                q = q.next;
            } else{
                p.next = q.next;
                q = q.next;
            }


        }
        return curr;
    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
