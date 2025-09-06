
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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode l1=headA;
        while(l1!=null){
            ListNode l2=headB;
            while(l2!=null){
                if(l1==l2){
                    break;
                }

                l2=l2.next;
            }
            l1=l1.next;
        }
        return l1;

    }

    public static void main(String[] args) {

    }
}
