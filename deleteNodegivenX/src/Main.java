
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
    public  static ListNode deleteNodeWithValueX(ListNode head, int X) {
        ListNode curr=head;

        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode prev=dummy;

        while(curr!=null){
            if(curr.val==X){
                prev.next=curr.next;
            }
            else{
                prev=curr;

            }
            curr=curr.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
//         -> 3 -> 4 -> 5, X = 5
        ListNode node1=new ListNode(3);
        node1.next=new ListNode(4);
        node1.next.next=new ListNode(5);
         ListNode ans =deleteNodeWithValueX(node1,7);
         ListNode temp=ans;
         while(temp!=null){
             System.out.println(temp.val);
             temp=temp.next;
         }


    }
}