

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
    public  static ListNode removeNthFromEnd(ListNode head, int n) {
        int count=0;
        if(head==null){return null;}
        ListNode temp=head;

        while(temp!=null){
            count++;
            temp=temp.next;
        }
        int index=count-n-1;
        temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }

        if (count== n) {
            ListNode newhead = head.next;
            head = null;
            return newhead;
        }

       ListNode delete=temp.next;
       temp.next=temp.next.next;
       delete.next=null;
       return head;


    }

    public static void main(String[] args) {
//        1 -> 2 -> 3 -> 4 -> 5, n = 2
        ListNode node1=new ListNode(1);
        node1.next=new ListNode(2);
        node1.next.next =new ListNode(3);
        node1.next.next.next=new ListNode(4);
        node1.next.next.next.next=new ListNode(5);

       ListNode ans= removeNthFromEnd(node1,1);
        ListNode temp = ans;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

}
