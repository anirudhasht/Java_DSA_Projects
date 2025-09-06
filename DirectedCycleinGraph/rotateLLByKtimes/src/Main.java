
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}


class Solution {
    public  static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        for(int i=0;i<k;i++){
            ListNode temp=head;
            while(temp.next.next!=null){
                temp=temp.next;
            }
            ListNode end=temp.next;
            temp.next=null;
            end.next=head;
            head=end;
        }
        return head;

    }

    public static void main(String[] args) {
        ListNode node1=new ListNode(1);
        node1.next=new ListNode(2);
        node1.next.next=new ListNode(3);
        node1.next.next.next=new ListNode(4);
        node1.next.next.next.next=new ListNode(5);
        node1.next.next.next.next.next=new ListNode(6);
        ListNode ans= rotateRight(node1,5);
        ListNode temp=ans;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }



    }
}